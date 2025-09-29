package src.state;

import src.atm.ATM;
import src.card.Card;
import src.hardware.Screen;

public class CardInsertedState implements ATMState {
    @Override
    public void insertCard(ATM atm, Card card) {
        atm.getScreen().displayMessage("Card already inserted.");
    }

    @Override
    public void enterPin(ATM atm, String pin) {
        Card card = atm.getCurrentCard();
        if (card == null) {
            atm.getScreen().displayMessage("No card inserted.");
            atm.setState(new IdleState());
            return;
        }
        boolean ok = atm.getPinValidator().validate(pin, card);
        if (ok) {
            atm.getScreen().displayMessage("PIN accepted.");
            atm.setState(new AuthenticatedState());
        } else {
            if (card.isBlocked()) {
                atm.getScreen().displayMessage("Card blocked due to invalid PIN attempts.");
                atm.clearContext();
                atm.setState(new IdleState());
            } else {
                atm.getScreen().displayMessage("Invalid PIN. Try again.");
            }
        }
    }

    @Override
    public void requestWithdrawal(ATM atm, int amount) {
        atm.getScreen().displayMessage("Enter PIN first.");
    }

    @Override
    public void ejectCard(ATM atm) {
        atm.getScreen().displayMessage("Card ejected.");
        atm.clearContext();
        atm.setState(new IdleState());
    }

    @Override
    public void printMiniStatement(ATM atm) {
        atm.getScreen().displayMessage("Enter PIN first.");
    }

    @Override
    public void changePin(ATM atm, String oldPin, String newPin) {
        atm.getScreen().displayMessage("Enter PIN first.");
    }
}


