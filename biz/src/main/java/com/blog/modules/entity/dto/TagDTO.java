package com.blog.modules.entity.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TagDTO {

    @Schema(description = "标签id")
    private String tagId;

    @NotBlank(message = "标签名称不能为空！")
    private String tagName;

    @Schema(description = "标签类型")
    @NotBlank(message = "标签类型不能为空！")
    private String tagType;

}
