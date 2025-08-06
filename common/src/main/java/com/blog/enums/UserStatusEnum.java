package com.blog.enums;

/**
 * 用户状态枚举
 *
 * @author huwenkang
 */

public enum UserStatusEnum {
    /**
     * 正常
     */
    ORDINARY("0"),
    /**
     * 禁用
     */
    DISABLED("1");

    private final String value;

    UserStatusEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}
