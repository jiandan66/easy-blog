package com.blog.modules.entity.dto;

import lombok.Data;

import java.io.Serializable;


@Data
public class UserDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 用户id
     */
    private Long userId;

    /**
     * 昵称
     */
    private String nickname;

    /**
     * 密码
     */
    private String password;

    /**
     * 邮箱
     */
    private String email;

    /**
     * 头像
     */
    private String profilePhoto;

    /**
     * 用户状态
     */
    private String userStatus;

    /**
     * 删除标记
     */
    private String deleteFlag;


}
