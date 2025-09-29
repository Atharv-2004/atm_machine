package src.factory;

import src.card.Card;
import src.card.CreditCard;
import src.card.DebitCard;

public class CardFactory {
    public Card createCard(String type, String cardNumber, String holder, String bank, String pin) {
        if (type == null) {
            return null;
        }
        String t = type.trim().toLowerCase();
        if (t.equals("debit")) {
            return new DebitCard(cardNumber, holder, bank, pin);
        }
        if (t.equals("credit")) {
            return new CreditCard(cardNumber, holder, bank, pin);
        }
        return null;
    }
}
