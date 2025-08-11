package com.blog.modules.entity.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @Description:
 * @Author: hwk
 * @Date: 2025-08-11 16:12
 * @Version: 1.0
 **/
@Data
@AllArgsConstructor
@NoArgsConstructor
public class DictVO {
    @Schema(description = "字典id")
    private String id;

    @Schema(description = "字典名称")
    private String name;

    @Schema(description = "字典值")
    private String value;
}
