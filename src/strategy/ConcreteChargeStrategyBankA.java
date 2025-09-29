package src.strategy;

public class ConcreteChargeStrategyBankA implements ChargeStrategy {
    @Override
    public double calculateCharge(double amount) {
        return Math.max(0.0, amount * 0.01);
    }
}
