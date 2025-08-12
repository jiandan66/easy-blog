package com.blog.modules.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.blog.modules.entity.ArticleEntity;
import com.blog.modules.entity.dto.ArticleDTO;
import com.blog.modules.entity.query.ArticleQuery;
import com.blog.modules.entity.vo.ArticleVO;

/**
 * <p>
 * 博客文章表 服务类
 * </p>
 *
 * @author hwk
 * @since 2025-08-11
 */
public interface ArticleService extends IService<ArticleEntity> {

    /**
     * 新增文章
     *
     * @param article 文章数据
     * @return 是否成功
     */
    Boolean insertArticle(ArticleDTO article);

    /**
     * 修改文章
     *
     * @param article 文章数据
     * @return 是否成功
     */
    Boolean updateArticle(ArticleDTO article);

    /**
     * 删除文章
     *
     * @param articleId 文章id
     * @return 是否成功
     */
    Boolean deleteArticle(String articleId);

    /**
     * 分页查询文章数据
     *
     * @param articleQuery 文章查询类
     * @return 分页文章数据
     */
    IPage<?> pageArticle(ArticleQuery articleQuery);

    /**
     * 获取文章详情
     * @param articleId
     * @return
     */
    ArticleVO getArticleById(String articleId);

}
