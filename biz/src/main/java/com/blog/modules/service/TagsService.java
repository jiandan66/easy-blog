package com.blog.modules.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.blog.modules.entity.TagsEntity;
import com.blog.modules.entity.dto.TagDTO;
import com.blog.modules.entity.query.TagQuery;
import com.blog.modules.entity.vo.TagVO;

import java.util.List;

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
     *
     * @param tag 标签数据
     * @return 是否成功
     */
    Boolean insertTag(TagDTO tag);

    /**
     * 更新标签
     *
     * @param tag 标签数据
     * @return 是否成功
     */
    Boolean updateTag(TagDTO tag);

    /**
     * 删除标签
     *
     * @param tagId 标签id
     * @return 是否成功
     */
    Boolean deleteTag(String tagId);

    /**
     * 根据名称查询标签
     *
     * @param tagName 抱歉名称
     * @return 标签列表
     */
    List<TagVO> listTagByTagName(String tagName);

    /**
     * 分页查询标签列表
     *
     * @param tagQuery 标签查询数据
     * @return 标签分页列表
     */
    IPage<?> pageTag(TagQuery tagQuery);


}
