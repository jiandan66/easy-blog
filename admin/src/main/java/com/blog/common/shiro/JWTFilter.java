package com.blog.common.shiro;


import cn.hutool.core.util.StrUtil;
import com.blog.response.RestResponse;
import com.blog.utils.JWTToken;
import com.google.gson.Gson;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.apache.shiro.subject.Subject;
import org.apache.shiro.web.filter.AccessControlFilter;
import org.springframework.stereotype.Component;


/**
 * @Description: JWTFilter
 * @Author: hwk
 * @Date: 2024-07-04 10:12
 * @Version: 1.0
 **/
@Slf4j
@Component
public class JWTFilter extends AccessControlFilter {


    @Override
    protected boolean isAccessAllowed(ServletRequest servletRequest, ServletResponse servletResponse, Object o){
        HttpServletRequest request = (HttpServletRequest) servletRequest;
        String token = StrUtil.isNotBlank(request.getHeader("authorization")) ? request.getHeader("authorization").replace("Bearer ","") : request.getHeader("token");
        if (token == null) {
            return false;
        }
        try {
            Subject subject = getSubject(servletRequest, servletResponse);
            return subject.isAuthenticated();
        } catch (Exception e) {
            log.warn("检查认证状态时出错: {}", e.getMessage());
            return false;
        }
    }

    @Override
    protected boolean onAccessDenied(ServletRequest servletRequest, ServletResponse servletResponse) throws Exception {
        HttpServletRequest request = (HttpServletRequest) servletRequest;
        String token = StrUtil.isNotBlank(request.getHeader("authorization")) ? request.getHeader("authorization").replace("Bearer ","") : request.getHeader("token");
        if (token == null) {
            HttpServletResponse httpResponse = (HttpServletResponse) servletResponse;
            httpResponse.setHeader("Access-Control-Allow-Credentials", "true");
            httpResponse.setHeader("Access-Control-Allow-Origin", "*");
            String json = new Gson().toJson(RestResponse.error(-1, "invalid token"));
            httpResponse.getWriter().print(json);
            httpResponse.getWriter().flush();
            return false;
        }
        try {
            JWTToken jwtToken = new JWTToken(token);
            Subject subject = getSubject(servletRequest, servletResponse);
            subject.login(jwtToken);
            return true;
        } catch (Exception e) {
            log.error("JWTFilter - JWT认证失败: {}", e.getMessage(), e);
            HttpServletResponse httpResponse = (HttpServletResponse) servletResponse;
            httpResponse.setHeader("Access-Control-Allow-Credentials", "true");
            httpResponse.setHeader("Access-Control-Allow-Origin", "*");
            String json = new Gson().toJson(RestResponse.error(-1, "认证失败: " + e.getMessage()));
            httpResponse.getWriter().print(json);
            httpResponse.getWriter().flush();
            return false;
        }
    }

}


