package com.blog.modules.entity.vo;


import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;

/**
 * 文章VO
 *
 * @Author onion
 * @Date 2025/08/11 22:44
 **/
public class ArticleVO {

    @Schema(description = "文章id")
    private Long articleId;

    @Schema(description = "标题")
    private String title;

    @Schema(description = "内容")
    private String content;

    @Schema(description = "封面")
    private String frontCover;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

}
