package com.example;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import static org.junit.jupiter.api.Assertions.*;

public class RankCalculatorTest {

    private final RankCalculator calculator = new RankCalculator();

    @ParameterizedTest(name = "TC Hợp lệ: Trận {0}, Điểm {1} -> Nhận {2} RR")
    @CsvSource({
            // Các Test Case từ Bảng Quyết Định
            "THẮNG, 150, 15",
            "THẮNG, 350, 30",
            "HÒA, 200, 0",
            "HÒA, 400, 5",
            "THUA, 220, -25",
            "THUA, 450, -10",
            
            // Các Test Case bổ sung từ Giá trị biên (nom, min, max)
            "THẮNG, 0, 15",
            "THẮNG, 1, 15",
            "THẮNG, 250, 15",
            "THẮNG, 499, 30",
            "THẮNG, 500, 30"
    })
    void testValidInputs(String result, int score, int expectedRR) {
        assertEquals(expectedRR, calculator.calculateRR(result, score));
    }


    
    @ParameterizedTest(name = "TC Báo Lỗi: Trận {0}, Điểm {1} -> Ném Exception")
    @CsvSource({
            // Các Test Case lỗi từ Bảng Quyết Định
            "THẮNG, -5",
            "THẮNG, 550",
            "HÒA, -10",
            "HÒA, 600",
            "THUA, -20",
            "THUA, 650",
            
            // Các Test Case lỗi bổ sung từ Giá trị biên
            "THẮNG, -1",
            "THẮNG, 501"
    })
    void testInvalidInputs(String result, int score) {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            calculator.calculateRR(result, score);
        });
        assertEquals("Lỗi đầu vào", exception.getMessage());
    }
}