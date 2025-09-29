package src.hardware;

import src.card.Card;
import src.factory.CardFactory;
import java.util.Scanner;

public class CardReader {
    public Card readCard() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter card type (debit/credit): ");
        String type = sc.nextLine();
        System.out.print("Enter card number: ");
        String number = sc.nextLine();
        System.out.print("Enter card holder name: ");
        String holder = sc.nextLine();
        System.out.print("Enter bank name: ");
        String bank = sc.nextLine();
        System.out.print("Set card PIN: ");
        String pin = sc.nextLine();
        CardFactory factory = new CardFactory();
        return factory.createCard(type, number, holder, bank, pin);
    }

    public void blockCard(Card card) {
        if (card != null) {
            card.setBlocked(true);
        }
    }
}


