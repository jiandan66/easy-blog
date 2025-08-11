package com.blog.modules.entity.query;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

/**
 * 标签文章关联查询类
 *
 * @Author onion
 * @Date 2025/08/11 23:24
 **/
@Data
@Builder
public class TagsArticleQuery {

    @Schema(description = "文章id")
    private Long articleId;
}
