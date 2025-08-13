package com.blog.modules.service;


import com.blog.modules.entity.dto.FileDTO;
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
     * @param file    文件MultipartFile对象
     * @param fileDTO 文件数据
     * @return 文件数据
     */
    FileDTO uploadFile(MultipartFile file, FileDTO fileDTO);


    /**
     * 文件DTO转换成文件VO
     *
     * @param fileDTO 文件DTO
     * @return 文件VO
     */
    FileVO fileDTOToFileVO(FileDTO fileDTO);

}
