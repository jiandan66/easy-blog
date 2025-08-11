package com.blog.modules.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.blog.modules.entity.TagsArticleEntity;
import com.blog.modules.entity.dto.TagsArticleDTO;
import com.blog.modules.entity.query.TagsArticleQuery;

import java.util.List;

/**
 * <p>
 * 标签文章关联表 服务类
 * </p>
 *
 * @author hwk
 * @since 2025-08-11
 */
public interface TagsArticleService extends IService<TagsArticleEntity> {

    /**
     * 新增标签文章关联记录
     *
     * @param tagsArticleDTO 标签文章关联数据
     * @return 是否成功
     */
    Boolean insertTagsArticle(TagsArticleDTO tagsArticleDTO);

    /**
     * 删除标签文章关联记录
     *
     * @param articleId 文章id
     * @return 是否成功
     */
    Boolean deleteTagsArticle(String articleId);

    /**
     * 查询标签文章关联记录
     *
     * @param tagsArticleQuery 标签文章关联查询对象
     * @return 查询列表
     */
    List<TagsArticleEntity> listTagsArticle(TagsArticleQuery tagsArticleQuery);

}
