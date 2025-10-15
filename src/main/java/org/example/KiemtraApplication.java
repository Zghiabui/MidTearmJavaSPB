package org.example;

import org.example.cau1.IT4Greeting;
import org.example.cau2.TinhToanService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

@SpringBootApplication
@EnableAspectJAutoProxy
public class KiemtraApplication {

    public static void main(String[] args) {
        SpringApplication.run(KiemtraApplication.class, args);
        System.out.println("\n>>> Ung dung da khoi dong thanh cong! <<<");
        System.out.println("API documentation (Swagger UI) co san tai: http://localhost:8081/swagger-ui.html");
    }


    @Bean
    public CommandLineRunner runCau1(IT4Greeting it4Greeting) {
        return args -> {
            System.out.println("\n--- THUC THI CAU 1 ---");
            it4Greeting.showGreeting();
        };
    }


    @Bean
    public CommandLineRunner runCau2(TinhToanService tinhToanService) {
        return args -> {
            System.out.println("\n--- THUC THI CAU 2 ---");
            int ketQua = tinhToanService.cong(2, 3);
            System.out.println("Ket qua phep cong: 2 + 3 = " + ketQua);
        };
    }
}