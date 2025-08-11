package com.blog.controller;

import com.blog.modules.entity.dto.TagDTO;
import com.blog.modules.entity.query.TagQuery;
import com.blog.modules.service.TagsService;
import com.blog.response.RestResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.web.bind.annotation.*;

/**
 * <p>
 * tags;标签表 前端控制器
 * </p>
 *
 * @author hwk
 * @since 2025-08-08
 */
@RestController
@RequestMapping("/modules/tags")
@Slf4j
@RequiredArgsConstructor
public class TagsController {


    private final TagsService tagsService;


    @PostMapping(value = "/insertTag")
    @RequiresPermissions("tags:insertTag")
    @Operation(summary = "新增标签", description = "新增标签",
            parameters = {@Parameter(description = "标签数据", required = true, schema = @Schema(implementation = TagDTO.class))})
    public RestResponse<?> sendInsertMsg(@Valid @RequestBody TagDTO tagDTO) {
        return RestResponse.success(tagsService.insertTag(tagDTO));
    }

    @PutMapping(value = "/updateTag")
    @RequiresPermissions("tags:updateTag")
    @Operation(summary = "修改标签", description = "修改标签",
            parameters = {@Parameter(description = "标签数据", required = true, schema = @Schema(implementation = TagDTO.class))})
    public RestResponse<?> updateTag(@Valid @RequestBody TagDTO tagDTO) {
        return RestResponse.success(tagsService.updateTag(tagDTO));
    }

    @DeleteMapping(value = "/deleteTag")
    @RequiresPermissions("tags:deleteTag")
    @Operation(summary = "删除标签", description = "删除标签",
            parameters = {@Parameter(description = "标签id", required = true, in = ParameterIn.QUERY, schema = @Schema(type = "String"))})
    public RestResponse<?> deleteUserByUserId(@Valid @RequestParam @NotBlank(message = "标签id不能为空") String tagId) {
        return RestResponse.success(tagsService.deleteTag(tagId));
    }

    @GetMapping(value = "/listTagByTagName")
    @RequiresPermissions("tags:listTagByTagName")
    @Operation(summary = "根据名称获取标签", description = "根据名称获取标签",
            parameters = {@Parameter(description = "标签名称", required = true, in = ParameterIn.QUERY, schema = @Schema(type = "String"))})
    public RestResponse<?> listTagByTagName(@Valid @RequestParam  String tagName) {
        return RestResponse.success(tagsService.listTagByTagName(tagName));
    }

    @PostMapping(value = "/pageTag")
    @RequiresPermissions("tags:pageTag")
    @Operation(summary = "分页查询标签列表", description = "分页查询标签列表",
            parameters = {@Parameter(description = "分页查询对象", required = true, schema = @Schema(implementation = TagQuery.class))})
    public RestResponse<?> pageTag(@Valid @RequestBody TagQuery tagQuery) {
        return RestResponse.success(tagsService.pageTag(tagQuery));
    }

}
