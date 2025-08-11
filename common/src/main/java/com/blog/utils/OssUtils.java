package com.blog.utils;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.StrUtil;
import com.aliyun.oss.OSS;
import com.aliyun.oss.OSSClientBuilder;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.util.Date;
import java.util.UUID;

/**
 * @Description: 阿里云oss
 * @Author: hwk
 * @Date: 2025-08-11 17:38
 * @Version: 1.0
 **/
@Component
public class OssUtils {

    /**
     * 上传文件到OSS
     *
     * @param file      要上传的文件
     * @param directory 存储的目录（可选，如：avatars/）
     * @return 文件访问URL
     */
    public String uploadFile(MultipartFile file, String directory, String bucketName, String endpoint, String accessKeyId, String accessKeySecret) throws IOException {
        // 获取上传的文件的输入流
        InputStream inputStream = file.getInputStream();

        // 生成唯一文件名
        String originalFilename = file.getOriginalFilename();
        if (StrUtil.isEmpty(originalFilename)) {
            originalFilename = DateUtil.format(new Date(), "yyyyMMddHHmmss");
        }
        String extension = originalFilename.substring(originalFilename.lastIndexOf("."));
        String fileName = (directory != null ? directory : "") + UUID.randomUUID().toString() + extension;

        // 创建OSSClient实例
        OSS ossClient = new OSSClientBuilder().build(endpoint, accessKeyId, accessKeySecret);
        try {
            // 上传文件到OSS
            ossClient.putObject(bucketName, fileName, inputStream);

            // 构建文件访问路径
            return "https://" + bucketName + "." + endpoint + "/" + fileName;
        } finally {
            // 关闭OSSClient
            if (ossClient != null) {
                ossClient.shutdown();
            }
            // 关闭输入流
            inputStream.close();
        }
    }

}
