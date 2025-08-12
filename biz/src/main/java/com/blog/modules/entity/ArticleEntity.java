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

import java.io.Serial;
import java.io.Serializable;

/**
 * <p>
 * 博客文章表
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
@TableName("blog_article")
@EqualsAndHashCode(callSuper = true)
@Schema(name = "ArticleEntity", description = "博客文章表")
public class ArticleEntity extends BaseEntity<ArticleEntity> {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 文章id
     */
    @Schema(description = "文章id")
    @TableId(value = "article_id", type = IdType.ASSIGN_ID)
    private Long articleId;

    /**
     * 标题
     */
    @TableField("title")
    @Schema(description = "标题")
    private String title;

    /**
     * 内容
     */
    @TableField("content")
    @Schema(description = "内容")
    private String content;

    /**
     * 封面
     */
    @TableField("front_cover")
    @Schema(description = "封面")
    private String frontCover;

    /**
     * 状态 0草稿 1发布 2下架
     */
    @TableField("status")
    @Schema(description = "状态 0草稿 1发布 2下架")
    private Integer status;


    /**
     * 删除标记
     */
    @TableLogic
    @TableField("is_del")
    @Schema(description = "删除标记")
    private Integer isDel;


    @Override
    public Serializable pkVal() {
        return this.articleId;
    }
}
