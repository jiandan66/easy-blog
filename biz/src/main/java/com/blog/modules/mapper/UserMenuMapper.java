package com.blog.modules.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.blog.modules.entity.UserMenuEntity;
import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 * 用户菜单关联表 Mapper 接口
 * </p>
 *
 * @author hwk
 * @since 2025-08-06
 */
@Mapper
public interface UserMenuMapper extends BaseMapper<UserMenuEntity> {

}
