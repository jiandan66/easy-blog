package com.blog.modules.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.blog.modules.entity.MenuEntity;
import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 * 菜单管理 Mapper 接口
 * </p>
 *
 * @author hwk
 * @since 2025-08-06
 */
@Mapper
public interface MenuMapper extends BaseMapper<MenuEntity> {

}
