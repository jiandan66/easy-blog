package com.blog.modules.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.blog.modules.entity.UserEntity;
import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 * user;用户表 Mapper 接口
 * </p>
 *
 * @author hwk
 * @since 2025-08-06
 */
@Mapper
public interface UserMapper extends BaseMapper<UserEntity> {

}
