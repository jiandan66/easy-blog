package com.blog.modules.service;

import com.blog.modules.adminDTO.LoginDTO;
import com.blog.modules.adminDTO.RegisterDTO;
import com.blog.modules.adminVO.LoginVO;
import com.blog.modules.entity.AdminUserEntity;
import com.baomidou.mybatisplus.extension.service.IService;

import java.awt.image.BufferedImage;

/**
 * <p>
 * 后管账户 服务类
 * </p>
 *
 * @author hwk
 * @since 2025-08-06
 */
public interface AdminUserService extends IService<AdminUserEntity> {
    /**
     * 注册
     * @param registerDTO
     */
    void register(RegisterDTO registerDTO);

    /**
     * 发送邮箱验证码
     * @param loginDTO
     */
    void sendEmailCode(LoginDTO loginDTO);

    /**
     * 登录
     * @param loginDTO
     * @return
     */
    LoginVO login(LoginDTO loginDTO);
    /**
     * 邮箱登录
     * @param loginDTO
     * @return
     */
    LoginVO emailLogin(LoginDTO loginDTO);

    /**
     * 获取验证码图片
     * @param uuid
     * @return
     */
    String getKaptChaImage(String uuid);

    /**
     * 校验验证码
     * @param uuid
     * @param code
     */
    void checkCode(String uuid, String code);


}
