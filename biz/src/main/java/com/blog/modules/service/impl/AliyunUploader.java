package com.blog.modules.service.impl;


import cn.hutool.core.io.FileUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.crypto.digest.DigestUtil;
import com.aliyun.oss.OSS;
import com.aliyun.oss.OSSClientBuilder;
import com.blog.constant.GlobalConstant;
import com.blog.exception.ServiceException;
import com.blog.modules.config.AliyunConfig;
import com.blog.modules.entity.vo.FileVO;
import com.blog.modules.service.FileUploaderStrategy;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.util.Date;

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

    /**
     * 上传文件
     *
     * @param file 文件数据
     * @return 文件数据
     */
    @Override
    public FileVO uploadFile(MultipartFile file) {
        if (file.isEmpty() || file.getSize() == 0) {
            throw new ServiceException("不允许上传空文件！");
        }
        try (InputStream inputStream = file.getInputStream()) {
            long id = IdUtil.getSnowflakeNextId();
            FileVO.FileVOBuilder fileVOBuilder = FileVO.builder();
            // 原始文件名
            fileVOBuilder.fileOrigName(file.getOriginalFilename());
            fileVOBuilder.fileId(id);
            // 唯一文件名
            fileVOBuilder.fileName(id + (StrUtil.isNotBlank(FileUtil.extName(file.getOriginalFilename())) ? ("." + FileUtil.extName(file.getOriginalFilename())) : ""));
            // 定义文件路径
            String filePath = new SimpleDateFormat("yyyy/MM/dd/").format(new Date());
            fileVOBuilder.filePath(filePath);
            fileVOBuilder.fileSize(String.valueOf(file.getSize()));
            // 文件存储桶
            fileVOBuilder.bucketName(StrUtil.isNotBlank(aliyunConfig.getBucketName()) ? aliyunConfig.getBucketName() : GlobalConstant.DEFAULT_BUCKET_NAME);
            fileVOBuilder.fileType(FileUtil.extName(file.getOriginalFilename()));
            fileVOBuilder.fileSha(DigestUtil.sha512Hex(file.getInputStream()));
            FileVO fileVO = fileVOBuilder.build();
            // 创建OSSClient实例
            OSS ossClient = new OSSClientBuilder().build(aliyunConfig.getEndpoint(), aliyunConfig.getAccessKeyId(), aliyunConfig.getAccessKeySecret());
            // 上传文件到OSS
            ossClient.putObject(fileVO.getBucketName(), fileVO.getFilePath() + fileVO.getFileName(), inputStream);
            fileVO.setFileUrl("https://" + fileVO.getBucketName() + "." + aliyunConfig.getEndpoint() + "/" + fileVO.getFilePath() + fileVO.getFileName());
            return fileVO;
        } catch (IOException e) {
            throw new ServiceException("上传文件失败，错误信息：" + e.getMessage());
        }
    }

}
