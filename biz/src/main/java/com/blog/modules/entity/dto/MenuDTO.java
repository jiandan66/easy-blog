package com.blog.modules.entity.dto;


import lombok.Data;

/**
 * @Description: 菜单入参
 * @Author: hwk
 * @Date: 2025-08-08 15:21
 * @Version: 1.0
 **/
@Data
public class MenuDTO {

    private Long id;

    /**
     * 父级id 一级为0
     */
    private Long parentId;

    /**
     * 菜单名称
     */
    private String name;

    /**
     * 授权多个逗号分割
     */
    private String perms;

    /**
     * 类型   0：目录   1：菜单   2：按钮
     */

    private Integer type;

    /**
     * 菜单url
     */
    private String url;

    /**
     * icon图标
     */
    private String icon;

    /**
     * 排序 越小越靠前
     */
    private Integer sort;

}
