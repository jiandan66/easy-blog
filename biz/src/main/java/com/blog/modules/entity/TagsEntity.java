package com.blog.modules.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.blog.modules.entity.base.BaseEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 * 标签表
 * </p>
 *
 * @author hwk
 * @since 2025-08-11
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("blog_tags")
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = true)
@Schema(name = "TagsEntity", description = "标签表")
public class TagsEntity extends BaseEntity<TagsEntity> {

    private static final long serialVersionUID = 1L;

    /**
     * 标签id
     */
    @Schema(description = "标签id")
    @TableId(value = "tag_id", type = IdType.ASSIGN_ID)
    private Long tagId;

    /**
     * 标签名称
     */
    @TableField("tag_name")
    @Schema(description = "标签名称")
    private String tagName;

    /**
     * 标签类型
     */
    @TableField("tag_type")
    @Schema(description = "标签类型")
    private String tagType;

    /**
     * 删除标记
     */
    @TableLogic
    @TableField("is_del")
    @Schema(description = "删除标记")
    private Integer isDel;


    @Override
    public Serializable pkVal() {
        return this.tagId;
    }
}
