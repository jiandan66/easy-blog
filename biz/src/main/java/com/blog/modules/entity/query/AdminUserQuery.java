package com.blog.modules.entity.query;

import com.blog.base.BaseQueryForm;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;

/**
 * @Description 后管用户查询类
 * @Author hwk
 * @Date 2026/6/23 12:59
 **/
@Data
@EqualsAndHashCode(callSuper = true)
public class AdminUserQuery extends BaseQueryForm {
    @Schema(description = "状态")
    private Integer status;

    @Schema(description = "用户名")
    private String userName;

    @Schema(description = "邮箱")
    private String email;
}
