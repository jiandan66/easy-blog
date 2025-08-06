package com.blog.enums;

/**
 * @author huwenkang
 */

public enum AdminUserEnum {
    /**
     * 管理员
     */
    ADMIN(0),
    /**
     * 普通用户
     */
    USER(1);

    private final int value;

    AdminUserEnum(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }
}
