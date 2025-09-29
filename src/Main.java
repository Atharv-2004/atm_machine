package src;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import src.atm.ATM;
import src.card.Card;
import src.hardware.CardReader;
import src.hardware.CashDispenser;
import src.hardware.Printer;
import src.hardware.Screen;
import src.security.ConsolePinEntry;
import src.security.PinEntryInterface;
import src.security.PinValidationService;
import src.security.RealPinValidator;
import src.security.PinValidatorProxy;
import src.session.Session;

public class Main {
    public static void main(String[] args) {
        Screen screen = new Screen();
        Printer printer = new Printer();
        CashDispenser dispenser = new CashDispenser();
        Map<Integer, Integer> inventory = new HashMap<>();
        inventory.put(2000, 10);
        inventory.put(500, 20);
        inventory.put(200, 30);
        inventory.put(100, 50);
        dispenser.setNoteInventory(inventory);

        Session session = new Session();
        PinValidationService real = new RealPinValidator();
        PinValidationService pinValidator = new PinValidatorProxy(real, 3);
        PinEntryInterface pinEntry = new ConsolePinEntry();
        ATM atm = new ATM(pinValidator, screen, printer, dispenser, session, pinEntry);

        CardReader reader = new CardReader();
        Card card = reader.readCard();
        if (card == null) {
            screen.displayMessage("Failed to read card.");
            return;
        }
        atm.insertCard(card);
        Scanner sc = new Scanner(System.in);
        while (true) {
            screen.displayMessage("1) Enter PIN  2) Withdraw  3) Mini Statement  4) Change PIN  5) Eject  0) Exit");
            String choice = sc.nextLine();
            if ("0".equals(choice)) {
                break;
            }
            switch (choice) {
                case "1":
                    String pin = pinEntry.enterPin();
                    atm.enterPin(pin);
                    break;
                case "2":
                    screen.displayMessage("Enter amount: ");
                    String amtStr = sc.nextLine();
                    try {
                        int amt = Integer.parseInt(amtStr);
                        atm.requestWithdrawal(amt);
                    } catch (NumberFormatException ex) {
                        screen.displayMessage("Invalid number.");
                    }
                    break;
                case "3":
                    atm.printMiniStatement();
                    break;
                case "4":
                    screen.displayMessage("Enter old PIN: ");
                    String oldp = sc.nextLine();
                    screen.displayMessage("Enter new PIN: ");
                    String newp = sc.nextLine();
                    atm.changePin(oldp, newp);
                    break;
                case "5":
                    atm.ejectCard();
                    break;
                default:
                    screen.displayMessage("Unknown option.");
            }
        }
        screen.displayMessage("Goodbye.");
    }
}
