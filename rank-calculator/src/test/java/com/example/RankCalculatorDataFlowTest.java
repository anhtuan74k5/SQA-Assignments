package com.example;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import static org.junit.jupiter.api.Assertions.*;

public class RankCalculatorDataFlowTest {

    private final RankCalculator calculator = new RankCalculator();

    // 1. Kiểm thử các luồng tính toán trả về kết quả hợp lệ (Test case 4, 5, 6, 7, 8, 9)
    @ParameterizedTest(name = "TC{index}: Trận {0}, Điểm {1} -> Nhận {2} RR")
    @CsvSource({
            "THẮNG, 350, 30",  // TC4: Path 1-2(F)-4(F)-6(THẮNG)-8(T)-15
            "THẮNG, 250, 15",  // TC5: Path 1-2(F)-4(F)-6(THẮNG)-8(F)-16
            "HÒA, 320, 5",     // TC6: Path 1-2(F)-4(F)-6(HÒA)-10(T)-17
            "HÒA, 220, 0",     // TC7: Path 1-2(F)-4(F)-6(HÒA)-10(F)-18
            "THUA, 330, -10",  // TC8: Path 1-2(F)-4(F)-6(THUA)-12(T)-19
            "THUA, 230, -25"   // TC9: Path 1-2(F)-4(F)-6(THUA)-12(F)-20
    })
    void testValidDataFlow(String matchResult, int combatScore, int expectedRR) {
        assertEquals(expectedRR, calculator.calculateRR(matchResult, combatScore));
    }

    // 2. Kiểm thử các luồng quăng ngoại lệ do giá trị rác/vượt miền (Test case 2, 3)
    @ParameterizedTest(name = "TC{index}: Trận {0}, Điểm {1} -> Exception")
    @CsvSource({
            "THẮNG, -10", // TC2: Path 1-2(F)-4(T)-5 (combatScore < 0)
            "HỦY, 100"    // TC3: Path 1-2(F)-4(F)-6(default)-14 (Vào default case)
    })
    void testExceptionDataFlow(String matchResult, int combatScore) {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            calculator.calculateRR(matchResult, combatScore);
        });
        assertEquals("Lỗi đầu vào", exception.getMessage());
    }

    // 3. Kiểm thử luồng dữ liệu biến matchResult bị Null (Test case 1)
    @Test
    void testNullMatchResult() {
        // TC1: Path 1-2(T)-3
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            calculator.calculateRR(null, 0); 
        });
        assertEquals("Lỗi đầu vào", exception.getMessage());
    }
}