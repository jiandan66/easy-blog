package com.blog.modules.controller;

import com.blog.modules.entity.dto.TagDTO;
import com.blog.modules.service.TagsService;
import com.blog.response.RestResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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
    @Operation(summary = "新增标签", description = "新增标签",
            parameters = {@Parameter(description = "标签数据", required = true, schema = @Schema(implementation = TagDTO.class))})
    public RestResponse<?> sendInsertMsg(@Valid @RequestBody TagDTO tagDTO) {
        return RestResponse.success(tagsService.insertTag(tagDTO));
    }

}
