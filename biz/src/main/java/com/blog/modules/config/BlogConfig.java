package com.blog.modules.config;


import lombok.Data;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * 博客配置类
 *
 * @Author onion
 * @Date 2025/08/12 22:09
 **/
@Data
@Component
@ConfigurationProperties(prefix = "blog")
public class BlogConfig {
    private String storageType;

    @Value("${blog.bucketName:'easy-blog'}")
    private String bucketName;
}
