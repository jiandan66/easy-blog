package com.blog.modules.service.impl;

import cn.hutool.captcha.CaptchaUtil;
import cn.hutool.captcha.CircleCaptcha;
import cn.hutool.core.lang.Validator;
import cn.hutool.core.util.RandomUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.crypto.SecureUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.blog.modules.entity.AdminRecordEntity;
import com.blog.modules.entity.AdminUserEntity;
import com.blog.modules.entity.DictEntity;
import com.blog.modules.entity.MenuEntity;
import com.blog.modules.entity.dto.AdminUserDTO;
import com.blog.modules.entity.dto.LoginDTO;
import com.blog.modules.entity.dto.RegisterDTO;
import com.blog.modules.entity.query.AdminUserQuery;
import com.blog.modules.entity.vo.AdminUserVO;
import com.blog.modules.entity.vo.LoginVO;
import com.blog.modules.mapper.AdminUserMapper;
import com.blog.modules.service.*;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.blog.enums.AdminUserEnum;
import com.blog.enums.AdminUserStatus;
import com.blog.exception.ServiceException;
import com.blog.utils.*;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import org.apache.shiro.SecurityUtils;
import org.apache.shiro.subject.Subject;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.kafka.KafkaProperties;
import org.springframework.stereotype.Service;

import java.awt.image.BufferedImage;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 后管账户 服务实现类
 * </p>
 *
 * @author hwk
 * @since 2025-08-06
 */
@Service
public class AdminUserServiceImpl extends ServiceImpl<AdminUserMapper, AdminUserEntity> implements AdminUserService {

    @Resource
    private JedisUtil jedisUtil;

    @Resource
    private MailService mailService;

    @Resource
    private AdminUserService adminUserService;

    @Resource
    private DictService dictService;

    @Resource
    private UserMenuService userMenuService;

    @Resource
    private AdminRecordService adminRecordService;

    @Resource
    private HttpServletRequest request;

    @Value("${spring.profiles.active}")
    private String active;


    @Override
    public void register(RegisterDTO registerDTO) {
        String email = registerDTO.getEmail();
        String password = registerDTO.getPassWord();
        String username = registerDTO.getUserName();
        String emailCode = registerDTO.getEmailCode();
        if (StrUtil.isEmpty(email) || StrUtil.isEmpty(password) || StrUtil.isEmpty(username) || StrUtil.isEmpty(emailCode)) {
            throw new ServiceException("缺少请求参数");
        }
        if (!Validator.isEmail(email)) {
            throw new ServiceException("邮箱格式错误");
        }
        if (username.length() > Const.USER_NAME_LENGTH) {
            throw new ServiceException("用户名长度有误");
        }
        if (password.length() > Const.PWD_LENGTH) {
            throw new ServiceException("密码长度有误");
        }
        if (emailCode.length() > Const.EMAIL_CODE_LENGTH) {
            throw new ServiceException("验证码长度有误");
        }
        if ("prod".equals(active)) {
            if (!jedisUtil.exists(RedisKey.REGISTER_CODE + email)) {
                throw new ServiceException("验证码已过期");
            }
            if (!emailCode.equals(jedisUtil.get(RedisKey.REGISTER_CODE + email))) {
                throw new ServiceException("验证码错误");
            }
        }
        long emailCount = this.count(new LambdaQueryWrapper<AdminUserEntity>()
                .eq(AdminUserEntity::getEmail, email));
        if (emailCount > 0) {
            throw new ServiceException("邮箱已存在");
        }
        long userNameCount = this.count(new LambdaQueryWrapper<AdminUserEntity>()
                .eq(AdminUserEntity::getUserName, username));
        if (userNameCount > 0) {
            throw new ServiceException("用户名已存在");
        }
        String randomString = RandomUtil.randomString(32);
        String md5Pwd = SecureUtil.md5(password + randomString);
        AdminUserEntity adminUserEntity = new AdminUserEntity();
        adminUserEntity.setUserName(username);
        adminUserEntity.setPassWord(md5Pwd);
        adminUserEntity.setSalt(randomString);
        adminUserEntity.setEmail(email);
        adminUserEntity.setUserType(AdminUserEnum.USER.getValue());
        adminUserEntity.setUserStatus(AdminUserStatus.SUCCESS.getValue());
        adminUserEntity.setCreateTime(LocalDateTime.now());
        adminUserService.save(adminUserEntity);
    }

