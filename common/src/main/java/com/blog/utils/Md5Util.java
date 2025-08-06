package com.blog.utils;

import org.apache.commons.codec.digest.DigestUtils;

/**
 * @Description: md5工具类
 * @Author: hwk
 */
public class Md5Util {
    private static final String MD5KEY = "nms!@#123";

    /**
     * md5加密方法
     *
     * @param text 明文
     * @return encodeStr 密文
     */

    public static String MD5encrypt(String text) {
        String encodeStr = DigestUtils.md5Hex(text + MD5KEY);
        return encodeStr;
    }

    /**
     * MD5校验方法
     *
     * @param text 明文
     * @param md5  密文
     * @return true/false
     */
    public static boolean verify(String text, String md5) {
        String md5Text = MD5encrypt(text);
        if (md5Text.equalsIgnoreCase(md5)) {
            return true;
        }
        return false;
    }

    public static void main(String[] args) {
        String pwd = "Nms@20220505";
        String s = MD5encrypt(pwd);
        System.out.println("s = " + s);
    }
}
