package com.batis.aop;

import com.alibaba.fastjson.JSON;
import com.batis.anno.Log;
import com.batis.mapper.OperateLogMapper;
import com.batis.pojo.OperateLog;
import com.batis.utils.CurrentHolder;
import com.batis.utils.JwtUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import java.time.LocalDateTime;
import java.util.Arrays;

/**
 * 操作日志切面类
 * 记录增、删、改方法的操作日志
 */
@Aspect
@Component
@RequiredArgsConstructor
@Slf4j
public class LogAspect {
    @Autowired
    private  OperateLogMapper operateLogMapper;
    
    /**
     * 切入点：com.batis 包及其子包下的所有增、删、改方法
     * 方法名包含 add、insert、save、update、edit、delete、remove 的方法
     */
    @Pointcut("execution(* com.batis..*.*(..)) && " +
              "(execution(* *..add*(..)) || " +
              " execution(* *..insert*(..)) || " +
              " execution(* *..save*(..)) || " +
              " execution(* *..update*(..)) || " +
              " execution(* *..edit*(..)) || " +
              " execution(* *..delete*(..)) || " +
              " execution(* *..remove*(..)))")
    public void logPointcut() {
    }
    
    /**
     * 环绕通知：记录操作日志
     */
    @Around("logPointcut() || @annotation(log)")
    public Object around(ProceedingJoinPoint joinPoint, Log log) throws Throwable {
        // 1. 记录开始时间
        long startTime = System.currentTimeMillis();
        
        // 2. 执行目标方法
        Object result = null;
        try {
            result = joinPoint.proceed();
            return result;
        } finally {
            // 3. 计算耗时
            long costTime = System.currentTimeMillis() - startTime;
            
            // 4. 异步保存日志（不阻塞主业务）
            saveLog(joinPoint, log, result, costTime);
        }
    }
    
    /**
     * 保存操作日志
     */
    private void saveLog(ProceedingJoinPoint joinPoint, Log olog, Object result, long costTime) {
        try {
            // 获取方法签名
            MethodSignature signature = (MethodSignature) joinPoint.getSignature();
            
            // 获取当前登录用户ID（从Session或Token中获取）
            Integer operateEmpId = getCurrentUserId();
            
            // 构建操作日志对象
            OperateLog operateLog = new OperateLog();
            operateLog.setOperateEmpId(operateEmpId);
            operateLog.setOperateTime(LocalDateTime.now());
            operateLog.setClassName(joinPoint.getTarget().getClass().getName());
            operateLog.setMethodName(signature.getName());
            operateLog.setMethodParams(getMethodParams(joinPoint.getArgs()));
            operateLog.setReturnValue(getReturnValue(result));
            operateLog.setCostTime(costTime);
            
            // 插入日志
            operateLogMapper.insert(operateLog);
            log.info("操作日志记录成功: {}", operateLog);
            
        } catch (Exception e) {
            log.error("保存操作日志失败: {}", e.getMessage(), e);
        }
    }
    
    /**
     * 获取当前登录用户ID
     * 根据你的实际认证方式实现
     */
    private Integer getCurrentUserId() {
        try {
            // 方式一：从请求头获取Token并解析（需要配合JWT工具类）
             return CurrentHolder.getCurrentId();
            
            // 方式二：从Session中获取
            /*ServletRequestAttributes attributes =
                (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
            if (attributes != null) {
                HttpServletRequest request = attributes.getRequest();
                HttpSession session = request.getSession();
                Object userId = session.getAttribute("userId");
                if (userId instanceof Integer) {
                    return (Integer) userId;
                }
            }
            
            // 测试用：返回一个默认值，实际开发中改为真实获取方式
            return CurrentHolder.getCurrentId();*/
            
        } catch (Exception e) {
            log.warn("获取当前用户ID失败: {}", e.getMessage());
            return null;
        }
    }
    
    /**
     * 获取方法参数（转为JSON字符串）
     */
    private String getMethodParams(Object[] args) {
        if (args == null || args.length == 0) {
            return null;
        }
        try {
            // 参数可能过长，限制长度
            String params = JSON.toJSONString(args);
            if (params.length() > 2000) {
                params = params.substring(0, 1997) + "...";
            }
            return params;
        } catch (Exception e) {
            return Arrays.toString(args);
        }
    }
    
    /**
     * 获取返回值（转为JSON字符串）
     */
    private String getReturnValue(Object result) {
        if (result == null) {
            return null;
        }
        try {
            String returnValue = JSON.toJSONString(result);
            if (returnValue.length() > 2000) {
                returnValue = returnValue.substring(0, 1997) + "...";
            }
            return returnValue;
        } catch (Exception e) {
            return result.toString();
        }
    }
}