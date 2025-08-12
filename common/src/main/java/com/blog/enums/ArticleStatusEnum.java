package com.blog.enums;

/**
 * 文章状态枚举
 * @author huwenkang
 */
public enum ArticleStatusEnum {
    /**
     * 草稿
     */
    DRAFT("0"),
    /**
     * 发布
     */
    RELEASE("1"),
    /**
     * 下架
     */
    REMOVE("2");

    private final String value;

    ArticleStatusEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}
