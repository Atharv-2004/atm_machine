package src.security;

import java.util.Scanner;

public class ConsolePinEntry implements PinEntryInterface {
    @Override
    public String enterPin() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter PIN: ");
        return sc.nextLine();
    }
}
