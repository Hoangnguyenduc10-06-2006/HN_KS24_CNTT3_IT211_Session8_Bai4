package com.btvn.ss8ex4.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Slf4j
public class LoggingAspect {

    @AfterThrowing(pointcut = "execution(* com.btvn.ss8ex4.service.*.*(..))", throwing = "ex")
    public void silentLog(JoinPoint joinPoint, Throwable ex) {
        String className = joinPoint.getTarget().getClass().getSimpleName();
        String methodName = joinPoint.getSignature().getName();

        System.out.println("\n------------------ [SILENT LOGGING] ------------------");
        log.error("[SECURITY LOG] Lỗi phát sinh tại Class: {}, Hàm: {}", className, methodName);
        log.error("[SECURITY LOG] Nội dung lỗi: {}", ex.getMessage());
        System.out.println("---------------------------------------------------------\n");
    }
}