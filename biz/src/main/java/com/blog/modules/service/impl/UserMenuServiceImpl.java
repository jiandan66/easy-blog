package com.blog.modules.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.blog.modules.entity.AdminUserEntity;
import com.blog.modules.entity.MenuEntity;
import com.blog.modules.entity.UserMenuEntity;
import com.blog.modules.mapper.UserMenuMapper;
import com.blog.modules.service.AdminUserService;
import com.blog.modules.service.MenuService;
import com.blog.modules.service.UserMenuService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.blog.enums.AdminUserEnum;
import com.blog.enums.MenuTypeEnum;
import jakarta.annotation.Resource;
import org.apache.commons.lang.StringUtils;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

/**
 * <p>
 * 用户菜单关联表 服务实现类
 * </p>
 *
 * @author hwk
 * @since 2025-08-06
 */
@Service
public class UserMenuServiceImpl extends ServiceImpl<UserMenuMapper, UserMenuEntity> implements UserMenuService {

    @Resource
    private AdminUserService adminUserService;

    @Resource
    private MenuService menuService;


    @Override
    public Set<String> getUserPermissions(Long userId) {
        List<String> permsList;
        AdminUserEntity userEntity = adminUserService.getById(userId);
        //系统管理员，拥有最高权限
        if (userEntity != null && userEntity.getUserType() != null && userEntity.getUserType().equals(AdminUserEnum.ADMIN.getValue())) {
            List<MenuEntity> menuList = menuService.list(new LambdaQueryWrapper<MenuEntity>().select(MenuEntity::getPerms));
            permsList = new ArrayList<>(menuList.size());
            for (MenuEntity menu : menuList) {
                if (null != menu && StringUtils.isNotEmpty(menu.getPerms())) {
                    permsList.add(menu.getPerms());
                }
            }
        } else {
            //查询出用户和菜单的关联信息
            List<UserMenuEntity> userMenuEntityList = baseMapper.selectList(new LambdaQueryWrapper<UserMenuEntity>()
                    .eq(UserMenuEntity::getUserId, userId));
            if (userMenuEntityList.isEmpty()) {
                return new HashSet<>();
            }
            //取出所有查询到的菜单id
            List<Long> menuIdList = userMenuEntityList.stream().map(UserMenuEntity::getMenuId).collect(Collectors.toList());
            //根据菜单ID进行查询 查出所有权限信息
            List<MenuEntity> menuEntityList = menuService.list(new LambdaQueryWrapper<MenuEntity>().in(MenuEntity::getId, menuIdList));
            permsList = menuEntityList.stream().map(MenuEntity::getPerms).collect(Collectors.toList());
        }
        //用户权限列表
        Set<String> permsSet = new HashSet<>();
        for (String perms : permsList) {
            if (StringUtils.isEmpty(perms)) {
                continue;
            }
            permsSet.addAll(Arrays.asList(perms.trim().split(",")));
        }
        return permsSet;
    }


    @Override
    public List<MenuEntity> queryListParentId(Long parentId, List<Long> menuIdList) {
        List<MenuEntity> menuList = queryListParentId(parentId);
        if (menuIdList == null) {
            return menuList;
        }
        List<MenuEntity> userMenuList = new ArrayList<>();
        for (MenuEntity menu : menuList) {
            if (menuIdList.contains(menu.getId())) {
                userMenuList.add(menu);
            }
        }
        return userMenuList;
    }

    @SuppressWarnings("unchecked")
    @Override
    public List<MenuEntity> queryListParentId(Long parentId) {
        return menuService.list(new LambdaQueryWrapper<MenuEntity>()
                .eq(MenuEntity::getParentId, parentId)
                .orderByAsc(MenuEntity::getSort));
    }

    @Override
    public List<MenuEntity> queryButtonList(List<Long> menuIdList) {
        if (menuIdList == null) {
            return null;
        }
        return menuService.list(new LambdaQueryWrapper<MenuEntity>()
                .in(MenuEntity::getParentId, menuIdList)
                .eq(MenuEntity::getType, MenuTypeEnum.BUTTON.getValue()));
    }



    @Override
    public List<MenuEntity> getUserMenuList(Long userId) {
        AdminUserEntity userEntity = adminUserService.getById(userId);
        if (userEntity != null) {
            //系统管理员，拥有最高权限
            if (userEntity.getUserType() != null && userEntity.getUserType().equals(AdminUserEnum.ADMIN.getValue())) {
                return getAllMenuList(null);
            }
        }
        List<UserMenuEntity> menuEntityList = this.lambdaQuery().eq(UserMenuEntity::getUserId, userId).list();
        List<Long> menuIdList = menuEntityList.stream().map(UserMenuEntity::getMenuId).collect(Collectors.toList());
        return getAllMenuList(menuIdList);
    }

    /**
     * 获取所有菜单列表
     */
    private List<MenuEntity> getAllMenuList(List<Long> menuIdList) {
        //查询根菜单列表
        List<MenuEntity> menuList = queryListParentId(0L, menuIdList);
        //递归获取子菜单
        getMenuTreeList(menuList, menuIdList);

        return menuList;
    }

    /**
     * 递归
     */
    private List<MenuEntity> getMenuTreeList(List<MenuEntity> menuList, List<Long> menuIdList) {
        List<MenuEntity> subMenuList = new ArrayList<>();
        List<Long> integerList = menuList.stream().map(MenuEntity::getId).collect(Collectors.toList());
        for (MenuEntity entity : menuList) {
            //目录
            if (entity.getType() == MenuTypeEnum.CATALOG.getValue()) {
                entity.setList(getMenuTreeList(queryListParentId(entity.getId(), menuIdList), menuIdList));
            }
            if (entity.getType() == MenuTypeEnum.MENU.getValue()) {
                List<MenuEntity> menuEntities = queryButtonList(integerList);
                List<Object> list = new ArrayList<>();
                for (MenuEntity menuEntity : menuEntities) {
                    Integer parentId = menuEntity.getParentId();
                    if (Objects.equals(parentId, entity.getId())) {
                        list.add(menuEntities);
                    }
                }
                entity.setButtonList(list);
            }
            subMenuList.add(entity);
        }

        return subMenuList;
    }
}
