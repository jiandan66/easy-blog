package com.blog.controller;


import cn.hutool.core.util.IdUtil;
import com.blog.modules.adminDTO.LoginDTO;
import com.blog.modules.adminDTO.RegisterDTO;
import com.blog.modules.adminVO.LoginVO;
import com.blog.modules.service.AdminUserService;
import com.blog.response.RestResponse;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;


/**
 * <p>
 * 后管账户 前端控制器
 * </p>
 *
 * @author hwk
 * @since 2025-08-05
 */
@RestController
@RequestMapping("/user/")
public class AdminUserController {

    @Resource
    private AdminUserService adminUserService;

    /**
     * 发送邮箱验证码
     *
     * @param email
     * @return
     */
    @GetMapping("emailCode")
    public RestResponse<?> emailCode(@RequestParam String email) {
        adminUserService.sendEmailCode(email);
        return RestResponse.success();
    }

    /**
     * 注册
     *
     * @param registerDTO
     * @return
     */
    @PostMapping("register")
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
    public RestResponse<?> login(@RequestBody LoginDTO loginDTO) {
        LoginVO login = adminUserService.login(loginDTO);
        return RestResponse.success(login);
    }

    public static void main(String[] args) {
        long id = IdUtil.getSnowflake().nextId();
        System.out.println(String.valueOf(id).length());
    }

}

