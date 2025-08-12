package com.blog.controller;

import com.blog.modules.entity.dto.ArticleDTO;
import com.blog.modules.entity.query.ArticleQuery;
import com.blog.modules.service.ArticleService;
import com.blog.response.RestResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.web.bind.annotation.*;

/**
 * <p>
 * 博客文章表 前端控制器
 * </p>
 *
 * @author hwk
 * @since 2025-08-11
 */
@RestController
@RequestMapping("/modules/article")
@Slf4j
@RequiredArgsConstructor
public class ArticleController {

    private final ArticleService articleService;

    @PostMapping(value = "/insertArticle")
    @RequiresPermissions("article:insertArticle")
    @Operation(summary = "新增文章", description = "新增文章",
            parameters = {@Parameter(description = "文章数据", required = true, schema = @Schema(implementation = ArticleDTO.class))})
    public RestResponse<?> insertArticle(@Valid @RequestBody ArticleDTO articleDTO) {
        return RestResponse.success(articleService.insertArticle(articleDTO));
    }

    @PutMapping(value = "/updateArticle")
    @RequiresPermissions("article:updateArticle")
    @Operation(summary = "修改文章", description = "修改文章",
            parameters = {@Parameter(description = "文章数据", required = true, schema = @Schema(implementation = ArticleDTO.class))})
    public RestResponse<?> updateArticle(@Valid @RequestBody ArticleDTO articleDTO) {
        return RestResponse.success(articleService.updateArticle(articleDTO));
    }

    @DeleteMapping(value = "/deleteArticle")
    @RequiresPermissions("article:deleteArticle")
    @Operation(summary = "删除文章", description = "删除文章",
            parameters = {@Parameter(description = "文章id", required = true, schema = @Schema(implementation = String.class))})
    public RestResponse<?> deleteArticle(@Valid @RequestParam @NotBlank(message = "文章id不能为空") String articleId) {
        return RestResponse.success(articleService.deleteArticle(articleId));
    }

    @PostMapping(value = "/pageArticle")
    @RequiresPermissions("article:pageArticle")
    @Operation(summary = "分页查询文章数据", description = "分页查询文章数据",
            parameters = {@Parameter(description = "文章查询对象", required = true, schema = @Schema(implementation = ArticleQuery.class))})
    public RestResponse<?> pageArticle(@Valid @RequestBody ArticleQuery articleQuery) {
        return RestResponse.success(articleService.pageArticle(articleQuery));
    }

    @GetMapping(value = "/getArticleById")
    @RequiresPermissions("article:getArticleById")
    @Operation(summary = "文章详情", description = "文章详情",
            parameters = {@Parameter(description = "文章ID", required = true, schema = @Schema(implementation = String.class))})
    public RestResponse<?> getArticleById(@RequestParam @NotBlank(message = "文章id不能为空") String articleId) {
        return RestResponse.success(articleService.getArticleById(articleId));
    }

}
