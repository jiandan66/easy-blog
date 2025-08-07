package com.blog.controller;

import com.blog.modules.entity.MenuEntity;
import com.blog.modules.service.MenuService;
import com.blog.modules.service.UserMenuService;
import com.blog.response.RestResponse;
import jakarta.annotation.Resource;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * @Description: 菜单控制器
 * @Author: hwk
 * @Date: 2025-08-07 10:58
 * @Version: 1.0
 **/
@RestController
@RequestMapping("/menu/")
public class MenuController extends BaseController{

    @Resource
    private MenuService menuService;

    @Resource
    private UserMenuService userMenuService;

    /**
     * 获取所有菜单
     * @return
     */
    @GetMapping("all")
    @RequiresPermissions("menu:all")
    public RestResponse<?> list() {
        return RestResponse.success(menuService.list());
    }

    /**
     * 获取用户菜单
     * @return
     */
    @GetMapping("user/list")
    @RequiresPermissions("menu:user:list")
    public RestResponse<?> userList() {
        List<MenuEntity> userMenuList = userMenuService.getUserMenuList(getUserId());
        return RestResponse.success(userMenuList);
    }
}
