package com.blog.modules.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.blog.enums.MenuTypeEnum;
import com.blog.modules.adminDTO.MenuDTO;
import com.blog.modules.entity.MenuEntity;
import com.blog.modules.entity.UserEntity;
import com.blog.modules.mapper.MenuMapper;
import com.blog.modules.service.MenuService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * <p>
 * 菜单管理 服务实现类
 * </p>
 *
 * @author hwk
 * @since 2025-08-06
 */
@Service
public class MenuServiceImpl extends ServiceImpl<MenuMapper, MenuEntity> implements MenuService {



    @Override
    public List<MenuEntity> getMenuList() {
        //获取所有菜单数据 并根据sort升序
        List<MenuEntity> list = this.lambdaQuery().orderByAsc(MenuEntity::getSort).list();
        //获取所有目录数据
        List<MenuEntity> catalogList = list.stream().filter(menu -> menu.getType() == MenuTypeEnum.CATALOG.getValue()).toList();
        //获取所有菜单数据
        List<MenuEntity> menuList = list.stream().filter(menu -> menu.getType() == MenuTypeEnum.MENU.getValue()).toList();
        //获取所有按钮数据
        List<MenuEntity> buttonList = list.stream().filter(menu -> menu.getType() == MenuTypeEnum.BUTTON.getValue()).toList();

        Map<Long, List<MenuEntity>> menuMap = menuList.stream()
                .collect(Collectors.groupingBy(MenuEntity::getParentId));

        Map<Long, List<MenuEntity>> buttonMap = buttonList.stream()
                .collect(Collectors.groupingBy(MenuEntity::getParentId));

        for (MenuEntity catalog : catalogList) {
            List<MenuEntity> childMenus = menuMap.getOrDefault(catalog.getId(), List.of());
            for (MenuEntity menu : childMenus) {
                List<MenuEntity> childButtons = buttonMap.getOrDefault(menu.getId(), List.of());
                menu.setList(childButtons);
            }
            catalog.setList(childMenus);
        }
        return catalogList;
    }

    @Override
    public void saveOrUpdateChildrenMenu(MenuDTO menuDTO) {
        MenuEntity menuEntity = BeanUtil.copyProperties(menuDTO, MenuEntity.class);
        this.saveOrUpdate(menuEntity);
    }
}
