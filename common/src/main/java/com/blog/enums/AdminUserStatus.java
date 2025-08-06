package com.blog.enums;

/**
 * 用户状态枚举
 * @author huwenkang
 */

public enum AdminUserStatus {
    /**
     * 正常
     */
    SUCCESS(0),
    /**
     * 冻结
     */
    ERR(1);

    private final int value;

    AdminUserStatus(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }
}
