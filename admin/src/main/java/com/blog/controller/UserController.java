package com.blog.controller;

import com.blog.modules.entity.dto.UserDTO;
import com.blog.modules.entity.query.UserQuery;
import com.blog.modules.service.UserService;
import com.blog.response.RestResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.web.bind.annotation.*;

/**
 * <p>
 * user;用户表 前端控制器
 * </p>
 *
 * @author hwk
 * @since 2025-08-06
 */
@RestController
@RequestMapping("/modules/user")
@Slf4j
@RequiredArgsConstructor
@Tag(name = "用户接口", description = "用户管理相关接口")
public class UserController {

    private final UserService userService;


    @PostMapping(value = "/insertUser")
    @RequiresPermissions("user:insertUser")
    @Operation(summary = "新增用户", description = "新增用户",
            parameters = {@Parameter(description = "用户数据", required = true, schema = @Schema(implementation = UserDTO.class))})
    public RestResponse<?> sendInsertMsg(@Valid @RequestBody UserDTO userDTO) {
        return RestResponse.success(userService.insertUser(userDTO));
    }

    @PutMapping(value = "/updateUserByUserId")
    @RequiresPermissions("user:updateUserByUserId")
    @Operation(summary = "修改用户", description = "修改用户",
            parameters = {@Parameter(description = "用户数据", required = true, schema = @Schema(implementation = UserDTO.class))})
    public RestResponse<?> updateUserByUserId(@Valid @RequestBody UserDTO userDTO) {
        return RestResponse.success(userService.updateUserByUserId(userDTO));
    }

    @DeleteMapping(value = "/deleteUserByUserId")
    @RequiresPermissions("user:deleteUserByUserId")
    @Operation(summary = "删除用户", description = "删除用户",
            parameters = {@Parameter(description = "用户id", required = true, in = ParameterIn.QUERY, schema = @Schema(type = "String"))})
    public RestResponse<?> deleteUserByUserId(@Valid @RequestParam String userId) {
        return RestResponse.success(userService.deleteUserByUserId(userId));
    }

    @PutMapping(value = "/enabledOrDisabledUser")
    @RequiresPermissions("user:enabledOrDisabledUser")
    @Operation(summary = "启用或禁用用户", description = "启用或禁用用户",
            parameters = {@Parameter(description = "用户id", required = true, in = ParameterIn.QUERY, schema = @Schema(type = "String"))})
    public RestResponse<?> enabledOrDisabledUser(@Valid @RequestParam String userId) {
        return RestResponse.success(userService.enabledOrDisabledUser(userId));
    }

    @PostMapping(value = "/pageUser")
    @RequiresPermissions("user:pageUser")
    @Operation(summary = "分页查询用户列表", description = "分页查询用户列表",
            parameters = {@Parameter(description = "分页查询对象", required = true, schema = @Schema(implementation = UserQuery.class))})
    public RestResponse<?> pageUser(@Valid @RequestBody UserQuery userQuery) {
        return RestResponse.success(userService.pageUser(userQuery));
    }


}
