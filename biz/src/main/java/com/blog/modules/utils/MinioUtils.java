package com.blog.modules.utils;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.blog.exception.ServiceException;
import com.blog.modules.config.BlogConfig;
import com.blog.modules.config.MinioConfig;
import com.blog.modules.entity.dto.FileDTO;
import io.minio.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.io.InputStream;

/**
 * MinioUtils
 *
 * @Author onion
 * @Date 2025/08/13 17:05
 **/
@Component
@RequiredArgsConstructor
public class MinioUtils {

    private final BlogConfig blogConfig;
    private final MinioConfig minioConfig;

    private MinioClient minioClient;

    /**
     * 存储桶是否已经存在
     */
    private Boolean bucketIsExist = false;

    /**
     * 存储桶策略是否已经设定为公共读
     */
    private Boolean publicRead = false;


    public void putObject(MultipartFile file, FileDTO fileDTO) {
        try (InputStream inputStream = file.getInputStream()) {
            getMinioClient().putObject(PutObjectArgs.builder().bucket(blogConfig.getBucketName())
                    .object(fileDTO.getFilePath() + fileDTO.getFileName())
                    .stream(inputStream, inputStream.available(), -1)
                    .contentType(file.getContentType())
                    .build());
        } catch (Exception e) {
            throw new ServiceException("上传文件到minio失败，错误信息：" + e.getMessage());
        }
    }

    public void makeBucketAndSetBucketPolicy() {
        makeBucket();
        setBucketPolicy();
    }

    public String getBucketPolicy() {
        try {
            return getMinioClient().getBucketPolicy(GetBucketPolicyArgs.builder()
                    .bucket(blogConfig.getBucketName())
                    .build());
        } catch (Exception e) {
            throw new ServiceException("getBucketPolicy失败，错误信息：" + e.getMessage());
        }
    }

    public void setBucketPolicy() {
        if (!Boolean.TRUE.equals(publicRead)) {
            // 获取bucket策略
            String bucketPolicy = getBucketPolicy();
            JSONObject bucketPolicyJsonObj = JSONUtil.parseObj(StrUtil.isNotBlank(bucketPolicy) ? bucketPolicy : "{}");
            if (bucketPolicyJsonObj.containsKey("Statement")) {
                if (JSONUtil.isTypeJSONArray(bucketPolicyJsonObj.getStr("Statement"))) {
                    JSONArray statement = bucketPolicyJsonObj.getJSONArray("Statement");
                    if (CollUtil.isNotEmpty(statement)) {
                        JSONObject statementObj = JSONUtil.parseObj(statement.get(statement.size() - 1));
                        // 判断是不是公共读
                        if ("[\"s3:GetObject\"]".equals(statementObj.getStr("Action")) &&
                                StrUtil.format("[\"arn:aws:s3:::{}/*\"]", blogConfig.getBucketName()).equals(statementObj.getStr("Resource"))) {
                            publicRead = true;
                        }
                    }
                }
            }
        }
        if (!Boolean.TRUE.equals(publicRead)) {
            // 公共读取json策略配置
            String region = """
                    {
                        "Version": "2012-10-17",
                        "Statement": [
                          {
                            "Sid": "AllowPublicRead",
                            "Effect": "Allow",
                            "Principal": "*",
                            "Action": [
                              "s3:GetObject"
                            ],
                            "Resource": "arn:aws:s3:::{}/*"
                          }
                        ]
                      }
                    """;
            String format = StrUtil.format(region, blogConfig.getBucketName());
            try {
                getMinioClient().setBucketPolicy(SetBucketPolicyArgs.builder().bucket(blogConfig.getBucketName()).config(format).build());
            } catch (Exception e) {
                throw new ServiceException("setBucketPolicy失败，错误信息：" + e.getMessage());
            }
        }
    }

    public void makeBucket() {
        if (!bucketIsExist || !bucketExists()) {
            try {
                getMinioClient().makeBucket(MakeBucketArgs.builder()
                        .bucket(blogConfig.getBucketName())
                        .build());
            } catch (Exception e) {
                throw new ServiceException("创建bucket失败，错误信息：" + e.getMessage());
            }
        }
        bucketIsExist = true;
    }

    public Boolean bucketExists() {
        return bucketExists(blogConfig.getBucketName());
    }

    public Boolean bucketExists(String bucketName) {
        try {
            return getMinioClient().bucketExists(BucketExistsArgs.builder().bucket(blogConfig.getBucketName()).build());
        } catch (Exception e) {
            throw new ServiceException("获取bucket是否存在失败，错误信息：" + e.getMessage());
        }
    }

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
