package com.blog.modules.entity.dto;

import lombok.Data;

import java.util.List;

/**
 * @Description: 新增用户以及菜单权限入参
 * @Author: hwk
 * @Date: 2024-07-04 14:44
 * @Version: 1.0
 **/
@Data
public class UserMenuDTO {
    /**
     * 用户id
     */
    private String userId;
    /**
     * 用户名
     */
    private String userName;
    /**
     * 手机号
     */
    private String userPhone;
    /**
     * 状态 0正常 1冻结
     */
    private Integer userStatus;
    /**
     * 用户类型 0超级管理员 1普通用户
     */
    private Integer userType;

    private String remark;
    /**
     * 微信id
     */
    private String wxUserId;

    /**
     * 创建人id
     */
    private Integer createUserId;
    /**
     * 0手机号 1账号密码
     */
    private Integer type;
    /**
     * 菜单ID集合
     */
    private List<Long> menuIdList;
}
