package com.blog.modules.service.impl;


import cn.hutool.core.bean.BeanUtil;
import com.blog.modules.config.MinioConfig;
import com.blog.modules.entity.dto.FileDTO;
import com.blog.modules.entity.vo.FileVO;
import com.blog.modules.service.FileUploaderStrategy;
import com.blog.modules.utils.MinioUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/**
 * minio文件上传服务
 *
 * @Author onion
 * @Date 2025/08/12 21:31
 **/
@Slf4j
@Component("minio")
@RequiredArgsConstructor
public class MinioUploader implements FileUploaderStrategy {

    private final MinioUtils minioUtils;
    private final MinioConfig minioConfig;

    /**
     * 上传文件
     *
     * @param file    文件MultipartFile对象
     * @param fileDTO 文件数据
     * @return 文件数据
     */
    @Override
    public FileDTO uploadFile(MultipartFile file, FileDTO fileDTO) {
        minioUtils.putObject(file, fileDTO);
        fileDTO.setFileUrl(Boolean.TRUE.equals(minioConfig.getSecure()) ? "https" : "http"
                + "://" + minioConfig.getEndpoint() + ":" + minioConfig.getPort()
                + "/" + fileDTO.getBucketName() + "/" + fileDTO.getFilePath() + fileDTO.getFileName());
        return fileDTO;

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
        fileVO.setFileUrl(Boolean.TRUE.equals(minioConfig.getSecure()) ? "https" : "http"
                + "://" + minioConfig.getEndpoint() + ":" + minioConfig.getPort()
                + "/" + fileDTO.getBucketName() + "/" + fileDTO.getFilePath() + fileDTO.getFileName());
        return fileVO;
    }

    /**
     * 文件DTO转换成文件VO
     *
     * @param fileDTOList 文件DTO列表
     * @return 文件列表
     */
    @Override
    public List<FileVO> fileDTOToFileVO(List<FileDTO> fileDTOList) {
        List<FileVO> fileVOList = BeanUtil.copyToList(fileDTOList, FileVO.class);
        fileVOList.forEach(file ->
                file.setFileUrl(Boolean.TRUE.equals(minioConfig.getSecure()) ? "https" : "http"
                        + "://" + minioConfig.getEndpoint() + ":" + minioConfig.getPort()
                        + "/" + file.getBucketName() + "/" + file.getFilePath() + file.getFileName()));
        return fileVOList;
    }


    /**
     * 更新文件url
     *
     * @param fileVOList 文件列表
     * @return 文件列表
     */
    @Override
    public List<FileVO> updateFileUrl(List<FileVO> fileVOList) {
        fileVOList.forEach(file ->
                file.setFileUrl(Boolean.TRUE.equals(minioConfig.getSecure()) ? "https" : "http"
                        + "://" + minioConfig.getEndpoint() + ":" + minioConfig.getPort()
                        + "/" + file.getBucketName() + "/" + file.getFilePath() + file.getFileName()));
        return fileVOList;
    }
}
