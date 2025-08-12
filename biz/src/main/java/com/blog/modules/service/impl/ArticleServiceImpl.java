package com.blog.modules.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.blog.exception.ServiceException;
import com.blog.modules.entity.ArticleEntity;
import com.blog.modules.entity.TagsArticleEntity;
import com.blog.modules.entity.TagsEntity;
import com.blog.modules.entity.dto.ArticleDTO;
import com.blog.modules.entity.dto.TagsArticleDTO;
import com.blog.modules.entity.query.ArticleQuery;
import com.blog.modules.entity.vo.ArticleVO;
import com.blog.modules.entity.vo.TagVO;
import com.blog.modules.mapper.ArticleMapper;
import com.blog.modules.service.ArticleService;
import com.blog.modules.service.TagsArticleService;
import com.blog.modules.service.TagsService;
import com.blog.utils.PageResultsUtil;
import jakarta.annotation.Resource;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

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

    @Resource
    private TagsService tagsService;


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
        List<String> tagId = articleQuery.getTagId();
        List<String> articleIdList = new ArrayList<>();
        if (tagId != null && !tagId.isEmpty()) {
            articleQuery.setTagId(tagId);
            List<TagsArticleEntity> list = tagsArticleService.lambdaQuery().in(TagsArticleEntity::getTagId, tagId).list();
            articleIdList = list.stream().map(TagsArticleEntity::getArticleId).toList().stream().map(String::valueOf).toList();
        }
        IPage<?> page = PageResultsUtil.conversionResults(page(articleQuery.getPage(), new QueryWrapper<ArticleEntity>()
                .lambda()
                .like(StrUtil.isNotBlank(articleQuery.getTitle()), ArticleEntity::getTitle, articleQuery.getTitle())
                .eq(articleQuery.getStatus() != null, ArticleEntity::getStatus, articleQuery.getStatus())
                .in(!articleIdList.isEmpty(), ArticleEntity::getArticleId, articleIdList)
                .orderByDesc(ArticleEntity::getCreateTime)), ArticleVO.class);
        List<?> records = page.getRecords();
        for (Object obj : records) {
            ArticleVO record = (ArticleVO) obj;
            String articleId = record.getArticleId();
            List<TagsArticleEntity> list = tagsArticleService.lambdaQuery().eq(TagsArticleEntity::getArticleId, articleId).list();
            List<Long> longList = list.stream().map(TagsArticleEntity::getTagId).toList();
            List<TagsEntity> tagsEntities = tagsService.lambdaQuery().in(TagsEntity::getTagId, longList).list();
            record.setTagList(BeanUtil.copyToList(tagsEntities, TagVO.class));
        }
        return page;
    }

    @Override
    public ArticleVO getArticleById(String articleId) {
        ArticleEntity articleEntity = this.getById(articleId);
        if (articleEntity == null) {
            throw new ServiceException("文章不存在");
        }
        List<TagsArticleEntity> list = tagsArticleService.lambdaQuery().eq(TagsArticleEntity::getArticleId, articleId).list();
        List<Long> longList = list.stream().map(TagsArticleEntity::getTagId).toList();
        List<TagsEntity> tagsEntities = tagsService.lambdaQuery().in(TagsEntity::getTagId, longList).list();
        ArticleVO articleVO = BeanUtil.copyProperties(articleEntity, ArticleVO.class);
        articleVO.setTagList(BeanUtil.copyToList(tagsEntities, TagVO.class));
        return articleVO;
    }
}
