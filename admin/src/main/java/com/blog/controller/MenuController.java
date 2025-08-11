package com.blog.controller;

import com.blog.modules.adminDTO.MenuDTO;
import com.blog.modules.entity.MenuEntity;
import com.blog.modules.service.MenuService;
import com.blog.modules.service.UserMenuService;
import com.blog.response.RestResponse;
import jakarta.annotation.Resource;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @Description: 菜单控制器
 * @Author: hwk
 * @Date: 2025-08-07 10:58
 * @Version: 1.0
 **/
@RestController
@RequestMapping("/menu/")
public class MenuController extends BaseController {

    @Resource
    private MenuService menuService;


    /**
     * 获取用户菜单
     *
     * @return
     */
    @GetMapping("list")
    @RequiresPermissions("menu:user:list")
    public RestResponse<?> userList() {
        List<MenuEntity> userMenuList = menuService.getMenuList();
        return RestResponse.success(userMenuList);
    }

    /**
     * 新增或更新菜单
     *
     * @return
     */
    @PostMapping("saveOrUpdate")
    @RequiresPermissions("menu:user:saveOrUpdate")
    public RestResponse<?> saveOrUpdate(@RequestBody MenuDTO menuDTO) {
        menuService.saveOrUpdateMenu(menuDTO);
        return RestResponse.success();
    }

    /**
     * 删除菜单
     *
     * @return
     */
    @GetMapping("delete/{id}")
    @RequiresPermissions("menu:user:delete")
    public RestResponse<?> delete(@PathVariable("id") Long id) {
        menuService.deleteMenu(id);
        return RestResponse.success();
    }
}
