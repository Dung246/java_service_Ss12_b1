package com.example.java_service_ss12_b1.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Aspect
@Component
public class LoggingAspect {
    @Before("execution(* com.example.java_service_ss12_b1.controller.*.*(..))")
    public void logBefore(org.aspectj.lang.JoinPoint joinPoint) {
        String methodName = joinPoint.getSignature().getName();
        Object[] args = joinPoint.getArgs();
        System.out.println("========== BEFORE ==========");
        System.out.println("Method: " + methodName);
        System.out.println("Arguments: " + Arrays.toString(args));
    }
    @AfterReturning(
            pointcut = "execution(* com.example.java_service_ss12_b1.service.*.*(..)) || execution(* com.example.java_service_ss12_b1.service.*.*(..))",
            returning = "result"
    )
    public void logAfterReturning(
            org.aspectj.lang.JoinPoint joinPoint,
            Object result
    ) {
        String methodName = joinPoint.getSignature().getName();
        System.out.println("========== AFTER RETURNING ==========");
        System.out.println("Method: " + methodName);
        System.out.println("Return: " + result);
    }

    @Around("execution(* com.example.java_service_ss12_b1.controller.*.*(..))")
    public Object logExecutionTime(ProceedingJoinPoint joinPoint)
            throws Throwable {
        long start = System.currentTimeMillis();
        Object result = joinPoint.proceed();
        long end = System.currentTimeMillis();
        System.out.println("========== AROUND ==========");
        System.out.println(joinPoint.getSignature().getName() + " executed in " + (end - start) + " ms");
        return result;
    }
}