package com.blog.modules.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.blog.modules.entity.UserEntity;
import com.blog.modules.entity.dto.UserDTO;
import com.blog.modules.entity.query.UserQuery;

/**
 * <p>
 * user;用户表 服务类
 * </p>
 *
 * @author hwk
 * @since 2025-08-06
 */
public interface UserService extends IService<UserEntity> {

    /**
     * 新增用户
     *
     * @param userDTO 用户dto
     * @return 是否成功
     */
    Boolean insertUser(UserDTO userDTO);

    /**
     * 修改用户信息
     *
     * @param userDTO 用户数据
     * @return 是否成功
     */
    Boolean updateUserByUserId(UserDTO userDTO);

    /**
     * 删除用户
     *
     * @param userId userId
     * @return 是否成功
     */
    Boolean deleteUserByUserId(String userId);

    /**
     * 启用或禁用用户
     *
     * @param userId userId
     * @return 是否成功
     */
    Boolean enabledOrDisabledUser(String userId);

    /**
     * 获取用户信息
     *
     * @param userId userId
     * @return 用户信息
     */
    UserDTO getUserByUserId(String userId);

    /**
     * 获取用户分页列表
     *
     * @param userQuery 用户查询对象
     * @return 分页列表
     */
    IPage<?> pageUser(UserQuery userQuery);

}