    @Override
    public void sendEmailCode(LoginDTO loginDTO) {
        String email = loginDTO.getEmail();
        if (StrUtil.isEmpty(email)) {
            throw new ServiceException("邮箱不能为空");
        }
        if (!Validator.isEmail(email)) {
            throw new ServiceException("邮箱格式错误");
        }
        long count = this.count(new LambdaQueryWrapper<AdminUserEntity>()
                .eq(AdminUserEntity::getEmail, email));
        if (count <= 0) {
            throw new ServiceException("邮箱不存在");
        }
        this.checkCode(loginDTO.getUuid(), loginDTO.getKaptChaCode());
        String emailCode = RandomUtil.randomNumbers(Const.EMAIL_CODE_LENGTH);
        jedisUtil.set(RedisKey.REGISTER_CODE + email, emailCode, Const.EMAIL_CODE_EXP);
        boolean sendMail = mailService.sendMail(email, "注册验证码", "验证码：" + emailCode);
        if (!sendMail) {
            throw new ServiceException("发送验证码失败");
        }
    }

    @Override
    public LoginVO login(LoginDTO loginDTO) {
        this.checkCode(loginDTO.getUuid(), loginDTO.getKaptChaCode());
        String account = loginDTO.getAccount();
        String password = loginDTO.getPwd();
        if (StrUtil.isEmpty(account) || StrUtil.isEmpty(password)) {
            throw new ServiceException("账号或密码不能为空");
        }
        AdminUserEntity adminUserEntity = this.getOne(new LambdaQueryWrapper<AdminUserEntity>()
                .eq(AdminUserEntity::getEmail, account)
                .or()
                .eq(AdminUserEntity::getUserName, account));
        if (adminUserEntity == null) {
            throw new ServiceException("账号或密码错误");
        }
        String salt = adminUserEntity.getSalt();
        if (!adminUserEntity.getPassWord().equals(SecureUtil.md5(password + salt))) {
            throw new ServiceException("账号或密码错误");
        }
        Integer userStatus = adminUserEntity.getUserStatus();
        if (userStatus.equals(AdminUserStatus.ERR.getValue())) {
            throw new ServiceException("用户被禁用");
        }
        DictEntity entity = dictService.getOne(new LambdaQueryWrapper<DictEntity>()
                .eq(DictEntity::getName, Const.LOGIN_EXPIRE_TIME), false);
        int loginExpireTime = Const.EXPIRE_TIME.intValue();
        if (entity != null && StrUtil.isNotBlank(entity.getValue())) {
            loginExpireTime = Integer.parseInt(entity.getValue());
        }
        LocalDateTime now = LocalDateTime.now();
        long adminUserEntityId = adminUserEntity.getId();
        // 保存登录记录
        AdminRecordEntity adminRecordEntity = new AdminRecordEntity();
        adminRecordEntity.setUserId(adminUserEntityId);
        adminRecordEntity.setIpAddr(IPUtils.getIpAddr(request));
        adminRecordEntity.setLoginTime(now);
        adminRecordService.save(adminRecordEntity);
        adminUserEntity.setLastLoginTime(now);
        Subject subject = SecurityUtils.getSubject();
        // 获取用户菜单
        List<MenuEntity> userMenuList = userMenuService.getUserMenuList(adminUserEntityId);
        String token = JwtUtils.sign(String.valueOf(adminUserEntityId), loginExpireTime);
        jedisUtil.set(RedisKey.LOGIN_USER_ID + adminUserEntityId, token, loginExpireTime);
        JWTToken jwtToken = new JWTToken(token);
        subject.login(jwtToken);
        LoginVO loginVO = new LoginVO();
        loginVO.setToken(token);
        loginVO.setUserName(adminUserEntity.getUserName());
        loginVO.setMenuList(userMenuList);
        this.updateById(adminUserEntity);
        return loginVO;
    }

