package com.blog.modules.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.blog.modules.entity.TagsArticleEntity;
import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 * 标签文章关联表 Mapper 接口
 * </p>
 *
 * @author hwk
 * @since 2025-08-11
 */
@Mapper
public interface TagsArticleMapper extends BaseMapper<TagsArticleEntity> {

}
