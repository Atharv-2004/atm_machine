package src.state;

import src.atm.ATM;
import src.card.Card;
import src.hardware.Screen;

public class IdleState implements ATMState {
    @Override
    public void insertCard(ATM atm, Card card) {
            if (card == null || card.isBlocked()) {
            atm.getScreen().displayMessage("Invalid or blocked card.");
            return;
        }
        atm.setCurrentCard(card);
        atm.ensureAccountAttached();
        atm.getSession().start(20000.0, 40000.0);
        atm.getScreen().displayMessage("Card inserted. Please enter PIN.");
        atm.setState(new CardInsertedState());
    }

    @Override
    public void enterPin(ATM atm, String pin) {
        atm.getScreen().displayMessage("No card inserted.");
    }

    @Override
    public void requestWithdrawal(ATM atm, int amount) {
        atm.getScreen().displayMessage("No card inserted.");
    }

    @Override
    public void ejectCard(ATM atm) {
        atm.getScreen().displayMessage("No card to eject.");
    }

    @Override
    public void printMiniStatement(ATM atm) {
        atm.getScreen().displayMessage("No card inserted.");
    }

    @Override
    public void changePin(ATM atm, String oldPin, String newPin) {
        atm.getScreen().displayMessage("No card inserted.");
    }
}


