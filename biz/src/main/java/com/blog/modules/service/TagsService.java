package com.blog.modules.service;

import com.blog.modules.entity.TagsEntity;
import com.baomidou.mybatisplus.extension.service.IService;
import com.blog.modules.entity.dto.TagDTO;

/**
 * <p>
 * tags;标签表 服务类
 * </p>
 *
 * @author hwk
 * @since 2025-08-08
 */
public interface TagsService extends IService<TagsEntity> {

    /**
     * 新增标签
     * @param tag 标签数据
     * @return 是否成功
     */
    Boolean insertTag(TagDTO tag);


}
