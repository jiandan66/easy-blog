package com.blog.modules.config;


import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * 阿里云配置类
 *
 * @Author onion
 * @Date 2025/08/12 22:09
 **/
@Data
@Component
@ConfigurationProperties(prefix = "file.aliyun")
public class AliyunConfig {

    private String accessKeyId;

    private String accessKeySecret;

    private String bucketName;

    private String endpoint;

}
