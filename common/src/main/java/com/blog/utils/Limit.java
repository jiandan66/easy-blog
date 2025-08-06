package com.blog.utils;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * @Description:
 * @Author: hwk
 * @Date: 2024-12-17 17:19
 * @Version: 1.0
 **/
@Target(value = ElementType.METHOD)
@Retention(value = RetentionPolicy.RUNTIME)
public @interface Limit {
    /**
     * 资源的key,唯一
     * 作用：不同的接口，不同的流量控制
     */
    String key() default "";

    /**
     * 最大访问限制次数
     */
    double permitsPerSecond();

    /**
     * 得不到令牌的提示语
     */
    String msg() default "访问过多,请稍后再试.";
}
