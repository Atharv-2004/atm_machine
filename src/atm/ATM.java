package src.atm;

import src.card.Card;
import src.hardware.CashDispenser;
import src.hardware.Printer;
import src.hardware.Screen;
import src.security.PinEntryInterface;
import src.security.PinValidationService;
import src.session.Session;
import src.state.ATMState;
import src.state.IdleState;

public class ATM {
    private ATMState state;
    private Card currentCard;
    private BankAccount currentAccount;
    private PinValidationService pinValidator;
    private Screen screen;
    private Printer printer;
    private CashDispenser cashDispenser;
    private Session session;
    private PinEntryInterface pinEntry;

    public ATM(PinValidationService pinValidator, Screen screen, Printer printer, CashDispenser cashDispenser,
            Session session,
            PinEntryInterface pinEntry) {
        this.pinValidator = pinValidator;
        this.screen = screen;
        this.printer = printer;
        this.cashDispenser = cashDispenser;
        this.session = session;
        this.pinEntry = pinEntry;
        this.state = new IdleState();
    }

    public void setState(ATMState state) {
        this.state = state;
    }

    public void insertCard(Card card) {
        state.insertCard(this, card);
    }

    public void enterPin(String pin) {
        state.enterPin(this, pin);
    }

    public void requestWithdrawal(int amount) {
        state.requestWithdrawal(this, amount);
    }

    public void printMiniStatement() {
        state.printMiniStatement(this);
    }

    public void changePin(String oldPin, String newPin) {
        state.changePin(this, oldPin, newPin);
    }

    public void ejectCard() {
        state.ejectCard(this);
    }

    public Card getCurrentCard() {
        return currentCard;
    }

    public void setCurrentCard(Card currentCard) {
        this.currentCard = currentCard;
    }

    public BankAccount getCurrentAccount() {
        return currentAccount;
    }

    public void setCurrentAccount(BankAccount currentAccount) {
        this.currentAccount = currentAccount;
    }

    public PinValidationService getPinValidator() {
        return pinValidator;
    }

    public Screen getScreen() {
        return screen;
    }

    public Printer getPrinter() {
        return printer;
    }

    public CashDispenser getCashDispenser() {
        return cashDispenser;
    }

    public Session getSession() {
        return session;
    }

    public PinEntryInterface getPinEntry() {
        return pinEntry;
    }

    public void clearContext() {
        this.currentCard = null;
        this.currentAccount = null;
    }

    public void ensureAccountAttached() {
        if (this.currentAccount == null && this.currentCard != null) {
            this.currentAccount = new BankAccount(this.currentCard.getCardHolderName(), "IFSC0001", 10000.0);
        }
    }
}
