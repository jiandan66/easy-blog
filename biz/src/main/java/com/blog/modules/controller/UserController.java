package com.blog.modules.controller;

import com.blog.modules.entity.dto.UserDTO;
import com.blog.modules.service.UserService;
import com.blog.response.RestResponse;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * <p>
 * user;用户表 前端控制器
 * </p>
 *
 * @author hwk
 * @since 2025-08-06
 */
@RestController
@RequestMapping("/user")
@Slf4j
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;


    @PostMapping(value = "/insertUser")
    @Operation(summary = "新增用户", description = "新增用户")
    public RestResponse<?> sendInsertMsg(@Valid @RequestBody UserDTO userDTO) {
        return RestResponse.success(userService.insertUser(userDTO));
    }


}
