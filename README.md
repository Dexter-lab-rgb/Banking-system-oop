# Banking-system-oop

# Banking System (Java OOP Project)

A simple console-based banking system demonstrating core object-oriented programming
principles in Java, including two account types (Savings and Current) with deposit,
withdrawal, and interest calculation functionality.

## Classes

- **Account** — Abstract base class holding shared fields (account number, owner name, balance, transaction history) and shared behavior (deposit). Cannot be instantiated directly, since some behavior (withdrawal rules, interest calculation) is left to subclasses.
- **SavingsAccount** — Extends `Account`. Earns interest based on a fixed interest rate and disallows withdrawals that would take the balance below zero.
- **CurrentAccount** — Extends `Account`. Does not earn interest, but allows withdrawals to go negative up to a defined overdraft limit.
- **Transaction** — Represents a single deposit or withdrawal record (type, amount, resulting balance, timestamp), stored in an account's transaction history.
- **Main** — Demonstrates the system: creates accounts, performs deposits/withdrawals, and shows polymorphism by looping through a mixed list of accounts.

## OOP Concepts Demonstrated

### Abstraction
`Account` is declared as an `abstract class` and cannot be instantiated directly.
It defines abstract methods (`withdraw()`, `calculateInterest()`, `getAccountType()`)
that describe *what* every account must be able to do, without specifying *how*,
leaving each subclass to provide its own implementation.

### Inheritance
`SavingsAccount` and `CurrentAccount` both `extend Account`, inheriting shared fields
(`balance`, `transactions`, etc.) and shared behavior (`deposit()`, `displayAccountInfo()`)
rather than duplicating this logic in each subclass. Their constructors use `super(...)`
to delegate setup of inherited fields to the parent class.

### Encapsulation
All fields in `Account`, `SavingsAccount`, and `CurrentAccount` are declared `private`
or `protected`, meaning they cannot be accessed directly from outside the class hierarchy.
All interaction happens through controlled methods (`deposit()`, `withdraw()`, `getBalance()`),
which validate input before changing an account's state.

### Polymorphism
In `Main`, a single `ArrayList<Account>` holds both `SavingsAccount` and `CurrentAccount`
objects together. Looping through this list and calling `calculateInterest()` on each
element automatically runs the correct subclass-specific version (interest calculation
for savings accounts, a fixed value for current accounts) without any type-checking
(`if`/`instanceof`) logic — Java resolves the correct method at runtime based on the
object's actual type.

## How to Run

1. Clone this repository
2. Navigate to the `src` folder
3. Compile: `javac *.java`
4. Run: `java Main`