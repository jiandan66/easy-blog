package com.blog.modules.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.blog.modules.entity.LinkExchangeEntity;
import com.blog.modules.entity.dto.LinkExchangeDTO;
import com.blog.modules.entity.query.LinkExchangeQuery;

/**
 * <p>
 * 博客友链表 服务类
 * </p>
 *
 * @author hwk
 * @since 2025-08-12
 */
public interface LinkExchangeService extends IService<LinkExchangeEntity> {

    /**
     * 添加友链
     *
     * @param linkExchangeDTO 友链dto
     * @return 是否成功
     */
    Boolean insertLinkExchange(LinkExchangeDTO linkExchangeDTO);

    /**
     * 修改友链
     *
     * @param linkExchangeDTO 友链dto
     * @return 是否成功
     */
    Boolean updateLinkExchange(LinkExchangeDTO linkExchangeDTO);

    /**
     * 启用或禁用友链
     *
     * @param linkId 友链id
     * @return 是否成功
     */
    Boolean enabledOrDisabledLinkExchange(String linkId);

    /**
     * 删除友链
     *
     * @param linkId 友链id
     * @return 是否成功
     */
    Boolean deleteLinkExchange(String linkId);

    /**
     * 分页查询友链
     *
     * @param linkExchangeQuery 友链查询参数
     * @return 友链分页数据
     */
    IPage<?> pageLinkExchange(LinkExchangeQuery linkExchangeQuery);

}
