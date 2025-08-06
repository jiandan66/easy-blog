package com.blog.common.shiro;

import com.blog.modules.entity.AdminUserEntity;
import org.apache.shiro.SecurityUtils;
import org.springframework.stereotype.Component;

/**
 * @Description: UserUtils
 * @Author: hwk
 * @Date: 2024-07-04 10:17
 * @Version: 1.0
 **/
@Component
public class UserUtils {
    public AdminUserEntity getUser() {
        return (AdminUserEntity) SecurityUtils.getSubject().getPrincipal();
    }
}