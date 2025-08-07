package com.blog.controller;

import com.blog.modules.entity.AdminUserEntity;
import org.apache.shiro.SecurityUtils;

/**
 * @Description: 获取已登录用户
 * @Author: hwk
 * @Date: 2025-08-07 11:01
 * @Version: 1.0
 **/
public class BaseController {

    protected AdminUserEntity getUser() {
        return (AdminUserEntity) SecurityUtils.getSubject().getPrincipal();
    }

    protected Long getUserId() {
        return getUser().getId();
    }
}
