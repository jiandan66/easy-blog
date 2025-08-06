package com.blog.modules.service;

import com.blog.modules.adminDTO.LoginDTO;
import com.blog.modules.adminDTO.RegisterDTO;
import com.blog.modules.adminVO.LoginVO;
import com.blog.modules.entity.AdminUserEntity;
import com.baomidou.mybatisplus.extension.service.IService;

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
     * @param email
     */
    void sendEmailCode(String email);

    /**
     * 登录
     * @param loginDTO
     * @return
     */
    LoginVO login(LoginDTO loginDTO);

}
