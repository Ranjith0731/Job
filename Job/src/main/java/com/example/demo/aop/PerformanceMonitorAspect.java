package com.example.demo.aop;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class PerformanceMonitorAspect {

    @Around("execution(* com.example.demo.service.impl..*(..))")
    public Object monitorExecutionTime(ProceedingJoinPoint joinPoint) throws Throwable {
        long start = System.nanoTime();
        try {
            return joinPoint.proceed();
        } finally {
            long timeTaken = (System.nanoTime() - start) / 1_000_000;
            System.out.println("[MONITOR] " + joinPoint.getSignature() + " executed in " + timeTaken + " ms");
        }
    }
}
