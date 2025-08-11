package com.blog.modules.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.blog.modules.entity.DictEntity;
import com.baomidou.mybatisplus.extension.service.IService;
import com.blog.modules.entity.dto.DictDTO;
import com.blog.modules.entity.query.DictQuery;

/**
 * <p>
 * 字典表 服务类
 * </p>
 *
 * @author hwk
 * @since 2025-08-06
 */
public interface DictService extends IService<DictEntity> {
    /**
     * 新增字典
     *
     * @param dictDTO
     */
    void saveDict(DictDTO dictDTO);

    /**
     * 修改字典
     *
     * @param dictDTO
     */
    void updateDict(DictDTO dictDTO);

    /**
     * 字典分页查询
     *
     * @param dictQuery
     * @return
     */
    IPage<?> pageDict(DictQuery dictQuery);

}
