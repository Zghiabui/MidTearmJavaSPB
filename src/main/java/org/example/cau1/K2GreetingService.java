package org.example.cau1;

import org.springframework.stereotype.Component;

@Component
public class K2GreetingService implements GreetingService {
    @Override
    public String getGreeting() {
        return "Xin chào từ Kon me may!";
    }
}