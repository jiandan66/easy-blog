package com.blog.modules.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.blog.exception.ServiceException;
import com.blog.modules.entity.DictEntity;
import com.blog.modules.entity.dto.DictDTO;
import com.blog.modules.entity.query.DictQuery;
import com.blog.modules.entity.vo.DictVO;
import com.blog.modules.mapper.DictMapper;
import com.blog.modules.service.DictService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.blog.utils.PageResultsUtil;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 字典表 服务实现类
 * </p>
 *
 * @author hwk
 * @since 2025-08-06
 */
@Service
public class DictServiceImpl extends ServiceImpl<DictMapper, DictEntity> implements DictService {

    @Override
    public void saveDict(DictDTO dictDTO) {
        String name = dictDTO.getName();
        if (StrUtil.isEmpty(name)) {
            throw new ServiceException("字典名称不能为空");
        }
        if (this.count(new LambdaQueryWrapper<DictEntity>()
                .eq(DictEntity::getName, name)) > 0) {
            throw new ServiceException("字典名称已存在");
        }
        DictEntity dictEntity = BeanUtil.copyProperties(dictDTO, DictEntity.class);
        this.save(dictEntity);
    }

    @Override
    public void updateDict(DictDTO dictDTO) {
        String id = dictDTO.getId();
        if (StrUtil.isEmpty(id)) {
            throw new ServiceException("字典ID不能为空");
        }
        String name = dictDTO.getName();
        if (StrUtil.isEmpty(name)) {
            throw new ServiceException("字典名称不能为空");
        }
        DictEntity dictEntity = this.getById(id);
        if (dictEntity == null) {
            throw new ServiceException("字典不存在");
        }
        String entityName = dictEntity.getName();
        if (!entityName.equals(name)) {
            if (this.count(new LambdaQueryWrapper<DictEntity>()
                    .eq(DictEntity::getName, name)) > 0) {
                throw new ServiceException("字典名称已存在");
            }
        }
        BeanUtil.copyProperties(dictDTO, dictEntity);
        this.updateById(dictEntity);
    }

    @SuppressWarnings("unchecked")
    @Override
    public IPage<?> pageDict(DictQuery dictQuery) {
        return PageResultsUtil.conversionResults(this.page(dictQuery.getPage(), new LambdaQueryWrapper<DictEntity>()
                        .like(StrUtil.isNotBlank(dictQuery.getName()), DictEntity::getName, dictQuery.getName()))
                , DictVO.class);
    }
}
