package com.blog.modules.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.blog.modules.entity.FileEntity;
import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 * 博客文件表 Mapper 接口
 * </p>
 *
 * @author hwk
 * @since 2025-08-12
 */
@Mapper
public interface FileMapper extends BaseMapper<FileEntity> {

}
