package src.state;

import src.atm.ATM;
import src.card.Card;
import src.strategy.ChargeStrategy;
import src.strategy.ChargeStrategyFactory;

public class AuthenticatedState implements ATMState {
    @Override
    public void insertCard(ATM atm, Card card) {
        atm.getScreen().displayMessage("A card is already inserted.");
    }

    @Override
    public void enterPin(ATM atm, String pin) {
        atm.getScreen().displayMessage("Already authenticated.");
    }

    @Override
    public void requestWithdrawal(ATM atm, int amount) {
        if (amount <= 0) {
            atm.getScreen().displayMessage("Invalid amount.");
            return;
        }
        if (amount % 100 != 0) {
            atm.getScreen().displayMessage("Amount must be multiple of 100.");
            return;
        }
        atm.ensureAccountAttached();
        if (!atm.getSession().canWithdraw(amount)) {
            atm.getScreen().displayMessage("Withdrawal exceeds session/daily limit.");
            return;
        }
        if (!atm.getCashDispenser().hasSufficientCash(amount)) {
            atm.getScreen().displayMessage("ATM has insufficient cash.");
            return;
        }
        ChargeStrategy feeStrategy = ChargeStrategyFactory.forBank(atm.getCurrentCard().getBankName());
        double fee = feeStrategy.calculateCharge(amount);
        double totalDebit = amount + fee;
        if (atm.getCurrentAccount().getBalance() < totalDebit) {
            atm.getScreen().displayMessage("Insufficient account balance including fees.");
            return;
        }
        atm.setState(new TransactionState());
        atm.getScreen().displayMessage("Processing withdrawal...");
        atm.setState(new AuthenticatedState());
        boolean debited = atm.getCurrentAccount().debit(totalDebit);
        if (!debited) {
            atm.getScreen().displayMessage("Debit failed.");
            return;
        }
        java.util.Map<Integer, Integer> notes = atm.getCashDispenser().dispense(amount);
        if (notes.isEmpty()) {
            atm.getScreen().displayMessage("Cannot dispense requested denominations.");
            atm.getCurrentAccount().credit(totalDebit);
            return;
        }
        atm.getSession().recordWithdrawal(amount);
        atm.getScreen().displayMessage("Please collect your cash: " + notes.toString());
        atm.getScreen().displayMessage("Fee charged: " + fee);
    }

    @Override
    public void ejectCard(ATM atm) {
        atm.getScreen().displayMessage("Card ejected.");
        atm.clearContext();
        atm.setState(new IdleState());
    }

    @Override
    public void printMiniStatement(ATM atm) {
        atm.ensureAccountAttached();
        atm.getPrinter().print(atm.getCurrentAccount().getMiniStatement());
    }

    @Override
    public void changePin(ATM atm, String oldPin, String newPin) {
        if (atm.getCurrentCard() == null) {
            atm.getScreen().displayMessage("No card.");
            return;
        }
        if (!atm.getCurrentCard().validatePin(oldPin)) {
            atm.getScreen().displayMessage("Old PIN incorrect.");
            return;
        }
        atm.getCurrentCard().setPin(newPin);
        atm.getScreen().displayMessage("PIN changed successfully.");
    }
}


