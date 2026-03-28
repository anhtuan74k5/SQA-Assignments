package com.example;

public class RankCalculator {

/* 1 */    public int calculateRR(String matchResult, int combatScore) {
/* 2 */        if (matchResult == null) 
/* 3 */            throw new IllegalArgumentException("Lỗi đầu vào");

/* 4 */        if (combatScore < 0 || combatScore > 500) 
/* 5 */            throw new IllegalArgumentException("Lỗi đầu vào");

/* 6 */        switch (matchResult.toUpperCase()) {
/* 7 */            case "THẮNG":
/* 8 */                return (combatScore >= 300) ? 30 : 15;
/* 9 */            case "HÒA":
/* 10 */               return (combatScore >= 300) ? 5 : 0;
/* 11 */           case "THUA":
/* 12 */               return (combatScore >= 300) ? -10 : -25;
/* 13 */           default:
/* 14 */               throw new IllegalArgumentException("Lỗi đầu vào");
        }
    }
}