package com.blog.modules.utils;

import com.aliyun.oss.OSS;
import com.aliyun.oss.OSSClientBuilder;
import com.aliyun.oss.model.Bucket;
import com.aliyun.oss.model.CannedAccessControlList;
import com.aliyun.oss.model.CreateBucketRequest;
import com.blog.modules.config.AliyunConfig;
import com.blog.modules.config.BlogConfig;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.io.InputStream;
import java.util.List;

/**
 * @Description: 阿里云oss
 * @Author: hwk
 * @Date: 2025-08-11 17:38
 * @Version: 1.0
 **/
@Component
@RequiredArgsConstructor
public class AliyunOssUtils {

    private final BlogConfig blogConfig;
    private final AliyunConfig aliyunConfig;

    private OSS ossClient;

    /**
     * 存储桶是否已经存在
     */
    private Boolean bucketIsExist = false;


    /**
     * 创建bucket
     */
    public void createBucket() {
        if (!bucketIsExist) {
            // 查找是否有bucket
            Bucket OssBucket = listBuckets().stream().filter(bucket -> bucket.getName().equals(blogConfig.getBucketName()))
                    .findAny().orElse(null);
            if (OssBucket == null) {
                // exist
                // 创建CreateBucketRequest对象。
                CreateBucketRequest createBucketRequest = new CreateBucketRequest(blogConfig.getBucketName());
                // 设置存储空间读写权限为公共读，默认为私有。
                createBucketRequest.setCannedACL(CannedAccessControlList.PublicRead);
                // 新增存储桶
                getAliyunOssSClient().createBucket(createBucketRequest);
            }
            bucketIsExist = true;
        }
    }

    /**
     * 获取当前地区的Bucket列表
     *
     * @return 当前地区的Bucket列表
     */
    public List<Bucket> listBuckets() {
        return getAliyunOssSClient().listBuckets();
    }

    /**
     * 上传文件
     *
     * @param bucketName 桶名称
     * @param key        路径，包括文件名
     * @param input      输入流
     */
    public void putObject(String bucketName, String key, InputStream input) {
        createBucket();
        getAliyunOssSClient().putObject(bucketName, key, input);
    }

    /**
     * 获取阿里云OSS客户端对象
     *
     * @return 阿里云OSS客户端对象
     */
    public OSS getAliyunOssSClient() {
        if (ossClient == null) {
            ossClient = new OSSClientBuilder().build(aliyunConfig.getEndpoint(), aliyunConfig.getAccessKeyId(), aliyunConfig.getAccessKeySecret());
        }
        return ossClient;
    }
}
