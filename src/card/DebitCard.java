package src.card;

public class DebitCard extends Card {
    public DebitCard(String cardNumber, String cardHolderName, String bankName, String pin) {
        super(cardNumber, cardHolderName, bankName, pin);
    }

    @Override
    public boolean validatePin(String pin) {
        return this.pin != null && this.pin.equals(pin);
    }
}


