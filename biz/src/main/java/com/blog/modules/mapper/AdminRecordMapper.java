package com.blog.modules.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.blog.modules.entity.AdminRecordEntity;
import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 * admin登录记录 Mapper 接口
 * </p>
 *
 * @author hwk
 * @since 2025-08-06
 */
@Mapper
public interface AdminRecordMapper extends BaseMapper<AdminRecordEntity> {

}
