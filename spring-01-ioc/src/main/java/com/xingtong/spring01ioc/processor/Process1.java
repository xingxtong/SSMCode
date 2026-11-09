package com.xingtong.spring01ioc.processor;

import com.xingtong.spring01ioc.testclass.UUID;
import org.jspecify.annotations.Nullable;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.config.BeanPostProcessor;
import org.springframework.stereotype.Component;
import org.springframework.util.ReflectionUtils;

import java.lang.reflect.Field;

/**
 * BeanPostProcessor，它是一个拦截所有Bean的后置处理器
 */

@Component
public class Process1 implements BeanPostProcessor {
    @Override
    public @Nullable Object postProcessBeforeInitialization(Object bean, String beanName) throws BeansException {
        Field[] Fields = bean.getClass().getDeclaredFields();
        for (Field f : Fields) {
//            f.setAccessible(true);
            if (f.isAnnotationPresent(UUID.class)) {
                try {
                    ReflectionUtils.makeAccessible(f); // 使用Spring工具类
                    f.set(bean, java.util.UUID.randomUUID().toString());
                } catch (Exception e) {
                    // 注意这里捕获更通用的Exception
                    // 打印日志，但不要中断整个流程
                    System.err.println("注入UUID失败: " + f.getName() + " on " + beanName + ", 原因: " + e.getMessage());
                }
            }
        }
        return bean;
    }

    @Override
    public @Nullable Object postProcessAfterInitialization(Object bean, String beanName) throws BeansException {
        Field[] Fields = bean.getClass().getDeclaredFields();
        for (Field f : Fields) {
//            f.setAccessible(true);
            if (f.isAnnotationPresent(UUID.class)) {
                try {
                    ReflectionUtils.makeAccessible(f); // 使用Spring工具类
                    f.set(bean, java.util.UUID.randomUUID().toString());
                } catch (Exception e) {
                    // 注意这里捕获更通用的Exception
                    // 打印日志，但不要中断整个流程
                    System.err.println("注入UUID失败: " + f.getName() + " on " + beanName + ", 原因: " + e.getMessage());
                }
            }
        }
        return bean;
    }
}
