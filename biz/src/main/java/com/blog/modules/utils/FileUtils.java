package com.blog.modules.utils;


import com.blog.modules.entity.vo.FileVO;
import com.blog.modules.service.FileUploaderStrategy;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.util.Map;

/**
 * 文件工具类
 *
 * @Author onion
 * @Date 2025/08/12 21:44
 **/
@Component
public class FileUtils {

    private final Map<String, FileUploaderStrategy> uploaderMap;
    private volatile String storageType;

    public FileUtils(Map<String, FileUploaderStrategy> uploaderMap,
                     @Value("${file.storageType}") String storageType) {
        this.uploaderMap = uploaderMap;
        this.storageType = storageType;
    }

    /**
     * 上传文件
     *
     * @param file
     * @return
     */
    public FileVO uploadFile(MultipartFile file) {
        FileUploaderStrategy fileUploaderStrategy = uploaderMap.get(storageType);
        if (fileUploaderStrategy == null) {
            throw new IllegalArgumentException("不支持的存储类型: " + storageType);
        }
        return fileUploaderStrategy.uploadFile(file);
    }

    /**
     * 切换存储类型
     *
     * @param storageType
     */
    public void switchStorageType(String storageType) {
        if (!uploaderMap.containsKey(storageType)) {
            throw new IllegalArgumentException("不支持的存储类型: " + storageType);
        }
        this.storageType = storageType;
        System.out.println("Switched storage to: " + storageType);
    }
}
