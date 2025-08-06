package com.blog.modules.service;

import com.blog.modules.entity.MenuEntity;
import com.blog.modules.entity.UserMenuEntity;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;
import java.util.Set;

/**
 * <p>
 * 用户菜单关联表 服务类
 * </p>
 *
 * @author hwk
 * @since 2025-08-06
 */
public interface UserMenuService extends IService<UserMenuEntity> {
    /**
     * 获取用户权限列表
     *
     * @param userId 用户ID
     * @return Set
     */
    Set<String> getUserPermissions(Integer userId);

    /**
     * 根据父菜单，查询子菜单
     *
     * @param parentId   父级菜单ID
     * @param menuIdList menuIdList
     * @return List
     */
    List<MenuEntity> queryListParentId(Integer parentId, List<Integer> menuIdList);

    /**
     * 根据父菜单，查询子菜单
     *
     * @param parentId 父级菜单ID
     * @return List
     */
    List<MenuEntity> queryListParentId(Integer parentId);

    /**
     * 查询按钮list
     *
     * @param menuIdList
     * @return
     */
    List<MenuEntity> queryButtonList(List<Integer> menuIdList);

    /**
     * 获取用户菜单列表
     *
     * @param userId 用户Id
     * @return List
     */
    List<MenuEntity> getUserMenuList(Integer userId);
}
