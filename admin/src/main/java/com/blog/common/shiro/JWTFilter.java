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
    protected boolean isAccessAllowed(ServletRequest servletRequest, ServletResponse servletResponse, Object o) throws Exception {
        return this.onAccessDenied(servletRequest, servletResponse);
    }

    @Override
    protected boolean onAccessDenied(ServletRequest servletRequest, ServletResponse servletResponse) throws Exception {
        HttpServletRequest request = (HttpServletRequest) servletRequest;
        String token = request.getHeader("token");
        //如果token为空的话，返回false
        if (token == null) {
            HttpServletResponse httpResponse = (HttpServletResponse) servletResponse;
            httpResponse.setHeader("Access-Control-Allow-Credentials", "true");
            httpResponse.setHeader("Access-Control-Allow-Origin", "*");
            String json = new Gson().toJson(RestResponse.error(-1, "invalid token"));
            httpResponse.getWriter().print(json);
            return false;
        }
        JWTToken jwtToken = new JWTToken(token);
        getSubject(servletRequest, servletResponse).login(jwtToken);
        return true;
    }


    /**
     * 获取请求的token
     */
    private String getRequestToken(ServletRequest servletRequest) {
        HttpServletRequest request =(HttpServletRequest) servletRequest;
        String token = request.getHeader("token");
        if (StrUtil.isBlank(token)) {
            token = request.getParameter("token");
        }
        if ("null".equals(token)) {
            token = null;
        }
        return token;
    }
}


