package src.security;

import src.card.Card;

public class RealPinValidator implements PinValidationService {
    @Override
    public boolean validate(String pin, Card card) {
        return card != null && !card.isBlocked() && card.validatePin(pin);
    }
}
