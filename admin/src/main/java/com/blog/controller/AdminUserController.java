package com.blog.controller;


import com.blog.modules.entity.dto.AdminUserDTO;
import com.blog.modules.entity.dto.LoginDTO;
import com.blog.modules.entity.dto.RegisterDTO;
import com.blog.modules.entity.query.AdminUserQuery;
import com.blog.modules.entity.vo.LoginVO;
import com.blog.modules.service.AdminUserService;
import com.blog.response.RestResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.web.bind.annotation.*;


/**
 * <p>
 * 后管账户 前端控制器
 * </p>
 *
 * @author hwk
 * @since 2025-08-05
 */
@Slf4j
@RestController
@RequestMapping("/user/")
@RequiredArgsConstructor
@Tag(name = "登录管理", description = "登录相关操作API")
public class AdminUserController {

    @Resource
    private AdminUserService adminUserService;

    /**
     * 发送邮箱验证码
     *
     * @param loginDTO
     * @return
     */
    @PostMapping("emailCode")
    @Operation(summary = "发送验证码", description = "发送验证码",
            parameters = {@Parameter(description = "发送验证码", required = true, schema = @Schema(implementation = LoginDTO.class))})
    public RestResponse<?> emailCode(@RequestBody LoginDTO loginDTO) {
        adminUserService.sendEmailCode(loginDTO);
        return RestResponse.success();
    }

    /**
     * 注册
     *
     * @param registerDTO
     * @return
     */
    @PostMapping("register")
    @Operation(summary = "注册", description = "注册",
            parameters = {@Parameter(description = "注册", required = true, schema = @Schema(implementation = RegisterDTO.class))})
    public RestResponse<?> register(@RequestBody RegisterDTO registerDTO) {
        adminUserService.register(registerDTO);
        return RestResponse.success();
    }

    /**
     * 登录
     *
     * @param loginDTO
     * @return
     */

    @PostMapping("login")
    @Operation(summary = "登录", description = "登录",
            parameters = {@Parameter(description = "登录", required = true, schema = @Schema(implementation = LoginDTO.class))})
    public RestResponse<?> login(@RequestBody LoginDTO loginDTO) {
        LoginVO login = adminUserService.login(loginDTO);
        return RestResponse.success(login);
    }

    /**
     * 登录
     *
     * @param loginDTO
     * @return
     */

    @PostMapping("emailLogin")
    @Operation(summary = "邮箱登录", description = "邮箱登录",
            parameters = {@Parameter(description = "邮箱登录", required = true, schema = @Schema(implementation = LoginDTO.class))})
    public RestResponse<?> emailLogin(@RequestBody LoginDTO loginDTO) {
        LoginVO login = adminUserService.emailLogin(loginDTO);
        return RestResponse.success(login);
    }

    /**
     * 获取图像验证码
     *
     * @param uuid
     */
    @GetMapping("captcha.jpg")
    @Operation(summary = "图像验证码", description = "图像验证码",
            parameters = {@Parameter(description = "UUID", required = true, in = ParameterIn.QUERY, schema = @Schema(type = "String"))})
    public RestResponse<?> captcha(String uuid) {
        String kaptChaImage = adminUserService.getKaptChaImage(uuid);
        return RestResponse.success(kaptChaImage);
    }

    /**
     * 校验验证码
     *
     * @param uuid
     * @param code
     */
    @GetMapping("checkCode")
    public RestResponse<?> checkCode(String uuid, String code) {
        adminUserService.checkCode(uuid, code);
        return RestResponse.success();
    }

    /**
     * 分页查询
     *
     * @param adminUserQuery
     * @return
     */
    @PostMapping("pageList")
    @RequiresPermissions("sysUser:pageList")
    public RestResponse<?> pageList(@RequestBody AdminUserQuery adminUserQuery) {
        return RestResponse.success(adminUserService.pageList(adminUserQuery));
    }

    /**
     * 新增或修改用户
     *
     * @param adminUserDTO
     * @return
     */
    @PostMapping("saveOrUpdateUser")
    @RequiresPermissions("sysUser:saveOrUpdateUser")
    public RestResponse<?> saveOrUpdateUser(@RequestBody AdminUserDTO adminUserDTO) {
        adminUserService.saveOrUpdateUser(adminUserDTO);
        return RestResponse.success();
    }
}

