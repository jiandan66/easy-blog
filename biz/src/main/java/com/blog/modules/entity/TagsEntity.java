package com.blog.modules.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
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
 * @since 2025-08-10
 */
@Data
@Builder
@NoArgsConstructor
@TableName("blog_tags")
@AllArgsConstructor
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

    @Override
    public Serializable pkVal() {
        return this.tagId;
    }
}
