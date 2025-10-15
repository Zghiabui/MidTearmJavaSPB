package org.example.cau2;

import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class GhiLog {
    @After("execution(* org.example.cau2.TinhToanService.cong(..))")
    public void logSauKhiCong() {
        System.out.println("Câu 2 - AOP Log: Phép cộng đã được thực hiện");
    }
}