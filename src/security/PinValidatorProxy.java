package src.security;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import src.card.Card;

public class PinValidatorProxy implements PinValidationService {
    private final PinValidationService real;
    private final int maxAttempts;
    private final Map<Card, Integer> attempts = new HashMap<>();
    private final Map<Card, Date> blocked = new HashMap<>();

    public PinValidatorProxy(PinValidationService real, int maxAttempts) {
        this.real = real;
        this.maxAttempts = maxAttempts;
    }

    @Override
    public boolean validate(String pin, Card card) {
        if (card == null || card.isBlocked() || blocked.containsKey(card)) {
            return false;
        }
        boolean ok = real.validate(pin, card);
        if (ok) {
            attempts.put(card, 0);
            return true;
        }
        int n = attempts.getOrDefault(card, 0) + 1;
        attempts.put(card, n);
        if (n >= maxAttempts) {
            card.setBlocked(true);
            blocked.put(card, new Date());
        }
        return false;
    }
}
