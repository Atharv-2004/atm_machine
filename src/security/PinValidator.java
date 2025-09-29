package src.security;

import java.util.Date;
import java.util.Map;
import java.util.HashMap;
import src.card.Card;

public class PinValidator {
    private int maxAttempts;
    private Map<Card, Date> blockedCards;
    private Map<Card, Integer> attempts;

    public PinValidator(int maxAttempts) {
        this.maxAttempts = maxAttempts;
        this.blockedCards = new HashMap<>();
        this.attempts = new HashMap<>();
    }

    public boolean validate(String pin, Card card) {
        if (card == null) {
            return false;
        }
        if (card.isBlocked()) {
            return false;
        }
        if (blockedCards.containsKey(card)) {
            card.setBlocked(true);
            return false;
        }
        boolean ok = card.validatePin(pin);
        if (ok) {
            attempts.put(card, 0);
            return true;
        }
        int count = attempts.getOrDefault(card, 0) + 1;
        attempts.put(card, count);
        if (count >= maxAttempts) {
            blockedCards.put(card, new Date());
            card.setBlocked(true);
        }
        return false;
    }
}


