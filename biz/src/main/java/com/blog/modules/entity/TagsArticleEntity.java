package com.blog.modules.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableLogic;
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
 * 标签文章关联表
 * </p>
 *
 * @author hwk
 * @since 2025-08-11
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
@TableName("blog_tags_article")
@EqualsAndHashCode(callSuper = true)
@Schema(name = "TagsArticleEntity", description = "标签文章关联表")
public class TagsArticleEntity extends BaseEntity<TagsArticleEntity> {

    private static final long serialVersionUID = 1L;

    /**
     * 标签id
     */
    @TableField("tag_id")
    @Schema(description = "标签id")
    private Long tagId;

    /**
     * 文章id
     */
    @TableField("article_id")
    @Schema(description = "文章id")
    private Long articleId;

    /**
     * 删除标记
     */
    @TableLogic
    @TableField("is_del")
    @Schema(description = "删除标记")
    private Integer isDel;


    @Override
    public Serializable pkVal() {
        return null;
    }
}
