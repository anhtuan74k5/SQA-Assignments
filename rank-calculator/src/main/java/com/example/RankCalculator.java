package com.example;

public class RankCalculator {

    public int calculateRR(String matchResult, int combatScore) {
        if (combatScore < 0 || combatScore > 500) {
            throw new IllegalArgumentException("Lỗi đầu vào");
        }

        if (matchResult == null) {
            throw new IllegalArgumentException("Lỗi đầu vào");
        }

        switch (matchResult.toUpperCase()) {
            case "THẮNG":
                return (combatScore >= 300) ? 30 : 15;
            case "HÒA":
                return (combatScore >= 300) ? 5 : 0;
            case "THUA":
                return (combatScore >= 300) ? -10 : -25;
            default:
                throw new IllegalArgumentException("Lỗi đầu vào");
        }
    }
}