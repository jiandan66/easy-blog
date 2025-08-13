package com.blog.modules.service.impl;


import com.blog.modules.entity.dto.FileDTO;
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
     * @param file    文件MultipartFile对象
     * @param fileDTO 文件数据
     * @return 文件数据
     */
    @Override
    public FileDTO uploadFile(MultipartFile file, FileDTO fileDTO) {
        return null;
    }

    /**
     * 文件DTO转换成文件VO
     *
     * @param fileDTO 文件DTO
     * @return 文件VO
     */
    @Override
    public FileVO fileDTOToFileVO(FileDTO fileDTO) {
        return null;
    }
}
