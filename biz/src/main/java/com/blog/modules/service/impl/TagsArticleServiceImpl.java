package com.blog.modules.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.blog.modules.entity.TagsArticleEntity;
import com.blog.modules.entity.dto.TagsArticleDTO;
import com.blog.modules.entity.query.TagsArticleQuery;
import com.blog.modules.mapper.TagsArticleMapper;
import com.blog.modules.service.TagsArticleService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 标签文章关联表 服务实现类
 * </p>
 *
 * @author hwk
 * @since 2025-08-11
 */
@Service
public class TagsArticleServiceImpl extends ServiceImpl<TagsArticleMapper, TagsArticleEntity> implements TagsArticleService {

    /**
     * 新增标签文章关联记录
     *
     * @param tagsArticleDTO 标签文章关联数据
     * @return 是否成功
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean insertTagsArticle(@Valid TagsArticleDTO tagsArticleDTO) {
        // 首先清空关联记录
        deleteTagsArticle(String.valueOf(tagsArticleDTO.getArticleId()));
        List<TagsArticleEntity> tagsArticleEntities = new ArrayList<>();
        tagsArticleDTO.getTagId().forEach(tagId ->
                tagsArticleEntities.add(TagsArticleEntity.builder().tagId(Long.valueOf(tagId))
                        .articleId(tagsArticleDTO.getArticleId()).build()));
        return this.saveBatch(tagsArticleEntities);
    }

    /**
     * 删除标签文章关联记录
     *
     * @param articleId 文章id
     * @return 是否成功
     */
    @Override
    public Boolean deleteTagsArticle(String articleId) {
        return this.remove(new LambdaQueryWrapper<TagsArticleEntity>().eq(TagsArticleEntity::getArticleId, articleId));
    }

    /**
     * 查询标签文章关联记录
     *
     * @param tagsArticleQuery 标签文章关联查询对象
     * @return 查询列表
     */
    @Override
    public List<TagsArticleEntity> listTagsArticle(TagsArticleQuery tagsArticleQuery) {
        return BeanUtil.copyToList(this.list(new LambdaQueryWrapper<TagsArticleEntity>()
                .eq(tagsArticleQuery.getArticleId() != null, TagsArticleEntity::getArticleId, tagsArticleQuery.getArticleId())), TagsArticleEntity.class);
    }
}
