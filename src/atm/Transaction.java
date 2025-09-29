package src.atm;

import java.util.Date;

public class Transaction {
    private Date dateTime;
    private String type;
    private double amount;

    public Transaction(Date dateTime, String type, double amount) {
        this.dateTime = dateTime;
        this.type = type;
        this.amount = amount;
    }

    public Date getDateTime() {
        return dateTime;
    }

    public String getType() {
        return type;
    }

    public double getAmount() {
        return amount;
    }
}


