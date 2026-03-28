package com.example;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import static org.junit.jupiter.api.Assertions.*;

public class RankCalculatorWhiteBoxTest {

    private final RankCalculator calculator = new RankCalculator();

    // 1. Kiểm thử các luồng trả về kết quả hợp lệ 
    @ParameterizedTest(name = "C2 Hợp lệ: Trận {0}, Điểm {1} -> Nhận {2} RR")
    @CsvSource({
            "THẮNG, 350, 30",  // TC_04
            "THẮNG, 150, 15",  // TC_05
            "HÒA, 400, 5",     // TC_06
            "HÒA, 200, 0",     // TC_07
            "THUA, 450, -10",  // TC_08
            "THUA, 220, -25"   // TC_09
    })
    void testValidBranches(String result, int score, int expectedRR) {
        assertEquals(expectedRR, calculator.calculateRR(result, score));
    }

    // 2. Kiểm thử luồng điểm số và kết quả rác 
    @ParameterizedTest(name = "C2 Báo Lỗi: Trận {0}, Điểm {1}")
    @CsvSource({
            "THẮNG, -1", // TC_02 (Lỗi điểm số)
            "HỦY, 250"   // TC_03 (Lỗi case default)
    })
    void testExceptionBranches(String result, int score) {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            calculator.calculateRR(result, score);
        });
        assertEquals("Lỗi đầu vào", exception.getMessage());
    }

    // 3. Kiểm thử luồng dữ liệu bị Null 
    @Test
    void testNullMatchResultBranch() {
        // TC_01 (Lỗi null)
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            calculator.calculateRR(null, 250);
        });
        assertEquals("Lỗi đầu vào", exception.getMessage());
    }
}