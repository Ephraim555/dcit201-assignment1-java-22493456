# DCIT 201 Assignment 1 - Object-Oriented Programming in Java

**Name:** Ephraim Sowah-Ablorh
**Student ID:** 22493456
**Repository:** https://github.com/Ephraim555/Dcit201-assignment1-java-22493456

---

# Question 1: Encapsulation (Mobile Money Wallet)

## How to run

```
cd q1-encapsulation
javac *.java
java WalletTest
```

## Output

```
Wallet created for John Mensah (024****641)
Wallet created for Gabriella (053****123)

Deposit Tests
Deposited GHS 8000.00 into John Mensah's wallet. New balance: GHS 8000.00
Deposit failed for Gabriella: amount must be greater than 0 (got -60.00)

Withdrawal Tests
Withdrawal failed for John Mensah: incorrect PIN
Withdrew GHS 30.00 from John Mensah's wallet. New balance: GHS 7970.00
Withdrawal of GHS 700.00 failed for Gabriella: amount must be greater than 0 and not more than the balance (GHS 0.00)
Withdrawal of GHS 6000.00 failed for John Mensah: would exceed daily limit (GHS 5000.0)

Transfer Test
Withdrew GHS 500.00 from John Mensah's wallet. New balance: GHS 7470.00
Deposited GHS 500.00 into Gabriella's wallet. New balance: GHS 500.00
Transferred GHS 500.00 from John Mensah to Gabriella
Pin Change Test
PIN changed successfully for Gabriella

Wrong Phone Number Test
Invalid Phone Number entered: Phone number must be exactly ten digits.

Wallets
John Mensah (024****641): GHS 7470.00
Gabriella (053****123): GHS 500.00
```

## Why there is no setBalance() and no getPin()
A user's balance should only change through transactions: `deposit()`, `withdraw()` and `transfer()`, which check the rules first. If there were a `setBalance()`, any code could skip those checks and set the balance to any amount, for example adding money that was never deposited.

There is no `getPin()` because the PIN should never leave the class. The wallet only compares the PIN inside its own methods. A `getPin()` would open a door for unauthorised access, letting anyone read the PIN and use it to withdraw or transfer money.

## What could go wrong if balance were public

Any other class could change the balance directly (e.g. `wallet.balance = -500;`), skipping the checks in `deposit()` and `withdraw()`. The balance could become negative or be increased without a real deposit, and the transaction count and daily limit would no longer be accurate.

---

# Question 2: Inheritance (Transport Fares)

## How to run

```
cd q2-inheritance
javac *.java
java VehicleTest
```

## Output

```
Reg: GH-123-45 | Capacity: 30 | Route: Accra-Kumasi
Fare for 20 km: 26.00
Reg: GH-678-90 | Capacity: 4 | Is airconditioned: true
Fare for 20 km: 54.00
Reg: GH-111-22 | Capacity: 50 | Company: Express
Fare for 20 km: 50.00
Reg: GH-333-44 | Capacity: 60 | Company: Premium | Has Wifi: true
Fare for 20 km: 82.50
```

## Class hierarchy

```
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus
```

## Overriding getRegistrationNumber() in Taxi

Code added to `Taxi`:

```java
@Override
public String getRegistrationNumber(){
    return "TAXI-" + super.getRegistrationNumber();
}
```

Compiler error:

```
Taxi.java:18: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber(){
                  ^
  overridden method is final
1 error
```

**Explanation:**

<!-- Write your explanation here -->
