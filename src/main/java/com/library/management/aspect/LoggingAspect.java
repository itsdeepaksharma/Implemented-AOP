package com.library.management.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Slf4j
public class LoggingAspect {

    private final Logger logger = LoggerFactory.getLogger(this.getClass());

    // point cut for all the methods in the service package

    @Pointcut("execution(* com.library.management.service.*.*(..))")
    public void serviceMethods() {}

    @Before("serviceMethods()")
    public void logMethodEntry(JoinPoint joinPoint ) {
        logger.info("AOP: Calling method -> {}", joinPoint.getSignature().getName());
    }

    @After("serviceMethods()")
    public void logMethodExit(JoinPoint joinPoint ) {
        logger.info("AOP: Exiting method -> {}", joinPoint.getSignature().getName());
    }

    @AfterThrowing("serviceMethods()")
    public void logMethodThrowing(JoinPoint joinPoint ) {
        logger.info("AOP: Method {} threw an exception", joinPoint.getSignature().getName());
    }

    @Around("serviceMethods()")
    public Object measureTime(ProceedingJoinPoint joinPoint ) throws Throwable {

        long startTime = System.currentTimeMillis();

        Object result = joinPoint.proceed();

        long timeTaken = System.currentTimeMillis() - startTime;

        logger.info("AOP: Methodcompleted in {} ms",
                timeTaken,
                joinPoint.getSignature().getName());
        return result;
    }

}
