package com.blog.modules.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;

/**
 * <p>
 * 菜单管理
 * </p>
 *
 * @author hwk
 * @since 2025-08-06
 */
@Getter
@Setter
@ToString
@TableName("blog_menu")
public class MenuEntity implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private Long id;

    /**
     * 父级id 一级为0
     */
    @TableField("parent_id")
    private Integer parentId;

    /**
     * 菜单名称
     */
    @TableField("name")
    private String name;

    /**
     * 授权多个逗号分割
     */
    @TableField("perms")
    private String perms;

    /**
     * 类型   0：目录   1：菜单   2：按钮
     */
    @TableField("type")
    private Integer type;

    /**
     * 菜单url
     */
    @TableField("url")
    private String url;

    /**
     * icon图标
     */
    @TableField("icon")
    private String icon;

    /**
     * 排序 越小越靠前
     */
    @TableField("sort")
    private Integer sort;

    /**
     * 逻辑删除 0未删除 1已删除
     */
    @TableLogic
    @TableField("is_del")
    private Integer isDel;

    /**
     * 父菜单名称
     */
    @TableField(exist = false)
    private String parentName;

    @TableField(exist = false)
    private List<?> list;


    @TableField(exist = false)
    private List<?> buttonList;
}
