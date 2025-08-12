package com.blog.modules.entity.dto;


import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Set;

/**
 * 博客文章DTO
 *
 * @Author onion
 * @Date 2025/08/11 19:43
 **/
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ArticleDTO {

    @Schema(description = "文章id")
    private Long articleId;

    @NotBlank(message = "标题不能为空！")
    @Schema(description = "标题")
    private String title;

    @NotNull(message = "状态不能为空！")
    @Schema(description = "状态")
    private Integer status;

    @NotBlank(message = "内容不能为空！")
    @Schema(description = "内容")
    private String content;

    @Schema(description = "封面")
    private String frontCover;

    @NotEmpty(message = "关联标签不能为空！")
    @Schema(description = "标签id列表")
    private Set<String> tagId;

}