    @Override
    public LoginVO emailLogin(LoginDTO loginDTO) {
        this.checkCode(loginDTO.getUuid(), loginDTO.getKaptChaCode());
        String account = loginDTO.getAccount();
        String emailCode = loginDTO.getEmailCode();
        if (StrUtil.isEmpty(account) || StrUtil.isEmpty(emailCode)) {
            throw new ServiceException("邮箱或验证码不能为空");
        }
        AdminUserEntity adminUserEntity = this.getOne(new LambdaQueryWrapper<AdminUserEntity>()
                .eq(AdminUserEntity::getEmail, account), false);
        if (adminUserEntity == null) {
            throw new ServiceException("邮箱或验证码错误");
        }
        if (emailCode.length() > Const.EMAIL_CODE_LENGTH) {
            throw new ServiceException("验证码长度有误");
        }
        if ("prod".equals(active)) {
            if (!jedisUtil.exists(RedisKey.REGISTER_CODE + account)) {
                throw new ServiceException("验证码已过期");
            }
            if (!emailCode.equals(jedisUtil.get(RedisKey.REGISTER_CODE + account))) {
                throw new ServiceException("验证码错误");
            }
        }
        Integer userStatus = adminUserEntity.getUserStatus();
        if (userStatus.equals(AdminUserStatus.ERR.getValue())) {
            throw new ServiceException("用户被禁用");
        }
        DictEntity entity = dictService.getOne(new LambdaQueryWrapper<DictEntity>()
                .eq(DictEntity::getName, Const.LOGIN_EXPIRE_TIME), false);
        int loginExpireTime = Const.EXPIRE_TIME.intValue();
        if (entity != null && StrUtil.isNotBlank(entity.getValue())) {
            loginExpireTime = Integer.parseInt(entity.getValue());
        }
        LocalDateTime now = LocalDateTime.now();
        long adminUserEntityId = adminUserEntity.getId();
        // 保存登录记录
        AdminRecordEntity adminRecordEntity = new AdminRecordEntity();
        adminRecordEntity.setUserId(adminUserEntityId);
        adminRecordEntity.setIpAddr(request.getRemoteAddr());
        adminRecordEntity.setLoginTime(now);
        adminRecordService.save(adminRecordEntity);
        adminUserEntity.setLastLoginTime(now);
        Subject subject = SecurityUtils.getSubject();
        // 获取用户菜单
        List<MenuEntity> userMenuList = userMenuService.getUserMenuList(adminUserEntityId);
        String token = JwtUtils.sign(String.valueOf(adminUserEntityId), loginExpireTime);
        jedisUtil.set(RedisKey.LOGIN_USER_ID + adminUserEntityId, token, loginExpireTime);
        JWTToken jwtToken = new JWTToken(token);
        subject.login(jwtToken);
        LoginVO loginVO = new LoginVO();
        loginVO.setToken(token);
        loginVO.setUserName(adminUserEntity.getUserName());
        loginVO.setMenuList(userMenuList);
        this.updateById(adminUserEntity);
        return loginVO;
    }

    @Override
    public String getKaptChaImage(String uuid) {
        CircleCaptcha circleCaptcha = CaptchaUtil.createCircleCaptcha(200, 100);
        String code = circleCaptcha.getCode();
        jedisUtil.set(RedisKey.IMG_CODE + uuid, code.toUpperCase(), Const.IMG_CODE_EXP);
        return circleCaptcha.getImageBase64();
    }

    @Override
    public void checkCode(String uuid, String code) {
        if (StrUtil.isEmpty(uuid) || StrUtil.isEmpty(code)) {
            throw new ServiceException("缺少请求参数");
        }
        if (!jedisUtil.exists(RedisKey.IMG_CODE + uuid)) {
            throw new ServiceException("验证码已过期");
        }
        if (!code.toUpperCase().equals(jedisUtil.get(RedisKey.IMG_CODE + uuid))) {
            throw new ServiceException("图像验证码错误");
        }
    }

