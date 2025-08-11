package com.blog.modules.entity.query;

import com.blog.base.BaseQueryForm;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @Description:
 * @Author: hwk
 * @Date: 2025-08-11 16:04
 * @Version: 1.0
 **/
@Data
@EqualsAndHashCode(callSuper = true)
public class DictQuery extends BaseQueryForm {

    @Schema(description = "字典名称")
    private String name;
}
