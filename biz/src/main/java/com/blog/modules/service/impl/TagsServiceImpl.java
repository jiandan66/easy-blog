package com.blog.modules.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.blog.modules.entity.TagsEntity;
import com.blog.modules.entity.dto.TagDTO;
import com.blog.modules.entity.query.TagQuery;
import com.blog.modules.entity.vo.TagVO;
import com.blog.modules.mapper.TagsMapper;
import com.blog.modules.service.TagsService;
import com.blog.utils.PageResultsUtil;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * <p>
 * tags;标签表 服务实现类
 * </p>
 *
 * @author hwk
 * @since 2025-08-08
 */
@Service
public class TagsServiceImpl extends ServiceImpl<TagsMapper, TagsEntity> implements TagsService {


    /**
     * 新增标签
     *
     * @param tag 标签数据
     * @return 是否成功
     */
    @Override
    public Boolean insertTag(TagDTO tag) {
        TagsEntity tagsEntity = TagsEntity.builder().tagName(tag.getTagName()).build();
        tagsEntity.setTagId(IdUtil.getSnowflakeNextId());
        tagsEntity.setTagType(tag.getTagType());
//        tagsEntity.setCreateBy(Optional.ofNullable(HttpContext.getUser()).orElse(new AdminUserEntity()).getId());
        return tagsEntity.insert();
    }

    /**
     * 更新标签
     *
     * @param tag 标签数据
     * @return 是否成功
     */
    @Override
    public Boolean updateTag(TagDTO tag) {
        TagsEntity tagsEntity = BeanUtil.copyProperties(tag, TagsEntity.class);
        tagsEntity.setTagType(tag.getTagType());
        return tagsEntity.updateById();
    }

    /**
     * 删除标签
     *
     * @param tagId 标签id
     * @return 是否成功
     */
    @Override
    public Boolean deleteTag(String tagId) {
        return this.removeById(tagId);
    }

    /**
     * 根据名称查询标签
     *
     * @param tagName 抱歉名称
     * @return 标签列表
     */
    @Override
    public List<TagVO> listTagByTagName(String tagName) {
        return BeanUtil.copyToList(this.list(new QueryWrapper<TagsEntity>().lambda()
                .like(TagsEntity::getTagName, tagName)), TagVO.class);
    }

    /**
     * 分页查询标签列表
     *
     * @param tagQuery 标签查询数据
     * @return 标签分页列表
     */
    @Override
    public IPage<?> pageTag(TagQuery tagQuery) {
        return PageResultsUtil.conversionResults(page(tagQuery.getPage(), new QueryWrapper<TagsEntity>().lambda()
                .like(StrUtil.isNotBlank(tagQuery.getTagName()), TagsEntity::getTagName, tagQuery.getTagName())
                .orderByDesc(TagsEntity::getCreateTime)), TagVO.class);
    }
}
