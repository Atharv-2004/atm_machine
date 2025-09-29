package src.atm;

import java.util.List;
import java.util.ArrayList;
import java.util.Collections;

public class BankAccount {
    private String holderName;
    private String ifscCode;
    private double balance;
    private List<Transaction> transactionHistory;

    public BankAccount(String holderName, String ifscCode, double openingBalance) {
        this.holderName = holderName;
        this.ifscCode = ifscCode;
        this.balance = openingBalance;
        this.transactionHistory = new ArrayList<>();
    }

    public boolean debit(double amount) {
        if (amount <= 0) {
            return false;
        }
        if (balance >= amount) {
            balance -= amount;
            transactionHistory.add(new Transaction(new java.util.Date(), "DEBIT", amount));
            return true;
        }
        return false;
    }

    public void credit(double amount) {
        if (amount <= 0) {
            return;
        }
        balance += amount;
        transactionHistory.add(new Transaction(new java.util.Date(), "CREDIT", amount));
    }

    public List<Transaction> getMiniStatement() {
        int size = transactionHistory.size();
        int from = Math.max(0, size - 10);
        List<Transaction> slice = transactionHistory.subList(from, size);
        return Collections.unmodifiableList(new ArrayList<>(slice));
    }

    public double getBalance() {
        return balance;
    }
}


