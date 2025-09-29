## ATM System (Java) — UML and Design Notes

```plantuml
@startuml
skinparam classAttributeIconSize 0

class ATM {
  - state: ATMState
  - currentCard: Card
  - currentAccount: BankAccount
  - pinValidator: PinValidationService
  - screen: Screen
  - printer: Printer
  - cashDispenser: CashDispenser
  - session: Session
  --
  + setState(state: ATMState): void
  + insertCard(card: Card): void
  + enterPin(pin: String): void
  + requestWithdrawal(amount: int): void
  + printMiniStatement(): void
  + changePin(oldPin: String, newPin: String): void
  + ejectCard(): void
}

interface ATMState {
  + insertCard(atm: ATM, card: Card): void
  + enterPin(atm: ATM, pin: String): void
  + requestWithdrawal(atm: ATM, amount: int): void
  + ejectCard(atm: ATM): void
  + printMiniStatement(atm: ATM): void
  + changePin(atm: ATM, oldPin: String, newPin: String): void
}

class IdleState
class CardInsertedState
class AuthenticatedState
class TransactionState

ATMState <|.. IdleState
ATMState <|.. CardInsertedState
ATMState <|.. AuthenticatedState
ATMState <|.. TransactionState

IdleState ..> ATM
CardInsertedState ..> ATM
AuthenticatedState ..> ATM
TransactionState ..> ATM

abstract class Card {
  - cardNumber: String
  - cardHolderName: String
  - bankName: String
  - isBlocked: boolean
  --
  + validatePin(pin: String): boolean
}

class DebitCard
class CreditCard
Card <|-- DebitCard
Card <|-- CreditCard

class CardFactory {
  + createCard(type: String): Card
}

class CardReader {
  + readCard(): Card
  + blockCard(card: Card): void
}

interface PinEntryInterface {
  + enterPin(): String
}

interface PinValidationService {
  + validate(pin: String, card: Card): boolean
}

class RealPinValidator
PinValidationService <|.. RealPinValidator

class PinValidatorProxy {
  - maxAttempts: int
}
PinValidationService <|.. PinValidatorProxy

class BankAccount {
  - holderName: String
  - ifscCode: String
  - balance: double
  - transactionHistory: List<Transaction>
  --
  + debit(amount: double): boolean
  + credit(amount: double): void
  + getMiniStatement(): List<Transaction>
}

class Transaction {
  - dateTime: Date
  - type: String
  - amount: double
}

class CashDispenser {
  - noteInventory: Map<int, int>
  + dispense(amount: int): Map<int, int>
  + hasSufficientCash(amount: int): boolean
}

class Printer {
  + print(transactions: List<Transaction>): void
}

class Screen {
  + displayMessage(msg: String): void
}

interface ChargeStrategy {
  + calculateCharge(amount: double): double
}

class ConcreteChargeStrategyBankA
ChargeStrategy <|.. ConcreteChargeStrategyBankA

class Session {
  - sessionWithdrawalLimit: double
  - dailyWithdrawalLimit: double
  - amountWithdrawnToday: double
  - amountWithdrawnThisSession: double
  - sessionStartTime: Date
  --
  + canWithdraw(amount: double): boolean
}

ATM --> CardReader
ATM --> PinEntryInterface
ATM --> PinValidationService
ATM --> CashDispenser
ATM --> Printer
ATM --> Screen
ATM --> Session
ATM --> ATMState

BankAccount "1" *-- "*" Transaction
@enduml
```

**SOLID Principle Violations & Solutions:**
- If all ATM context logic was kept in a single class, that would violate SRP. This design avoids this by extracting responsibilities to dedicated classes like CardReader, PinValidator, etc.
- If new states or card types required editing ATM logic, OCP would be violated. By using interfaces and patterns, new features can be added without modifying existing code.
- LSP is preserved by allowing Card subclasses to override validatePin and ATMState subclasses to extend state logic.
- ISP is preserved by using clear, focused interfaces (ATMState, PinEntryInterface).
- DIP is used as ATM relies on abstractions (ATMState, ChargeStrategy).

**Design Patterns Used & Problems Solved:**
- State Pattern: Models ATM operational phases. Each user interaction (inserting card, entering PIN, etc.) changes the system's state without complex if/else logic.
- Strategy Pattern: Enables per-bank fee calculation without hardcoding logic in BankAccount/ATM.
- Factory Pattern: Allows easy creation of various card types, supporting future extensions.
- Proxy Pattern: Encapsulates PIN attempt tracking and blocking in a proxy while delegating actual verification to a real validator, improving separation of concerns and enabling flexible swapping.



