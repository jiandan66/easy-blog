package com.blog.modules.entity.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TagVO {

    /**
     * 标签id
     */
    @Schema(description = "标签id")
    private String tagId;

    /**
     * 标签名称
     */
    @Schema(description = "标签名称")
    private String tagName;

}
