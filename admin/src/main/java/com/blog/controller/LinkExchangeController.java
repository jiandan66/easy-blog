package com.blog.controller;

import com.blog.modules.entity.dto.LinkExchangeDTO;
import com.blog.modules.entity.query.LinkExchangeQuery;
import com.blog.modules.service.LinkExchangeService;
import com.blog.response.RestResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.web.bind.annotation.*;

/**
 * <p>
 * 博客友链表 前端控制器
 * </p>
 *
 * @author hwk
 * @since 2025-08-12
 */
@Slf4j
@RestController
@RequestMapping("/modules/linkExchange")
@RequiredArgsConstructor
public class LinkExchangeController {

    private final LinkExchangeService linkExchangeService;

    @PostMapping(value = "/insertLinkExchange")
    @RequiresPermissions("linkExchange:insertLinkExchange")
    @Operation(summary = "新增友链", description = "新增友链",
            parameters = {@Parameter(description = "友链数据", required = true, schema = @Schema(implementation = LinkExchangeDTO.class))})
    public RestResponse<?> insertLinkExchange(@Valid @RequestBody LinkExchangeDTO linkExchangeDTO) {
        return RestResponse.success(linkExchangeService.insertLinkExchange(linkExchangeDTO));
    }

    @PutMapping(value = "/updateLinkExchange")
    @RequiresPermissions("linkExchange:updateLinkExchange")
    @Operation(summary = "修改友链", description = "修改友链",
            parameters = {@Parameter(description = "友链数据", required = true, schema = @Schema(implementation = LinkExchangeDTO.class))})
    public RestResponse<?> updateLinkExchange(@Valid @RequestBody LinkExchangeDTO linkExchangeDTO) {
        return RestResponse.success(linkExchangeService.updateLinkExchange(linkExchangeDTO));
    }

    @PutMapping(value = "/enabledOrDisabledLinkExchange")
    @RequiresPermissions("linkExchange:enabledOrDisabledLinkExchange")
    @Operation(summary = "启用或禁用友链", description = "启用或禁用友链",
            parameters = {@Parameter(description = "友链id", required = true, in = ParameterIn.QUERY, schema = @Schema(type = "String"))})
    public RestResponse<?> enabledOrDisabledUser(@Valid @RequestParam String linkId) {
        return RestResponse.success(linkExchangeService.enabledOrDisabledLinkExchange(linkId));
    }

    @DeleteMapping(value = "/deleteLinkExchange")
    @RequiresPermissions("linkExchange:deleteLinkExchange")
    @Operation(summary = "删除友链", description = "删除友链",
            parameters = {@Parameter(description = "友链id", required = true, in = ParameterIn.QUERY, schema = @Schema(type = "String"))})
    public RestResponse<?> deleteLinkExchange(@Valid @RequestParam String linkId) {
        return RestResponse.success(linkExchangeService.deleteLinkExchange(linkId));
    }

    @PostMapping(value = "/pageLinkExchange")
    @RequiresPermissions("linkExchange:pageLinkExchange")
    @Operation(summary = "分页查询友链", description = "分页查询友链",
            parameters = {@Parameter(description = "友链查询对象", required = true, schema = @Schema(implementation = LinkExchangeQuery.class))})
    public RestResponse<?> pageLinkExchange(@Valid @RequestBody LinkExchangeQuery linkExchangeQuery) {
        return RestResponse.success(linkExchangeService.pageLinkExchange(linkExchangeQuery));
    }


}
