package com.blog.modules.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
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
 * 博客友链表
 * </p>
 *
 * @author hwk
 * @since 2025-08-12
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
@TableName("blog_link_exchange")
@EqualsAndHashCode(callSuper = true)
@Schema(name = "LinkExchangeEntity", description = "博客友链表")
public class LinkExchangeEntity extends BaseEntity<LinkExchangeEntity> {

    private static final long serialVersionUID = 1L;

    /**
     * 链接id
     */
    @Schema(description = "链接id")
    @TableId(value = "link_id", type = IdType.ASSIGN_ID)
    private Long linkId;

    /**
     * 友链标题
     */
    @TableField("link_title")
    @Schema(description = "友链标题")
    private String linkTitle;

    /**
     * 链接地址
     */
    @TableField("link_url")
    @Schema(description = "链接地址")
    private String linkUrl;

    /**
     * 链接图标
     */
    @TableField("link_icon")
    @Schema(description = "链接图标")
    private String linkIcon;

    /**
     * 链接状态（是否展示）
     */
    @TableField("link_state")
    @Schema(description = "链接状态（是否展示）")
    private String linkState;

    /**
     * 删除标记
     */
    @TableLogic
    @TableField("is_del")
    @Schema(description = "删除标记")
    private Integer isDel;

    @Override
    public Serializable pkVal() {
        return this.linkId;
    }
}
