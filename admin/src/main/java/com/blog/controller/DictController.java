package com.blog.controller;

import com.blog.modules.entity.dto.DictDTO;
import com.blog.modules.entity.query.DictQuery;
import com.blog.modules.service.DictService;
import com.blog.response.RestResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

/**
 * @Description: 字典管理
 * @Author: hwk
 * @Date: 2025-08-11 16:00
 * @Version: 1.0
 **/
@Slf4j
@RestController
@RequestMapping("/dict/")
@RequiredArgsConstructor
@Tag(name = "字典管理", description = "字典相关操作API")
public class DictController {

    @Resource
    private DictService dictService;

    /**
     * 新增字典
     * @param dictDTO
     * @return
     */
    @PostMapping("saveDict")
    @RequiresPermissions("dict:saveDict")
    public RestResponse<?> saveDict(@Validated @RequestBody DictDTO dictDTO) {
        dictService.saveDict(dictDTO);
        return RestResponse.success();
    }

    /**
     * 修改字典
     * @param dictDTO
     * @return
     */
    @PostMapping("updateDict")
    @RequiresPermissions("dict:updateDict")
    public RestResponse<?> updateDict(@Validated @RequestBody DictDTO dictDTO) {
        dictService.updateDict(dictDTO);
        return RestResponse.success();
    }

    @DeleteMapping("deleteDict")
    @RequiresPermissions("dict:deleteDict")
    public RestResponse<?> deleteDict(@RequestParam String dictId) {
        dictService.removeById(dictId);
        return RestResponse.success();
    }

    /**
     * 字典列表
     * @param dictQuery
     * @return
     */
    @PostMapping("pageDict")
    @RequiresPermissions("dict:pageDict")
    public RestResponse<?> pageDict(@Validated @RequestBody DictQuery dictQuery) {
        return RestResponse.success(dictService.pageDict(dictQuery));
    }
}
