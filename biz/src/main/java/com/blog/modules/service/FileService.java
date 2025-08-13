package com.blog.modules.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.blog.modules.entity.FileEntity;
import com.blog.modules.entity.dto.FileDTO;
import com.blog.modules.entity.query.FileQuery;

/**
 * <p>
 * 博客文件表 服务类
 * </p>
 *
 * @author hwk
 * @since 2025-08-12
 */
public interface FileService extends IService<FileEntity> {

    /**
     * 新增文件数据
     *
     * @param fileDTO 文件数据
     * @return 新增结果
     */
    Boolean insertFile(FileDTO fileDTO);

    /**
     * 根据文件摘要获取文件
     *
     * @param fileSha 文件摘要
     * @return 文件信息
     */
    FileEntity getFileByIdFileSha(String fileSha);

    /**
     * 删除文件
     *
     * @param fileId 文件id
     * @return 删除结果
     */
    Boolean deleteFile(String fileId);

    /**
     * 分页查询文件
     *
     * @param fileQuery 查询参数
     * @return 文件列表
     */
    IPage<?> pageFile(FileQuery fileQuery);


}
