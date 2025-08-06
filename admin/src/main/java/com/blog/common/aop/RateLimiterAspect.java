package com.blog.common.aop;

import com.blog.exception.ServiceException;
import com.blog.utils.Limit;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;

import java.lang.reflect.Method;
import java.util.concurrent.TimeUnit;

/**
 * @Description:
 * @Author: hwk
 * @Date: 2024-12-17 17:28
 * @Version: 1.0
 **/
@Slf4j
@Aspect
@Component
public class RateLimiterAspect {

    @Resource
    private StringRedisTemplate stringRedisTemplate;

    @Around("@annotation(com.blog.utils.Limit)")
    public Object around(ProceedingJoinPoint joinPoint) throws Throwable {
        MethodSignature signature = (MethodSignature) joinPoint.getSignature();
        Method method = signature.getMethod();
        Limit limit = method.getAnnotation(Limit.class);
        if (limit != null) {
            String key = "rate_limit:" + limit.key();
            // 获取当前计数
            String countStr = stringRedisTemplate.opsForValue().get(key);
            long count = countStr == null ? 0 : Long.parseLong(countStr);
            if (count >= limit.permitsPerSecond()) {
                log.info("限流生效 - 方法: {}, key: {}", method.getName(), key);
                throw new ServiceException(limit.msg());
            }
            // 计数器加1，并设置1秒过期
            stringRedisTemplate.opsForValue().increment(key);
            stringRedisTemplate.expire(key, 1, TimeUnit.SECONDS);
        }
        return joinPoint.proceed();
    }
}
