package com.blog.modules.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.io.Serial;
import java.io.Serializable;

/**
 * <p>
 * 用户菜单关联表
 * </p>
 *
 * @author hwk
 * @since 2025-08-06
 */
@Getter
@Setter
@ToString
@TableName("blog_user_menu")
public class UserMenuEntity implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 用户id
     */
    @TableField("user_id")
    private Integer userId;

    /**
     * 菜单id
     */
    @TableField("menu_id")
    private Integer menuId;

    /**
     * 创建人id
     */
    @TableField("create_user_id")
    private Integer createUserId;

    /**
     * 逻辑删除（0：未删除 1：删除）
     */
    @TableField("is_delete")
    private Integer isDelete;
}
