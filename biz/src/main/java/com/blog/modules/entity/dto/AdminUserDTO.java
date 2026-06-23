package com.blog.modules.entity.dto;

import lombok.Data;

/**
 * @Description 后管用户
 * @Author hwk
 * @Date 2026/6/23 13:25
 **/
@Data
public class AdminUserDTO {
    private String id;
    private String userName;
    private String password;
    private String email;
    private Integer userType;
    private Integer userStatus;
}
