package src.card;

public abstract class Card {
    protected String cardNumber;
    protected String cardHolderName;
    protected String bankName;
    protected boolean isBlocked;
    protected String pin;

    public Card(String cardNumber, String cardHolderName, String bankName, String pin) {
        this.cardNumber = cardNumber;
        this.cardHolderName = cardHolderName;
        this.bankName = bankName;
        this.pin = pin;
        this.isBlocked = false;
    }

    public abstract boolean validatePin(String pin);

    public String getCardNumber() {
        return cardNumber;
    }

    public String getCardHolderName() {
        return cardHolderName;
    }

    public String getBankName() {
        return bankName;
    }

    public boolean isBlocked() {
        return isBlocked;
    }

    public void setBlocked(boolean blocked) {
        this.isBlocked = blocked;
    }

    public void setPin(String newPin) {
        this.pin = newPin;
    }
}


