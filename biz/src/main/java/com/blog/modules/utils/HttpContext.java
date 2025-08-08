package com.blog.modules.utils;

import com.blog.modules.entity.AdminUserEntity;
import org.apache.shiro.SecurityUtils;


/**
 * @Description: HttpContext
 * @Author: hwk
 * @Date: 2024-07-04 10:00
 * @Version: 1.0
 **/
public class HttpContext {

    public static AdminUserEntity getUser() {
        return (AdminUserEntity) SecurityUtils.getSubject().getPrincipal();
    }

    public static Long getUserId() {
        return getUser().getId();
    }
}
