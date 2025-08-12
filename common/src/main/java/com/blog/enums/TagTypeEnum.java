package com.blog.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 标签枚举类型
 *
 * @Author onion
 * @Date 2025-8-12 12:56:53
 **/
@Getter
@AllArgsConstructor
public enum TagTypeEnum {
    /**
     * 文章标签
     */
    ARTICLE("0");

    private final String value;

}
