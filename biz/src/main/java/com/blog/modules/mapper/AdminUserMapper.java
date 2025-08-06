package com.blog.modules.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.blog.modules.entity.AdminUserEntity;
import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 * 后管账户 Mapper 接口
 * </p>
 *
 * @author hwk
 * @since 2025-08-06
 */
@Mapper
public interface AdminUserMapper extends BaseMapper<AdminUserEntity> {

}
