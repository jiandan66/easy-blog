package com.blog.modules.service;

import com.blog.modules.entity.MenuEntity;
import com.baomidou.mybatisplus.extension.service.IService;
import com.blog.modules.entity.dto.MenuDTO;
import com.blog.modules.entity.vo.MenuVO;

import java.util.List;

/**
 * <p>
 * 菜单管理 服务类
 * </p>
 *
 * @author hwk
 * @since 2025-08-06
 */
public interface MenuService extends IService<MenuEntity> {
    /**
     * 获取所有菜单列表
     *
     * @return List
     */
    List<MenuVO> getMenuList();

    /**
     * 获取用户菜单列表
     *
     * @param userId 用户Id
     * @return List
     */
    List<MenuEntity> getUserMenuList(Long userId);

    /**
     * 新增菜单
     * @param menuDTO
     */
    void saveOrUpdateMenu(MenuDTO menuDTO);

    /**
     * 删除指定菜单
     * @param id
     */
    void deleteMenu(Long id);
    /**
     * 根据父菜单，查询子菜单
     *
     * @param parentId   父级菜单ID
     * @param menuIdList menuIdList
     * @return List
     */
    List<MenuEntity> queryListParentId(Long parentId, List<Long> menuIdList);

    /**
     * 根据父菜单，查询子菜单
     *
     * @param parentId 父级菜单ID
     * @return List
     */
    List<MenuEntity> queryListParentId(Long parentId);

    /**
     * 查询按钮list
     *
     * @param menuIdList
     * @return
     */
    List<MenuEntity> queryButtonList(List<Long> menuIdList);
}
