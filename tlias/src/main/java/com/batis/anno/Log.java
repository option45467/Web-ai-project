package com.batis.anno;

import java.lang.annotation.*;

/**
 * 操作日志注解
 * 标记在需要记录操作日志的方法上
 */
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface Log {

    /**
     * 操作描述（可选，用于更详细的日志说明）
     */
    String value() default "";
}
