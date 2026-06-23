package com.blog.controller;

import com.blog.modules.entity.MenuEntity;
import com.blog.modules.entity.dto.UserMenuDTO;
import com.blog.modules.service.UserMenuService;
import com.blog.response.RestResponse;
import jakarta.annotation.Resource;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @Description 用户权限
 * @Author huqing
 * @Date 2026/6/23 10:56
 **/
@RestController
@RequestMapping("/user/menu/")
public class UserMenuController extends BaseController{


    @Resource
    private UserMenuService userMenuService;

    /**
     * 分配权限
     *
     * @param userMenuDTO
     * @return
     */
    @PostMapping("allotMenu")
    @RequiresPermissions("sys:menu:allotMenu")
    public RestResponse<?> allotMenu(@RequestBody UserMenuDTO userMenuDTO) {
        userMenuDTO.setCreateUserId(getUserId().intValue());
        userMenuService.allotMenu(userMenuDTO);
        return RestResponse.success();
    }

    /**
     * 修改已分配权限
     *
     * @param userMenuDTO
     * @return
     */
    @PostMapping("updateMenu")
    @RequiresPermissions("sys:menu:updateMenu")
    public RestResponse<?> updateMenu(@RequestBody UserMenuDTO userMenuDTO) {
        userMenuDTO.setCreateUserId(getUserId().intValue());
        userMenuService.updateMenu(userMenuDTO);
        return RestResponse.success();
    }


}
