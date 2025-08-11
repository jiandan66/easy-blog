package com.blog.modules.entity.dto;

import lombok.Data;

/**
 * @Description: 注册
 * @Author: hwk
 * @Date: 2025-08-05 17:04
 * @Version: 1.0
 **/
@Data
public class RegisterDTO {
    /**
     * 用户名
     */
    private String userName;
    /**
     * 密码
     */
    private String passWord;
    /**
     * 邮箱
     */
    private String email;
    /**
     * 邮箱验证码
     */
    private String emailCode;
}
