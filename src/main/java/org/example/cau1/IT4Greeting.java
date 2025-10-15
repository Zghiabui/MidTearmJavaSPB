package org.example.cau1;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class IT4Greeting {

    private final GreetingService greetingService;

    @Autowired
    public IT4Greeting(GreetingService greetingService) {
        this.greetingService = greetingService;
    }

    public void showGreeting() {
        System.out.println("Câu 1: " + greetingService.getGreeting());
    }
}