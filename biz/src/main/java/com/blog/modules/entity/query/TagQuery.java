package com.blog.modules.entity.query;

import com.blog.base.BaseQueryForm;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class TagQuery extends BaseQueryForm {

    @Schema(description = "标签名称")
    private String tagName;


}
