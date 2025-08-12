package com.blog.modules.service.impl;


import com.blog.modules.entity.vo.FileVO;
import com.blog.modules.service.FileUploaderStrategy;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

/**
 * minio文件上传服务
 *
 * @Author onion
 * @Date 2025/08/12 21:31
 **/
@Component("minio")
public class MinioUploader implements FileUploaderStrategy {


    /**
     * 上传文件
     *
     * @param file 文件数据
     * @return 文件数据
     */
    @Override
    public FileVO uploadFile(MultipartFile file) {
        return null;
    }
}
