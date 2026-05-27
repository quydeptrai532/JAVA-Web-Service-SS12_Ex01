package com.example.ex01.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Aspect
@Component
public class LoggingAspect {

    private static final Logger logger = LoggerFactory.getLogger(LoggingAspect.class);

    // Bước 1: @Before - log method name + params cho Controller
    @Before("execution(* com.example.ex01.controller.*.*(..))")
    public void logBeforeControllerMethod(JoinPoint joinPoint) {
        String methodName = joinPoint.getSignature().getName();
        Object[] args = joinPoint.getArgs();
        logger.info("[@Before] Controller Method: {} | Arguments: {}", methodName, Arrays.toString(args));
    }

    // Bước 2: @AfterReturning - log method name + result cho Service
    @AfterReturning(pointcut = "execution(* com.example.ex01.service.*.*(..))", returning = "result")
    public void logAfterReturningServiceMethod(JoinPoint joinPoint, Object result) {
        String methodName = joinPoint.getSignature().getName();
        logger.info("[@AfterReturning] Service Method: {} | Returned: {}", methodName, result);
    }

    // Bước 3: @Around - đo thời gian thực thi cho Controller
    @Around("execution(* com.example.ex01.controller.*.*(..))")
    public Object logAroundControllerMethod(ProceedingJoinPoint joinPoint) throws Throwable {
        long startTime = System.currentTimeMillis();

        // Cho phép method thực thi
        Object result = joinPoint.proceed();

        long endTime = System.currentTimeMillis();
        long executionTime = endTime - startTime;

        String methodName = joinPoint.getSignature().getName();
        logger.info("[@Around] Controller Method '{}' executed in {} ms", methodName, executionTime);

        return result;
    }
}