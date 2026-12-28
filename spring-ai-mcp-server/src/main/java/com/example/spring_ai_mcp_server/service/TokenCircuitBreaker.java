package com.example.spring_ai_mcp_server.service;

public class TokenCircuitBreaker {
    String checkBudget(double spentToday, double dailyLimit) {
        if (spentToday >= dailyLimit) {
            return "CIRCUIT OPEN: Agent loop halted at $" + spentToday + "Budget saved.";
        }
        return "CIRCUIT CLOSED: Safe to proceed ($" + spentToday + " / $" + dailyLimit + ")";
    }

    public static void main(String[] a) {
        System.out.println(new TokenCircuitBreaker().checkBudget(5000, 5000));
    }
}
