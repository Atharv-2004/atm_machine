package src.session;

import java.util.Date;

public class Session {
    private double sessionWithdrawalLimit;
    private double dailyWithdrawalLimit;
    private double amountWithdrawnToday;
    private double amountWithdrawnThisSession;
    private Date sessionStartTime;

    public boolean canWithdraw(double amount) {
        if (isExpired()) {
            resetSession();
        }
        if (amount <= 0) {
            return false;
        }
        if (amountWithdrawnThisSession + amount > sessionWithdrawalLimit) {
            return false;
        }
        if (amountWithdrawnToday + amount > dailyWithdrawalLimit) {
            return false;
        }
        return true;
    }

    public void recordWithdrawal(double amount) {
        if (isExpired()) {
            resetSession();
        }
        amountWithdrawnThisSession += amount;
        amountWithdrawnToday += amount;
    }

    public void start(double sessionLimit, double dailyLimit) {
        this.sessionWithdrawalLimit = sessionLimit;
        this.dailyWithdrawalLimit = dailyLimit;
        this.amountWithdrawnThisSession = 0;
        if (this.sessionStartTime == null) {
            this.sessionStartTime = new Date();
        }
    }

    public boolean isExpired() {
        if (sessionStartTime == null) {
            return true;
        }
        long now = System.currentTimeMillis();
        long start = sessionStartTime.getTime();
        return now - start > 5 * 60 * 1000;
    }

    public void resetSession() {
        this.amountWithdrawnThisSession = 0;
        this.sessionStartTime = new Date();
    }
}


