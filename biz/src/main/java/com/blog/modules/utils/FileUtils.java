package com.blog.modules.utils;


import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.io.FileUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.crypto.digest.DigestUtil;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.blog.exception.ServiceException;
import com.blog.modules.config.BlogConfig;
import com.blog.modules.entity.FileEntity;
import com.blog.modules.entity.dto.FileDTO;
import com.blog.modules.entity.query.FileQuery;
import com.blog.modules.entity.vo.FileVO;
import com.blog.modules.service.FileService;
import com.blog.modules.service.FileUploaderStrategy;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * 文件工具类
 *
 * @Author onion
 * @Date 2025/08/12 21:44
 **/
@Component
public class FileUtils {

    private final BlogConfig blogConfig;
    private final Map<String, FileUploaderStrategy> uploaderMap;
    private final FileService fileService;

    private volatile String storageType;

    public FileUtils(BlogConfig blogConfig, Map<String, FileUploaderStrategy> uploaderMap,
                     @Value("${blog.storageType}") String storageType, FileService fileService) {
        this.blogConfig = blogConfig;
        this.uploaderMap = uploaderMap;
        this.storageType = storageType;
        this.fileService = fileService;
    }

    /**
     * 上传文件
     *
     * @param file 文件数据
     * @return 文件数据
     */
    public FileVO uploadFile(MultipartFile file, String fileSha) {
        FileUploaderStrategy fileUploaderStrategy = getFileUploaderStrategy();
        // 获取文件sha512
        String fileSha512 = getFileSha512(file, fileSha);
        // 判断文件书否已经上传
        FileEntity fileEntity = fileService.getFileByIdFileSha(fileSha512);
        if (fileEntity != null) {
            fileEntity.setFileSha(null);
            fileEntity.setFileId(IdUtil.getSnowflakeNextId());
            fileService.insertFile(BeanUtil.copyProperties(fileEntity, FileDTO.class));
            return fileUploaderStrategy.fileDTOToFileVO(BeanUtil.copyProperties(fileEntity, FileDTO.class));
        }
        FileDTO fileDTO = fileUploaderStrategy.uploadFile(file, multipartFileToFileVO(file, fileSha512));
        fileService.insertFile(fileDTO);
        return BeanUtil.copyProperties(fileDTO, FileVO.class);
    }


    /**
     * 切换存储类型
     *
     * @param storageType 存储类型
     */
    public void switchStorageType(String storageType) {
        if (!uploaderMap.containsKey(storageType)) {
            throw new ServiceException("不支持的存储类型: " + storageType);
        }
        this.storageType = storageType;
        System.out.println("Switched storage to: " + storageType);
    }

    public FileDTO multipartFileToFileVO(MultipartFile file, String fileSha) {
        if (file.isEmpty() || file.getSize() == 0) {
            throw new ServiceException("不允许上传空文件！");
        }
        long id = IdUtil.getSnowflakeNextId();
        FileDTO.FileDTOBuilder fileVOBuilder = FileDTO.builder()
                // 原始文件名
                .fileOrigName(file.getOriginalFilename())
                .fileId(id)
                // 存储桶
                .bucketName(blogConfig.getBucketName())
                // 唯一文件名
                .fileName(id + (StrUtil.isNotBlank(FileUtil.extName(file.getOriginalFilename())) ? ("." + FileUtil.extName(file.getOriginalFilename())) : ""))
                // 定义文件路径
                .filePath(new SimpleDateFormat("yyyy/MM/dd/").format(new Date()))
                .fileSize(String.valueOf(file.getSize()))
                .fileType(FileUtil.extName(file.getOriginalFilename()));
        try {
            fileVOBuilder.fileSha(StrUtil.isNotBlank(fileSha) ? fileSha : DigestUtil.sha512Hex(file.getInputStream()));
        } catch (IOException e) {
            throw new ServiceException("读取文件失败，错误信息：" + e.getMessage());
        }
        return fileVOBuilder.build();
    }

    public String getFileSha512(MultipartFile file, String fileSha) {
        if (StrUtil.isNotBlank(fileSha)) {
            return fileSha;
        }
        try {
            return DigestUtil.sha512Hex(file.getInputStream());
        } catch (IOException e) {
            throw new ServiceException("读取文件失败，错误信息：" + e.getMessage());
        }
    }

    /**
     * 分页查询文件
     *
     * @param fileQuery 查询参数
     * @return 文件列表
     */
    public IPage<?> pageFile(FileQuery fileQuery) {
        FileUploaderStrategy fileUploaderStrategy = getFileUploaderStrategy();
        IPage iPage = fileService.pageFile(fileQuery);
        List<FileVO> fileVOList = BeanUtil.copyToList(iPage.getRecords(), FileVO.class);
        fileUploaderStrategy.updateFileUrl(fileVOList);
        iPage.setRecords(fileVOList);
        return iPage;
    }

    public FileUploaderStrategy getFileUploaderStrategy() {
        FileUploaderStrategy fileUploaderStrategy = uploaderMap.get(storageType);
        if (fileUploaderStrategy == null) {
            throw new ServiceException("不支持的存储类型: " + storageType);
        }
        return fileUploaderStrategy;
    }


}
