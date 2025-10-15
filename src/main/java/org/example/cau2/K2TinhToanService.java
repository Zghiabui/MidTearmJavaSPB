package org.example.cau2;

import org.springframework.stereotype.Component;

@Component
public class K2TinhToanService implements TinhToanService {
    @Override
    public int cong(int a, int b) {
        System.out.println("Câu 2: Đang thực hiện phép cộng...");
        return a + b;
    }
}