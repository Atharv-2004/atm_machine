package src.hardware;

import java.util.List;
import src.atm.Transaction;

public class Printer {
    public void print(List<Transaction> transactions) {
        System.out.println("----- Mini Statement -----");
        if (transactions == null || transactions.isEmpty()) {
            System.out.println("No transactions available.");
        } else {
            for (Transaction t : transactions) {
                System.out.println(t.getDateTime() + " | " + t.getType() + " | " + t.getAmount());
            }
        }
        System.out.println("-------------------------");
    }
}


