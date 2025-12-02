package ua.edu.ucu.apps.atm;

import java.util.LinkedHashMap;
import java.util.Map;

public class WithdrawalRequest {
    private int remainingAmount;
    private Map<Integer, Integer> bills;

    public WithdrawalRequest(int amount) {
        this.remainingAmount = amount;
        this.bills = new LinkedHashMap<>();
    }

    public int getRemainingAmount() {
        return remainingAmount;
    }

    public void setRemainingAmount(int amount) {
        this.remainingAmount = amount;
    }

    public void addBills(int denomination, int count) {
        bills.put(denomination, count);
    }

    public String getResult() {
        if (bills.isEmpty()) {
            return "No bills dispensed";
        }
        
        StringBuilder sb = new StringBuilder("Dispensed:\n");
        for (Map.Entry<Integer, Integer> entry : bills.entrySet()) {
            sb.append(entry.getKey()).append(" x ").append(entry.getValue()).append("\n");
        }
        return sb.toString();
    }
}