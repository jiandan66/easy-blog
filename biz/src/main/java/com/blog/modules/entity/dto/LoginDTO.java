package com.blog.modules.entity.dto;

import lombok.Data;

/**
 * @Description: 登录
 * @Author: hwk
 * @Date: 2025-08-05 17:55
 * @Version: 1.0
 **/
@Data
public class LoginDTO {
    /**
     * 账户
     */
    private String account;
    /**
     * 密码
     */
    private String pwd;
    /**
     * 邮箱验证码
     */
    private String emailCode;
    /**
     * uuid
     */
    private String uuid;
    /**
     * 图形验证码
     */
    private String kaptChaCode;
    /**
     * 邮箱
     */
    private String email;
}
