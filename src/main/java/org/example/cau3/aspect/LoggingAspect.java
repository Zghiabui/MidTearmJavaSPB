package org.example.cau3.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Aspect
@Component
public class LoggingAspect {

    private final Logger log = LoggerFactory.getLogger(this.getClass());

    // Advice này sẽ chạy trước khi bất kỳ phương thức nào trong GiaoDichController được thực thi
    @Before("execution(* org.example.cau3.controller.GiaoDichController.*(..))")
    public void logBeforeControllerMethod(JoinPoint joinPoint) {
        log.info("AOP Log - Câu 5: Bắt đầu thực thi: {}.{}() với tham số = {}",
                joinPoint.getSignature().getDeclaringTypeName(),
                joinPoint.getSignature().getName(),
                Arrays.toString(joinPoint.getArgs()));
    }
}