package com.blog.modules.service.impl;


import cn.hutool.core.bean.BeanUtil;
import com.blog.exception.ServiceException;
import com.blog.modules.config.AliyunConfig;
import com.blog.modules.entity.dto.FileDTO;
import com.blog.modules.entity.vo.FileVO;
import com.blog.modules.service.FileUploaderStrategy;
import com.blog.modules.utils.AliyunOssUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;

/**
 * 阿里云文件上传接口
 *
 * @Author onion
 * @Date 2025/08/12 21:32
 **/
@Slf4j
@Component("aliyun")
@RequiredArgsConstructor
public class AliyunUploader implements FileUploaderStrategy {

    private final AliyunConfig aliyunConfig;
    private final AliyunOssUtils aliyunOssUtils;

    /**
     * 上传文件
     *
     * @param file    文件MultipartFile对象
     * @param fileDTO 文件数据
     * @return 文件数据
     */
    @Override
    public FileDTO uploadFile(MultipartFile file, FileDTO fileDTO) {
        try (InputStream inputStream = file.getInputStream()) {
            // 上传文件到OSS
            aliyunOssUtils.putObject(fileDTO.getBucketName(), fileDTO.getFilePath() + fileDTO.getFileName(), inputStream);
            fileDTO.setFileUrl("https://" + fileDTO.getBucketName() + "." + aliyunConfig.getEndpoint() + "/" + fileDTO.getFilePath() + fileDTO.getFileName());
            return fileDTO;
        } catch (IOException e) {
            throw new ServiceException("上传文件失败，错误信息：" + e.getMessage());
        }
    }

    /**
     * 文件DTO转换成文件VO
     *
     * @param fileDTO 文件DTO
     * @return 文件VO
     */
    @Override
    public FileVO fileDTOToFileVO(FileDTO fileDTO) {
        FileVO fileVO = BeanUtil.copyProperties(fileDTO, FileVO.class);
        fileVO.setFileUrl("https://" + fileDTO.getBucketName() + "." + aliyunConfig.getEndpoint() + "/" + fileDTO.getFilePath() + fileDTO.getFileName());
        return fileVO;
    }
}
