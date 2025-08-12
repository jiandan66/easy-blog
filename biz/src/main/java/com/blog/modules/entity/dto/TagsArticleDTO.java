package com.blog.modules.entity.dto;


import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Set;

/**
 * 标签文章关联对象
 *
 * @Author onion
 * @Date 2025/08/11 23:04
 **/
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TagsArticleDTO {

    @NotEmpty(message = "关联标签不能为空！")
    @Schema(description = "标签id列表")
    private Set<String> tagId;

    @NotNull(message = "文章id不能为空")
    @Schema(description = "文章id")
    private Long articleId;

}
