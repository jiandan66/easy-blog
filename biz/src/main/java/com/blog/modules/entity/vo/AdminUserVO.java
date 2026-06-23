package com.blog.modules.entity.vo;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * @Description
 * @Author huqing
 * @Date 2026/6/23 12:57
 **/
@Data
public class AdminUserVO {
    /**
     * 用户id
     */
    @Schema(description = "用户id")
    private String id;

    /**
     * 用户名
     */
    @Schema(description = "用户名")
    private String userName;

    /**
     * 邮箱
     */
    @Schema(description = "邮箱")
    private String email;

    /**
     * 用户类型 0超级管理员 1普通用户
     */
    @Schema(description = "用户类型")
    private Integer userType;

    /**
     * 用户状态 0正常 1冻结
     */
    @Schema(description = "用户状态")
    private Integer userStatus;

    /**
     * 创建时间
     */
    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    /**
     * 最后登录时间
     */
    @Schema(description = "最后登录时间")
    private LocalDateTime lastLoginTime;
}
