package com.blog.utils;

/**
 * @Description: SystemConst
 * @Author: hwk
 * @Date: 2024-07-04 10:05
 * @Version: 1.0
 **/
public class SystemConst {
    public static String AUTHENTICATION_CACHE_NAME = "authenticationCacheCache";
    public static String AUTHORIZATION_CACHE_NAME = "authorizationCacheNameCache";

    public static final Integer SUPER_ADMIN = 0;
    public static final Integer USER = 1;


    /**
     * 菜单类型
     */
    public enum MenuType {
        /**
         * 目录
         */
        CATALOG(0),
        /**
         * 菜单
         */
        MENU(1),
        /**
         * 按钮
         */
        BUTTON(2);

        private int value;

        MenuType(int value) {
            this.value = value;
        }

        public int getValue() {
            return value;
        }
    }
}
