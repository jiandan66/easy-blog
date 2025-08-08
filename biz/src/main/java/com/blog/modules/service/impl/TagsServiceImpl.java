package com.blog.modules.service.impl;

import cn.hutool.core.util.IdUtil;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.blog.modules.entity.AdminUserEntity;
import com.blog.modules.entity.TagsEntity;
import com.blog.modules.entity.dto.TagDTO;
import com.blog.modules.mapper.TagsMapper;
import com.blog.modules.service.TagsService;
import com.blog.modules.utils.HttpContext;
import org.springframework.stereotype.Service;

import java.util.Optional;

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
        tagsEntity.setCreateBy(Optional.ofNullable(HttpContext.getUser()).orElse(new AdminUserEntity()).getId());
        return tagsEntity.insert();
    }
}
