package src.state;

import src.atm.ATM;
import src.card.Card;

public class TransactionState implements ATMState {
    @Override
    public void insertCard(ATM atm, Card card) {
        atm.getScreen().displayMessage("Transaction in progress. Please wait.");
    }

    @Override
    public void enterPin(ATM atm, String pin) {
        atm.getScreen().displayMessage("Transaction in progress. Please wait.");
    }

    @Override
    public void requestWithdrawal(ATM atm, int amount) {
        atm.getScreen().displayMessage("Transaction in progress. Please wait.");
    }

    @Override
    public void ejectCard(ATM atm) {
        atm.getScreen().displayMessage("Transaction in progress. Please wait.");
    }

    @Override
    public void printMiniStatement(ATM atm) {
        atm.getScreen().displayMessage("Transaction in progress. Please wait.");
    }

    @Override
    public void changePin(ATM atm, String oldPin, String newPin) {
        atm.getScreen().displayMessage("Transaction in progress. Please wait.");
    }
}


