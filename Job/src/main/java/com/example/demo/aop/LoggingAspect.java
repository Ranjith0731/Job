package com.example.demo.aop;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.stereotype.Component;
import java.util.Arrays;
import java.util.logging.Logger;

@Aspect
@Component
public class LoggingAspect {
    private static final Logger logger = Logger.getLogger(LoggingAspect.class.getName());

    @Around("execution(* com.example.demo.controller..*(..)) || execution(* com.example.demo.service.impl..*(..))")
    public Object logMethodExecution(ProceedingJoinPoint joinPoint) throws Throwable {
        MethodSignature signature = (MethodSignature) joinPoint.getSignature();
        String methodName = signature.toShortString();
        Object[] args = joinPoint.getArgs();

        logger.info("Entering " + methodName + " with arguments " + Arrays.toString(args));
        long start = System.currentTimeMillis();
        try {
            Object result = joinPoint.proceed();
            long duration = System.currentTimeMillis() - start;
            logger.info("Exiting " + methodName + " | Duration: " + duration + " ms | Return: " + result);
            return result;
        } catch (Throwable ex) {
            logger.severe("Exception in " + methodName + ": " + ex.getMessage());
            throw ex;
        }
    }
}
