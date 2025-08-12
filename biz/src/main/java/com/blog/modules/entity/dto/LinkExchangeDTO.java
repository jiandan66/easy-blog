package com.blog.modules.entity.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 博客友链DTO
 *
 * @Author onion
 * @Date 2025/08/12 14:11
 **/
@Data
public class LinkExchangeDTO {

    @Schema(description = "友链标题")
    private String linkTitle;

    @Schema(description = "链接地址")
    private String linkUrl;

    @Schema(description = "链接图标")
    private String linkIcon;

    @Schema(description = "链接状态（是否展示）")
    private String linkState;

}
