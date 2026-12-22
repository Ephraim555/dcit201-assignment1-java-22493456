# DCIT 201 Assignment 1 - Object-Oriented Programming in Java

**Name:** Ephraim Sowah-Ablorh
**Student ID:** 22493456
**Repository:** https://github.com/Ephraim555/dcit201-assignment1-java-22493456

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

The `final` keyword on the `getRegistrationNumber()` method in `Vehicle` means no subclass can override it, so the compiler rejects the version in `Taxi`. This keeps the registration number consistent for every vehicle type, since a subclass cannot return a different one.

---

# Question 3: Polymorphism (Staff Payroll)

## How to run

```
cd q3-polymorphism
javac *.java
java PayrollTest
```

## Output

```
Staff Name: Robert Mills
Staff ID: EMP001
Salary: 3000.00
Role: Salaried
10% Bonus for Robert Mills: GHS 300.00
Bonus of 20% for Robert Mills: GHS 600.00
Robert Mills is on a fixed amount

Staff Name: John Mensah
Staff ID: EMP002
Salary: 3500.00
Role: Hourly
10% Bonus for John Mensah: GHS 350.00
Bonus of 20% for John Mensah: GHS 700.00
John Mensah's Hours Worked: 170

Staff Name: Ama Serwaa
Staff ID: EMP003
Salary: 2000.00
Role: Commission
10% Bonus for Ama Serwaa: GHS 200.00
Bonus of 20% for Ama Serwaa: GHS 400.00
Ama Serwaa's Total Sales: 5000.00

Staff Name: Kwame Nkrumah
Staff ID: EMP004
Salary: 1200.00
Role: Intern
10% Bonus for Kwame Nkrumah: GHS 120.00
Bonus of 20% for Kwame Nkrumah: GHS 240.00
Kwame Nkrumah is on a fixed amount

Total Payroll: GHS 9700.00
```

## Compile-time and run-time polymorphism

**Compile-time polymorphism:**

Compile-time polymorphism occurs with overloaded methods. In my code, `Payroll` has two `calculateBonus()` methods: `calculateBonus(Employee e)` and `calculateBonus(Employee e, double percent)`. The compiler picks which one to call based on the number of arguments.

**Run-time polymorphism:**

Run-time polymorphism occurs with overridden methods. `calculatePay()` and `getRole()` are overridden in `HourlyEmployee`, `CommissionEmployee` and `Intern`. When `toString()` or `totalPayroll()` calls them through an `Employee` reference, Java decides which version to run while the program is running.

## Why each employee prints the correct role

Each employee prints the correct role as a result of run-time polymorphism. The array type is `Employee[]`, but each slot holds the actual object (`HourlyEmployee`, `Intern`, etc.). When `toString()` calls `getRole()`, Java uses the version from the object's real class, not from the array type, so each employee shows its own role.

---

# Question 4: Abstraction (Student Notification Service)

## How to run

```
cd q4-abstraction
javac *.java
java NotificationTest
```

## Output

```
Added SMS notification for 0201234567
Added Push notification for tok_1234567890
Added Email notification for user123example.com
Added Email notification for user123@example.com
Added SMS notification for 0241234567
--- Sending 5 notifications ---
Sent successfully!
Channel: SMS
Recipient: 0201234567
Message: Hello, this is a test SMS.
Cost: GHS 0.05

Sent successfully!
Channel: Push
Recipient: tok_1234567890
Message: Hello, this is a test push not...
Cost: GHS 0.00

Failed to send Email to user123example.com: invalid recipient

Sent successfully!
Channel: Email
Recipient: user123@example.com
Message: Hello, this is a test email no...
Cost: GHS 0.00

Sent successfully!
Channel: SMS
Recipient: 0241234567
Message: Dear student, this is a remind...
Cost: GHS 0.10

Total cost of valid notifications: GHS 0.15

--- Scheduling notifications for 2024-06-15 10:00:00 ---
SMS scheduled for 0201234567 at 2024-06-15 10:00:00
Skipped Push to tok_1234567890: invalid recipient or channel cannot be scheduled
Skipped Email to user123example.com: invalid recipient or channel cannot be scheduled
Email scheduled for user123@example.com at 2024-06-15 10:00:00
SMS scheduled for 0241234567 at 2024-06-15 10:00:00
```

## Trying new Notification(...) in main

Code added to `main`:

```java
Notification n = new Notification("0241234567", "Hello");
```

Compiler error:

```
NotificationTest.java:4: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("0241234567", "Hello");
                         ^
1 error
```

**Explanation:**

`Notification` is an abstract class and hence cannot be instantiated in Java. Its methods `getChannel()`, `isValidRecipient()` and `getCost()` have no body, so a plain `Notification` would not know how to send itself. Objects must be created from a subclass such as `SmsNotification`, which provides those methods.

## Why Notification is an abstract class and Schedulable is an interface

`Notification` is an abstract class because it holds data and code that every channel shares: the `recipient` and `message` fields, the constructor and `send()`. `Schedulable` is an interface because it only adds an optional ability, `schedule()`, that some channels have (SMS and Email) and others do not (Push). A class can extend only one class but implement many interfaces, so `SmsNotification` can be a `Notification` and also be `Schedulable`.

---

# AI Statement

I used Claude (an AI assistant) to explain the assignment instructions and Java concepts, and to point out bugs in my code, which I then fixed myself. I also used it to review and improve the wording of my README answers.



