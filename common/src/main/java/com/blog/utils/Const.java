package com.blog.utils;

/**
 * @Description:
 * @Author: hwk
 * @Date: 2025-08-05 17:08
 * @Version: 1.0
 **/
public class Const {
    /**
     * 密码长度
     */
    public static final Integer PWD_LENGTH = 16;
    /**
     * 用户名长度
     */
    public static final Integer USER_NAME_LENGTH = 20;
    /**
     * 邮箱验证码长度
     */
    public static final Integer EMAIL_CODE_LENGTH = 6;
    /**
     * 邮箱验证码有效期
     */
    public static final Integer EMAIL_CODE_EXP = 300;
    /**
     * 图像有效期
     */
    public static final Integer IMG_CODE_EXP = 300;
    /**
     * 登录有效期
     */
    public static final Object LOGIN_EXPIRE_TIME = "LOGIN_EXPIRE_TIME";

    /**
     * 过期时间
     */
    public static final Long EXPIRE_TIME = 60 * 60 * 24 * 7L;
    /**
     * 父级ID
     */
    public static final Long PARENT_ID = 0L;
}
