package src.state;

import src.atm.ATM;
import src.card.Card;

public interface ATMState {
    void insertCard(ATM atm, Card card);
    void enterPin(ATM atm, String pin);
    void requestWithdrawal(ATM atm, int amount);
    void ejectCard(ATM atm);
    void printMiniStatement(ATM atm);
    void changePin(ATM atm, String oldPin, String newPin);
}


