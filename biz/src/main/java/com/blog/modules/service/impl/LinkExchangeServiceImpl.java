package com.blog.modules.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.IdUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.blog.constant.GlobalConstant;
import com.blog.modules.entity.LinkExchangeEntity;
import com.blog.modules.entity.dto.LinkExchangeDTO;
import com.blog.modules.entity.query.LinkExchangeQuery;
import com.blog.modules.mapper.LinkExchangeMapper;
import com.blog.modules.service.LinkExchangeService;
import com.blog.utils.PageResultsUtil;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 博客友链表 服务实现类
 * </p>
 *
 * @author hwk
 * @since 2025-08-12
 */
@Service
public class LinkExchangeServiceImpl extends ServiceImpl<LinkExchangeMapper, LinkExchangeEntity> implements LinkExchangeService {

    /**
     * 添加友链
     *
     * @param linkExchangeDTO 友链dto
     * @return 是否成功
     */
    @Override
    public Boolean insertLinkExchange(LinkExchangeDTO linkExchangeDTO) {
        LinkExchangeEntity linkExchangeEntity = BeanUtil.copyProperties(linkExchangeDTO, LinkExchangeEntity.class);
        linkExchangeEntity.setLinkId(IdUtil.getSnowflakeNextId());
        return linkExchangeEntity.insert();
    }

    /**
     * 修改友链
     *
     * @param linkExchangeDTO 友链dto
     * @return 是否成功
     */
    @Override
    public Boolean updateLinkExchange(LinkExchangeDTO linkExchangeDTO) {
        LinkExchangeEntity linkExchangeEntity = BeanUtil.copyProperties(linkExchangeDTO, LinkExchangeEntity.class);
        return linkExchangeEntity.updateById();
    }

    /**
     * 启用或禁用友链
     *
     * @param linkId 友链id
     * @return 是否成功
     */
    @Override
    public Boolean enabledOrDisabledLinkExchange(String linkId) {
        LinkExchangeEntity linkExchangeEntity = this.getById(linkId);
        if (linkExchangeEntity != null) {
            linkExchangeEntity.setLinkState(GlobalConstant.YES_NO_NO.equals(linkExchangeEntity.getLinkState()) ? GlobalConstant.YES_NO_YES : GlobalConstant.YES_NO_NO);
            return linkExchangeEntity.updateById();
        }
        return false;
    }

    /**
     * 删除友链
     *
     * @param linkId 友链id
     * @return 是否成功
     */
    @Override
    public Boolean deleteLinkExchange(String linkId) {
        return this.removeById(linkId);
    }

    /**
     * 分页查询友链
     *
     * @param linkExchangeQuery 友链查询参数
     * @return 友链分页数据
     */
    @Override
    public IPage<?> pageLinkExchange(LinkExchangeQuery linkExchangeQuery) {
        return PageResultsUtil.conversionResults(page(linkExchangeQuery.getPage(), new QueryWrapper<LinkExchangeEntity>()
                .lambda()
                .orderByDesc(LinkExchangeEntity::getCreateTime)), LinkExchangeEntity.class);
    }
}
