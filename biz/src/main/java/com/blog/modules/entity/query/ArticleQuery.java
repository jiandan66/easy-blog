package com.blog.modules.entity.query;


import com.blog.base.BaseQueryForm;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;

/**
 * 文章查询类
 *
 * @Author onion
 * @Date 2025/08/11 22:44
 **/
@Data
@EqualsAndHashCode(callSuper = true)
public class ArticleQuery extends BaseQueryForm {

    @Schema(description = "状态")
    private Integer status;

    @Schema(description = "标签id")
    private List<String> tagId;

    @Schema(description = "标题")
    private String title;
}
