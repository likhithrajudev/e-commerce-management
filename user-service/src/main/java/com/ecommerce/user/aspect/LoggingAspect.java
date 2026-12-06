package com.ecommerce.user.aspect;

import org.apache.logging.log4j.LogManager;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.apache.logging.log4j.Logger;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {
    private static  final Logger logger = LogManager.getLogger(LoggingAspect.class);

    @Around("execution(* com.ecommerce.user.service.*.*(..))")
    public Object logExecution(ProceedingJoinPoint joinPoint) throws Throwable {
        String methodName = joinPoint.getSignature().getName();
        long startTime = System.currentTimeMillis();
        logger.info("Entering method: {}", methodName);
        try{
            Object result = joinPoint.proceed();

            long executionTime = System.currentTimeMillis() - startTime;

            logger.info(
                    "Exiting method: {} | Execution time: {} ms",
                    methodName,
                    executionTime
            );

            return result;
        } catch (Throwable exception) {
            logger.error(
                    "Exeception in method: {} | Error: {}",
                    methodName,
                    exception.getMessage()
            );
            throw exception;
        }
    }
}
