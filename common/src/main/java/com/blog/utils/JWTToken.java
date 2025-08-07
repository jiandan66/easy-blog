package com.blog.utils;

import org.apache.shiro.authc.AuthenticationToken;
/**
 * @Description: JWTToken
 * @Author: hwk
 * @Date: 2024-07-04 10:12
 * @Version: 1.0
 **/
public class JWTToken implements AuthenticationToken {
    private String token;
    private String userId;

    public JWTToken(String token) {
        this.token = token;
        // 从token中提取用户ID
        this.userId = JwtUtils.getUserId(token);
    }

    @Override
    public Object getPrincipal() {
        return userId;
    }

    @Override
    public Object getCredentials() {
        return token;
    }
}