package com.blog.modules.entity.vo;

import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * @Description:
 * @Author: hwk
 * @Date: 2025-08-11 15:44
 * @Version: 1.0
 **/
@Data
public class MenuVO implements Serializable {

    private static final long serialVersionUID = 1L;

    private String id;

    /**
     * 父级id 一级为0
     */
    private String parentId;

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


    /**
     * 父菜单名称
     */
    private String parentName;

    private List<MenuVO> list;

    private List<MenuVO> buttonList;
}