    @Override
    public IPage<AdminUserVO> pageList(AdminUserQuery adminUserQuery) {
        String userName = adminUserQuery.getUserName();
        String email = adminUserQuery.getEmail();
        Integer status = adminUserQuery.getStatus();
        Page<AdminUserEntity> page = this.page(new Page<>(adminUserQuery.getCurrent(), adminUserQuery.getSize()),
                new LambdaQueryWrapper<AdminUserEntity>()
                        .like(StrUtil.isNotBlank(userName), AdminUserEntity::getUserName, userName)
                        .like(StrUtil.isNotBlank(email), AdminUserEntity::getEmail, email)
                        .eq(status != null, AdminUserEntity::getUserStatus, status)
                        .orderByDesc(AdminUserEntity::getCreateTime));
        return page.convert(item -> {
            AdminUserVO adminUserVO = new AdminUserVO();
            BeanUtils.copyProperties(item, adminUserVO);
            adminUserVO.setId(String.valueOf(item.getId()));
            return adminUserVO;
        });
    }

    @Override
    public void saveOrUpdateUser(AdminUserDTO adminUserDTO) {
        String id = adminUserDTO.getId();
        String userName = adminUserDTO.getUserName();
        String email = adminUserDTO.getEmail();
        String password = adminUserDTO.getPassword();
        Integer userType = adminUserDTO.getUserType();
        Integer userStatus = adminUserDTO.getUserStatus();
        if (StrUtil.isNotBlank(id)) {
            AdminUserEntity adminUserEntity = this.getById(id);
            if (adminUserEntity == null) {
                throw new ServiceException("用户不存在");
            }
            if (!adminUserEntity.getUserName().equals(userName)) {
                long count = this.count(new LambdaQueryWrapper<AdminUserEntity>()
                        .eq(AdminUserEntity::getUserName, userName));
                if (count > 0) {
                    throw new ServiceException("用户名已存在");
                }
            }
            if (!adminUserEntity.getEmail().equals(email)) {
                long count = this.count(new LambdaQueryWrapper<AdminUserEntity>()
                        .eq(AdminUserEntity::getEmail, email));
                if (count > 0) {
                    throw new ServiceException("邮箱已存在");
                }
            }
            adminUserEntity.setUserName(userName);
            adminUserEntity.setEmail(email);
            adminUserEntity.setUserType(userType);
            adminUserEntity.setUserStatus(userStatus);
            if (StrUtil.isNotBlank(password)) {
                String randomString = RandomUtil.randomString(32);
                String md5Pwd = SecureUtil.md5(password + randomString);
                adminUserEntity.setSalt(randomString);
                adminUserEntity.setPassWord(md5Pwd);
            }
            this.updateById(adminUserEntity);
        } else {
            long count = this.count(new LambdaQueryWrapper<AdminUserEntity>()
                    .eq(AdminUserEntity::getUserName, userName));
            if (count > 0) {
                throw new ServiceException("用户名已存在");
            }
            count = this.count(new LambdaQueryWrapper<AdminUserEntity>()
                    .eq(AdminUserEntity::getEmail, email));
            if (count > 0) {
                throw new ServiceException("邮箱已存在");
            }
            AdminUserEntity adminUserEntity = new AdminUserEntity();
            adminUserEntity.setUserName(userName);
            adminUserEntity.setEmail(email);
            adminUserEntity.setUserType(userType);
            adminUserEntity.setUserStatus(userStatus);
            String randomString = RandomUtil.randomString(32);
            String md5Pwd = SecureUtil.md5(password + randomString);
            adminUserEntity.setSalt(randomString);
            adminUserEntity.setPassWord(md5Pwd);
            adminUserEntity.setCreateTime(LocalDateTime.now());
            this.save(adminUserEntity);
        }
    }
}
