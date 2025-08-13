package com.blog.modules.utils;

import com.blog.modules.config.MinioConfig;
import io.minio.MinioClient;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

/**
 * MinioUtils
 *
 * @Author onion
 * @Date 2025/08/13 17:05
 **/
@Component
@RequiredArgsConstructor
public class MinioUtils {

    private final MinioConfig minioConfig;

    private MinioClient minioClient;


    public MinioClient getMinioClient() {
        if (minioClient == null) {
            return minioClient = MinioClient.builder()
                    // ip地址、端口、是否使用SSL
                    .endpoint(minioConfig.getEndpoint(), minioConfig.getPort(), minioConfig.getSecure())
                    .credentials(minioConfig.getAccessKey(), minioConfig.getSecretKey())
                    .build();
        }
        return minioClient;
    }

}
