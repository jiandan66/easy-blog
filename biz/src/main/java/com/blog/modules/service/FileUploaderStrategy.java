package com.blog.modules.service;


import com.blog.modules.entity.vo.FileVO;
import org.springframework.web.multipart.MultipartFile;

/**
 * 文件上传策略接口
 *
 * @Author onion
 * @Date 2025/08/12 20:45
 **/
public interface FileUploaderStrategy {

    /**
     * 上传文件
     *
     * @param file 文件数据
     * @return 文件数据
     */
    FileVO uploadFile(MultipartFile file);

}
