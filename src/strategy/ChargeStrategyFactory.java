package src.strategy;

public class ChargeStrategyFactory {
    public static ChargeStrategy forBank(String bankName) {
        if (bankName == null) {
            return new DefaultChargeStrategy();
        }
        String b = bankName.trim().toLowerCase();
        if (b.contains("banka")) {
            return new ConcreteChargeStrategyBankA();
        }
        return new DefaultChargeStrategy();
    }
}


