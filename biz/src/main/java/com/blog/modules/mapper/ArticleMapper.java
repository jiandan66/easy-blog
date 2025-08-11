package com.blog.modules.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.blog.modules.entity.ArticleEntity;
import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 * 博客文章表 Mapper 接口
 * </p>
 *
 * @author hwk
 * @since 2025-08-11
 */
@Mapper
public interface ArticleMapper extends BaseMapper<ArticleEntity> {

}
