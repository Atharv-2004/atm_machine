package src.security;

import src.card.Card;

public interface PinValidationService {
    boolean validate(String pin, Card card);
}
