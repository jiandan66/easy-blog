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
     * 新增菜单
     * @param menuDTO
     */
    void saveOrUpdateMenu(MenuDTO menuDTO);

    /**
     * 删除指定菜单
     * @param id
     */
    void deleteMenu(Long id);
}
