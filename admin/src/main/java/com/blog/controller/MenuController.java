package com.blog.controller;

import com.blog.modules.entity.MenuEntity;
import com.blog.modules.entity.dto.MenuDTO;
import com.blog.modules.entity.vo.MenuVO;
import com.blog.modules.service.MenuService;
import com.blog.response.RestResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.annotation.Resource;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @Description: 菜单控制器
 * @Author: hwk
 * @Date: 2025-08-07 10:58
 * @Version: 1.0
 **/
@Slf4j
@RestController
@RequestMapping("/menu/")
@RequiredArgsConstructor
public class MenuController extends BaseController {

    @Resource
    private MenuService menuService;


    /**
     * 获取所有菜单
     *
     * @return
     */
    @GetMapping("list")
    @RequiresPermissions("menu:list")
    @Operation(summary = "菜单列表", description = "菜单列表")
    public RestResponse<?> userList() {
        List<MenuVO> userMenuList = menuService.getMenuList();
        return RestResponse.success(userMenuList);
    }

    /**
     * 用户拥有的菜单
     *
     * @return
     */
    @GetMapping("menu")
    public RestResponse<?> menu(Long userId) {
        List<MenuEntity> userMenuList = menuService.getUserMenuList(userId);
        return RestResponse.success().
                put("userMenuList",userMenuList);
    }

    /**
     * 新增或更新菜单
     *
     * @return
     */
    @PostMapping("saveOrUpdate")
    @RequiresPermissions("menu:saveOrUpdate")
    @Operation(summary = "新增or更新菜单", description = "新增or更新菜单",
            parameters = {@Parameter(description = "菜单数据", required = true, schema = @Schema(implementation = MenuDTO.class))})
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
    @RequiresPermissions("menu:delete")
    @Operation(summary = "删除菜单", description = "删除菜单",
            parameters = {@Parameter(description = "菜单id", required = true, in = ParameterIn.QUERY, schema = @Schema(type = "Long"))})
    public RestResponse<?> delete(@PathVariable("id") Long id) {
        menuService.deleteMenu(id);
        return RestResponse.success();
    }
}
