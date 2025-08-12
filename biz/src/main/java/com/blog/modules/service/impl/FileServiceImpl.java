package com.blog.modules.service.impl;

import com.blog.modules.entity.FileEntity;
import com.blog.modules.mapper.FileMapper;
import com.blog.modules.service.FileService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 博客文件表 服务实现类
 * </p>
 *
 * @author hwk
 * @since 2025-08-12
 */
@Service
public class FileServiceImpl extends ServiceImpl<FileMapper, FileEntity> implements FileService {

}
