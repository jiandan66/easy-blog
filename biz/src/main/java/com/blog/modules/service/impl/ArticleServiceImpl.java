package com.blog.modules.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.IdUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.blog.modules.entity.ArticleEntity;
import com.blog.modules.entity.dto.ArticleDTO;
import com.blog.modules.entity.dto.TagsArticleDTO;
import com.blog.modules.entity.query.ArticleQuery;
import com.blog.modules.entity.vo.ArticleVO;
import com.blog.modules.mapper.ArticleMapper;
import com.blog.modules.service.ArticleService;
import com.blog.modules.service.TagsArticleService;
import com.blog.utils.PageResultsUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * <p>
 * 博客文章表 服务实现类
 * </p>
 *
 * @author hwk
 * @since 2025-08-11
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class ArticleServiceImpl extends ServiceImpl<ArticleMapper, ArticleEntity> implements ArticleService {

    private final TagsArticleService tagsArticleService;

    /**
     * 新增文章
     *
     * @param article 文章数据
     * @return 是否成功
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean insertArticle(ArticleDTO article) {
        ArticleEntity articleEntity = BeanUtil.copyProperties(article, ArticleEntity.class);
        articleEntity.setArticleId(IdUtil.getSnowflakeNextId());
        tagsArticleService.insertTagsArticle(TagsArticleDTO.builder().tagId(article.getTagId())
                .articleId(articleEntity.getArticleId()).build());
        return articleEntity.insert();
    }

    /**
     * 修改文章
     *
     * @param article 文章数据
     * @return 是否成功
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean updateArticle(ArticleDTO article) {
        ArticleEntity articleEntity = BeanUtil.copyProperties(article, ArticleEntity.class);
        tagsArticleService.insertTagsArticle(TagsArticleDTO.builder().tagId(article.getTagId())
                .articleId(articleEntity.getArticleId()).build());
        return articleEntity.updateById();
    }

    /**
     * 删除文章
     *
     * @param articleId 文章id
     * @return 是否成功
     */
    @Override
    public Boolean deleteArticle(String articleId) {
        return this.removeById(articleId);
    }

    /**
     * 分页查询文章数据
     *
     * @param articleQuery 文章查询类
     * @return 分页文章数据
     */
    @Override
    public IPage<?> pageArticle(ArticleQuery articleQuery) {
        return PageResultsUtil.conversionResults(page(articleQuery.getPage(), new QueryWrapper<ArticleEntity>()
                .lambda()
                .orderByDesc(ArticleEntity::getCreateTime)), ArticleVO.class);
    }
}
