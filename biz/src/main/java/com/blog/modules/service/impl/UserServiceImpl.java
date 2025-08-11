package com.blog.modules.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.crypto.digest.BCrypt;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.blog.enums.UserStatusEnum;
import com.blog.modules.entity.UserEntity;
import com.blog.modules.entity.dto.UserDTO;
import com.blog.modules.entity.query.UserQuery;
import com.blog.modules.entity.vo.UserVO;
import com.blog.modules.mapper.UserMapper;
import com.blog.modules.service.UserService;
import com.blog.utils.PageResultsUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * <p>
 * user;用户表 服务实现类
 * </p>
 *
 * @author hwk
 * @since 2025-08-06
 */
@Slf4j
@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, UserEntity> implements UserService {


    /**
     * 新增用户
     *
     * @param userDTO 用户dto
     * @return 是否成功
     */
    @Override
    public Boolean insertUser(UserDTO userDTO) {
        UserEntity userEntity = BeanUtil.copyProperties(userDTO, UserEntity.class);
        userEntity.setUserId(IdUtil.getSnowflakeNextId());
        userEntity.setCreateTime(DateUtil.date().toLocalDateTime());
        String password = userDTO.getPassword();
        if (StrUtil.isNotBlank(password)) {
            String pwd = BCrypt.hashpw(password);
            userEntity.setPassword(pwd);
        }
        return save(userEntity);
    }

    /**
     * 修改用户信息
     *
     * @param userDTO 用户数据
     * @return 是否成功
     */
    @Override
    public Boolean updateUserByUserId(UserDTO userDTO) {
        UserEntity userEntity = BeanUtil.copyProperties(userDTO, UserEntity.class);
        userEntity.setUpdateTime(DateUtil.date().toLocalDateTime());
        String password = userDTO.getPassword();
        if (StrUtil.isNotBlank(password)) {
            String pwd = BCrypt.hashpw(password);
            userEntity.setPassword(pwd);
        }
        return updateById(userEntity);
    }

    /**
     * 删除用户
     *
     * @param userId userId
     * @return 是否成功
     */
    @Override
    public Boolean deleteUserByUserId(String userId) {
        return this.removeById(userId);
    }

    /**
     * 启用或禁用用户
     *
     * @param userId userId
     * @return 是否成功
     */
    @Override
    public Boolean enabledOrDisabledUser(String userId) {
        UserDTO userDTO = getUserByUserId(userId);
        if (userDTO != null) {
            userDTO.setUserStatus(UserStatusEnum.DISABLED.getValue().equals(userDTO.getUserStatus()) ? UserStatusEnum.ORDINARY.getValue() : UserStatusEnum.DISABLED.getValue());
            return updateById(BeanUtil.copyProperties(userDTO, UserEntity.class));
        }
        return false;
    }

    /**
     * 获取用户信息
     *
     * @param userId userId
     * @return 用户信息
     */
    @Override
    public UserDTO getUserByUserId(String userId) {
        return BeanUtil.copyProperties(getById(userId), UserDTO.class);
    }

    /**
     * 获取用户分页列表
     *
     * @param userQuery 用户查询对象
     * @return 分页列表
     */
    @Override
    public IPage<?> pageUser(UserQuery userQuery) {
        return PageResultsUtil.conversionResults(page(userQuery.getPage(), new QueryWrapper<UserEntity>()
                .lambda()
                .like(StrUtil.isNotBlank(userQuery.getNickname()), UserEntity::getNickname, userQuery.getNickname())
                .like(StrUtil.isNotBlank(userQuery.getEmail()), UserEntity::getEmail, userQuery.getEmail())
                .orderByDesc(UserEntity::getCreateTime)), UserVO.class);
    }

}
