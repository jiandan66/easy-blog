package com.blog.modules.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.blog.enums.MenuTypeEnum;
import com.blog.exception.ServiceException;
import com.blog.modules.entity.MenuEntity;
import com.blog.modules.entity.dto.MenuDTO;
import com.blog.modules.entity.vo.MenuVO;
import com.blog.modules.mapper.MenuMapper;
import com.blog.modules.service.MenuService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.blog.utils.Const;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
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
    public List<MenuVO> getMenuList() {
        // 获取所有菜单数据并根据 sort 升序
        List<MenuEntity> list = this.lambdaQuery().orderByAsc(MenuEntity::getSort).list();

        // 获取所有目录数据
        List<MenuEntity> catalogList = list.stream()
                .filter(menu -> menu.getType() == MenuTypeEnum.CATALOG.getValue())
                .toList();

        // 获取所有菜单数据
        List<MenuEntity> menuList = list.stream()
                .filter(menu -> menu.getType() == MenuTypeEnum.MENU.getValue())
                .toList();

        // 获取所有按钮数据
        List<MenuEntity> buttonList = list.stream()
                .filter(menu -> menu.getType() == MenuTypeEnum.BUTTON.getValue())
                .toList();

        Map<Long, List<MenuEntity>> menuMap = menuList.stream()
                .collect(Collectors.groupingBy(MenuEntity::getParentId));

        Map<Long, List<MenuEntity>> buttonMap = buttonList.stream()
                .collect(Collectors.groupingBy(MenuEntity::getParentId));

        ArrayList<MenuVO> arrayList = new ArrayList<>();
        for (MenuEntity catalog : catalogList) {
            MenuVO menuVO = new MenuVO();
            // 获取当前目录的子菜单
            List<MenuEntity> childMenus = menuMap.getOrDefault(catalog.getId(), List.of());
            ArrayList<MenuVO> objectArrayList = new ArrayList<>();
            for (MenuEntity menu : childMenus) {
                List<MenuEntity> childButtons = buttonMap.getOrDefault(menu.getId(), List.of());
                MenuVO childMenuVO = new MenuVO();
                BeanUtils.copyProperties(menu, childMenuVO);
                childMenuVO.setId(menu.getId().toString());
                childMenuVO.setParentId(menu.getParentId().toString());
                ArrayList<MenuVO> buttonVOList = new ArrayList<>();
                for (MenuEntity childButton : childButtons) {
                    MenuVO childButtonVO = new MenuVO();
                    BeanUtils.copyProperties(childButton, childButtonVO);
                    childButtonVO.setId(childButton.getId().toString());
                    childButtonVO.setParentId(childButton.getParentId().toString());
                    buttonVOList.add(childButtonVO);
                }
                childMenuVO.setList(buttonVOList);
                objectArrayList.add(childMenuVO);
            }

            // 复制目录属性
            BeanUtils.copyProperties(catalog, menuVO);
            menuVO.setId(catalog.getId().toString());
            menuVO.setParentId(catalog.getParentId().toString());
            menuVO.setList(objectArrayList);
            arrayList.add(menuVO);
        }

        return arrayList;

    }

    @Override
    public void saveOrUpdateMenu(MenuDTO menuDTO) {
        validateMenu(menuDTO);
    }

    @Transactional
    @Override
    public void deleteMenu(Long id) {
        MenuEntity menuEntity = this.getById(id);
        if (menuEntity == null) {
            throw new ServiceException("菜单不存在");
        }
        List<MenuEntity> list = this.lambdaQuery().eq(MenuEntity::getParentId, menuEntity.getId()).list();
        if (!list.isEmpty()) {
            List<Long> deleteIdList = list.stream().map(MenuEntity::getId).collect(Collectors.toList());
            deleteIdList.add(id);
            this.removeBatchByIds(deleteIdList);
        } else {
            this.removeById(id);
        }
    }


    public void validateMenu(MenuDTO menuDTO) {
        Long parentId = menuDTO.getParentId();
        if (parentId == null) {
            throw new ServiceException("请选择上级菜单");
        }

        Integer type = menuDTO.getType();
        if (type == null) {
            throw new ServiceException("请选择菜单类型");
        }

        if (!isValidMenuType(type)) {
            throw new ServiceException("菜单类型错误");
        }

        String parentName = validateParentId(parentId, type);
        validateMenuName(menuDTO, type);

        MenuEntity menuEntity = BeanUtil.copyProperties(menuDTO, MenuEntity.class);
        if (menuEntity.getId().equals(0L)) {
            menuEntity.setId(null);
        }
        menuEntity.setParentName(parentName);
        this.saveOrUpdate(menuEntity);
    }

    private boolean isValidMenuType(Integer type) {
        return type == MenuTypeEnum.MENU.getValue() ||
                type == MenuTypeEnum.BUTTON.getValue() ||
                type == MenuTypeEnum.CATALOG.getValue();
    }

    private String validateParentId(Long parentId, Integer type) {
        if (parentId.equals(Const.PARENT_ID)) {
            if (type != MenuTypeEnum.CATALOG.getValue()) {
                throw new ServiceException("主目录类型错误");
            }
            return null;
        }

        MenuEntity menuEntity = this.getById(parentId);
        if (menuEntity == null) {
            throw new ServiceException("上级菜单不存在");
        }
        if (menuEntity.getType() != MenuTypeEnum.MENU.getValue() && menuEntity.getType() != MenuTypeEnum.CATALOG.getValue()) {
            throw new ServiceException("上级菜单类型错误");
        }
        return menuEntity.getParentName();
    }

    private void validateMenuName(MenuDTO menuDTO, Integer type) {
        MenuEntity existingMenu = this.getOne(new LambdaQueryWrapper<MenuEntity>().eq(MenuEntity::getName, menuDTO.getName()));
        if (existingMenu != null) {
            String name = existingMenu.getName();
            if (!name.equals(menuDTO.getName())) {
                String errorMessage = (type == MenuTypeEnum.MENU.getValue()) ? "菜单名称已存在" : "目录名称已存在";
                throw new ServiceException(errorMessage);
            }
        }
    }

}
