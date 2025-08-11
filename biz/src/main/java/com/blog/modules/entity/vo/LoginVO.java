package com.blog.modules.entity.vo;

import com.blog.modules.entity.MenuEntity;
import lombok.Data;

import java.util.List;

/**
 * @Description:
 * @Author: hwk
 * @Date: 2025-08-05 17:56
 * @Version: 1.0
 **/
@Data
public class LoginVO {
    /**
     *  token
     */
    private String token;
    /**
     *  用户名
     */
    private String userName;
    /**
     *  菜单列表
     */
    private List<MenuEntity> menuList;
}
