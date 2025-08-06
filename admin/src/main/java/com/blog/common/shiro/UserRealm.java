package com.blog.common.shiro;

import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.blog.modules.entity.AdminUserEntity;
import com.blog.modules.service.AdminUserService;
import com.blog.modules.service.UserMenuService;
import com.blog.enums.AdminUserStatus;
import com.blog.exception.ApiResponseCodeEnum;
import com.blog.exception.ServiceException;
import com.blog.utils.JWTToken;
import com.blog.utils.JedisUtil;
import com.blog.utils.JwtUtils;
import com.blog.utils.RedisKey;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.apache.shiro.authc.AuthenticationInfo;
import org.apache.shiro.authc.AuthenticationToken;
import org.apache.shiro.authc.SimpleAuthenticationInfo;
import org.apache.shiro.authz.AuthorizationInfo;
import org.apache.shiro.authz.SimpleAuthorizationInfo;
import org.apache.shiro.realm.AuthorizingRealm;
import org.apache.shiro.subject.PrincipalCollection;
import org.springframework.stereotype.Component;

import java.util.Set;

/**
 * @Description: UserRealm
 * @Author: hwk
 * @Date: 2024-07-04 10:16
 * @Version: 1.0
 **/
@Slf4j
@Component
public class UserRealm extends AuthorizingRealm {

    @Resource
    private AdminUserService adminUserService;

    @Resource
    private UserMenuService userMenuService;

    @Resource
    private JedisUtil jedisUtil;


    @Override
    public boolean supports(AuthenticationToken authenticationToken) {
        return authenticationToken instanceof JWTToken;
    }

    /**
     * 授权  校验权限
     *
     * @param principalCollection
     * @return
     */
    @Override
    protected AuthorizationInfo doGetAuthorizationInfo(PrincipalCollection principalCollection) {
        log.info("===================开始授权===================");
        //获取当前用户
        AdminUserEntity userEntity = (AdminUserEntity) principalCollection.getPrimaryPrincipal();
        SimpleAuthorizationInfo simpleAuthorizationInfo = new SimpleAuthorizationInfo();
        //用户的所有权限列表
        Set<String> userPermissions = userMenuService.getUserPermissions(userEntity.getId());
        simpleAuthorizationInfo.addStringPermissions(userPermissions);
        log.info("===================结束授权===================");
        return simpleAuthorizationInfo;
    }

    /**
     * 认证 登录时调用
     *
     * @param authenticationToken
     * @return
     */
    @Override
    protected AuthenticationInfo doGetAuthenticationInfo(AuthenticationToken authenticationToken) {
        log.info("===================开始登录认证===================");
        String token = authenticationToken.getCredentials().toString();
        String userId = JwtUtils.getUserPhone(token);
        if (StringUtils.isBlank(userId)) {
            throw new ServiceException(ApiResponseCodeEnum.LOGIN_OUT, "登录状态已失效!");
        }
        AdminUserEntity userEntity = adminUserService.getById(userId);
        if (userEntity == null) {
            throw new ServiceException(ApiResponseCodeEnum.LOGIN_OUT, "登录状态已失效!");
        }
        if (!jedisUtil.exists(RedisKey.LOGIN_USER_ID + userEntity.getId())) {
            throw new ServiceException(ApiResponseCodeEnum.LOGIN_OUT, "登录状态已失效!");
        }
        // 判断用户状态
        if (userEntity.getUserStatus().equals(AdminUserStatus.ERR.getValue())) {
            throw new ServiceException("账号已被冻结,请联系管理员!");
        }
        log.info("===================结束登录认证===================");
        return new SimpleAuthenticationInfo(userEntity, token, getName());
    }

}

