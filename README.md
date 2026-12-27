# DCIT 201 Assignment 1: Object-Oriented Programming Principles in Java

* **Full name:** [FULL_NAME]
* **Student ID:** [STUDENT_ID]
* **Repository:** https://github.com/boat019955/dcit201-assignment1-java-[STUDENT_ID]

## Contents

| Folder | Principle | Test program |
| --- | --- | --- |
| `q1-encapsulation` | Encapsulation: mobile money wallet | `WalletTest` |
| `q2-inheritance` | Inheritance: transport fares | `VehicleTest` |
| `q3-polymorphism` | Polymorphism: staff payroll | `PayrollTest` |
| `q4-abstraction` | Abstraction: notification service | `NotificationTest` |

## How to run

You need JDK 16 or newer, because Questions 3 and 4 use pattern matching with `instanceof`. The programs were tested on JDK 21. Start each block from the top level of the repository.

Question 1:

```
cd q1-encapsulation
javac *.java
java WalletTest
```

Question 2:

```
cd q2-inheritance
javac *.java
java VehicleTest
```

Question 3:

```
cd q3-polymorphism
javac *.java
java PayrollTest
```

Question 4:

```
cd q4-abstraction
javac *.java
java NotificationTest
```

## Question 1: Encapsulation

### Output

```
--- Deposits ---
Deposit 8000 (expect true): true
Deposit -50 (expect false): false
Deposit 0 (expect false): false
--- Withdrawals ---
Withdraw 500, wrong PIN (expect false): false
Withdraw 500, correct PIN (expect true): true
Withdraw 0 (expect false): false
--- Transfers ---
Ama sends Kofi 1000 (expect true): true
Transfer to null (expect false): false
Transfer to same wallet (expect false): false
--- More than the balance ---
Kofi has GHS 1000.0
Kofi withdraws 1500 (expect false): false
--- Daily limit of GHS 5000.0 ---
Ama has GHS 6500.0 and has already used 1500 of her limit
Withdraw 4000 (expect false): false
Transfer 4000 (expect false): false
Withdraw 3500, exactly the limit (expect true): true
--- PIN change ---
Wrong old PIN (expect false): false
New PIN too short (expect false): false
Correct change (expect true): true
Withdraw 100 with old PIN (expect false): false
Withdraw 100 with new PIN (expect true): true
--- Invalid wallets ---
Bad phone number caught: Phone number must be 10 digits starting with 0
Bad PIN caught: PIN must be exactly 4 digits
--- Final wallets ---
Ama Mensah (024****567): GHS 3000.00, transactions: 4
Kofi Boateng (020****543): GHS 900.00, transactions: 2
```

### Why there is no setBalance() and no getPin()

A `setBalance()` method would let any code set the balance to any amount, without a deposit or withdrawal taking place. That would skip the PIN check, the amount check and the daily limit, and it would not be counted as a transaction. The balance should only change through `deposit()`, `withdraw()` and `transfer()`, because those methods check the rules first.

A `getPin()` method would let any code read the secret PIN and then use it to withdraw money. Other code never needs to see the PIN. It only needs to know whether a PIN is correct, and the wallet checks that itself.

### What could go wrong if balance were public

Any class could write `wallet.balance = 1000000;` or `wallet.balance = -500;`. The wallet could hold money that nobody deposited, or a negative amount, and `withdrawnToday` and `transactionCount` would no longer match what really happened. A mistake would also be hard to trace, because any line in the program could have caused it.

### Implementation notes

1. `transfer()` calls `withdraw()` first and only calls `deposit()` on the receiver if the withdrawal worked. All the withdrawal rules are reused, so transfers count towards the daily limit automatically.
2. A transfer adds one transaction to the sender and one to the receiver.
3. `phoneNumber` is `final`, so it cannot change after the wallet is created.
4. The brief does not ask for a way to start a new day, so `withdrawnToday` is never reset.

## Question 2: Inheritance

### Output

```
Fares for a 20.0 km trip
Reg: GR-1234-24 | Capacity: 15
   Fare: GHS 35.00
Reg: GT-2210-22 | Capacity: 15 | Route: Madina to Accra Central
   Fare: GHS 19.00
Reg: GW-4551-23 | Capacity: 4 | A/C: Yes
   Fare: GHS 48.00
Reg: GN-7782-21 | Capacity: 4 | A/C: No
   Fare: GHS 40.00
Reg: AS-3098-20 | Capacity: 50 | Company: Adom Express
   Fare: GHS 70.00
Reg: GE-6644-25 | Capacity: 30 | Company: Royal Coaches | Wi-Fi: Yes
   Fare: GHS 105.00
--- Getters ---
Registration number: GR-1234-24
Taxi capacity (expect 4): 4
Bus company: Savannah Lines
```

### Class hierarchy

```
Vehicle
 |
 +-- Trotro
 |
 +-- Taxi
 |
 +-- IntercityBus
      |
      +-- VipBus
```

### Trying to override getRegistrationNumber() in Taxi

I temporarily added this method to `Taxi`:

```java
@Override
public String getRegistrationNumber() {
    return "TAXI";
}
```

The compiler gave this error:

```
Taxi.java:32: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() {
                  ^
  overridden method is final
1 error
```

`getRegistrationNumber()` is declared `final` in `Vehicle`. A `final` method is inherited by subclasses but cannot be overridden, so the compiler rejects the new version. This makes sure every vehicle always reports its real registration number. I removed the method afterwards so the code compiles.

### Implementation notes

1. `Taxi` and `VipBus` call `super.calculateFare(km)` and adjust the result. If the normal fare formula changes, they pick up the change.
2. `IntercityBus` does not override `calculateFare()`, so it uses the version inherited from `Vehicle`.
3. `registrationNumber` and `capacity` are private in `Vehicle`, so the subclasses get them through `super.getDetails()`.

## Question 3: Polymorphism

### Output

```
--- Staff ---
S001 | Abena Osei | Salaried | GHS 4500.00
H001 | Kwame Asante | Hourly | GHS 3500.00
C001 | Efua Quaye | Commission | GHS 3500.00
I001 | Yaw Darko | Intern | GHS 1200.00
--- Total payroll ---
Total: GHS 12700.00
--- Bonus for Abena Osei ---
Default 10%: GHS 450.00
Chosen 15%: GHS 675.00
--- Descriptions ---
Abena Osei is on a fixed amount
Kwame Asante worked 170.0 hours
Efua Quaye sold GHS 30000.00
Yaw Darko is on a fixed amount
--- Overtime check at GHS 20 per hour ---
160 hours (expect 3200.00): 3200.00
161 hours (expect 3230.00): 3230.00
```

### Compile-time and run-time polymorphism

**Compile-time polymorphism** is shown by the two overloaded methods `calculateBonus(Employee e)` and `calculateBonus(Employee e, double percent)` in `Payroll`. The compiler chooses between them by looking at the arguments in the call.

**Run-time polymorphism** is shown by the overridden methods `calculatePay()` and `getRole()`. In `totalPayroll()`, the call `e.calculatePay()` runs a different version depending on the actual object. The same happens inside `toString()`, which calls `getRole()` and `calculatePay()`.

### Why each employee prints the correct role

The array type `Employee[]` only says that every element is some kind of `Employee`. The objects themselves are still `HourlyEmployee`, `CommissionEmployee` and `Intern` objects. When `toString()` calls `getRole()`, Java looks at the actual object at run time and uses that class's version. This is called dynamic method dispatch. It would not work if `toString()` printed a fixed value or a field from `Employee`.

### Implementation notes

1. `HourlyEmployee` passes 0 to `super` as the monthly salary, because its pay comes only from hours and rate.
2. The commission rate is a fraction, so 0.05 means 5%. The bonus percent is a whole percentage, so 15 means 15%.
3. The one-argument `calculateBonus()` calls the two-argument version with 10, so the formula is written once.

## Question 4: Abstraction

### Output

```
Long SMS length: 200 characters
--- Send all ---
SMS to 0241234567: Lecture moved to 2 pm (GHS 0.05)
SMS to 0209876543: Exams begin Monday. Exams begi... (GHS 0.10)
FAILED: invalid SMS recipient 12345
Email to ama@st.ug.edu.gh: Your course registration close... (GHS 0.00)
FAILED: invalid Email recipient ama.at.ug
Push to tok_abc12345: Results are out (GHS 0.00)
FAILED: invalid Push recipient tok_1
--- Total cost ---
Total (expect 0.05 + 0.10 = 0.15): GHS 0.15
--- Schedule all ---
SMS to 0241234567 scheduled for 2027-01-15 08:00
SMS to 0209876543 scheduled for 2027-01-15 08:00
Email to ama@st.ug.edu.gh scheduled for 2027-01-15 08:00
```

### Trying to create a Notification directly

I temporarily added this line to `main`:

```java
Notification n = new Notification("0241234567", "Hello");
```

The compiler gave this error:

```
NotificationTest.java:8: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("0241234567", "Hello");
                         ^
1 error
```

`Notification` is abstract, which means it is incomplete. It has no code for `getChannel()`, `isValidRecipient()` and `getCost()`, so an object made from it would not know how to do those things. Java only allows objects of subclasses that provide all three methods, such as `SmsNotification`. I removed the line afterwards so the code compiles.

### Why Notification is an abstract class and Schedulable is an interface

`Notification` is an abstract class because all notifications share real data and code: the `recipient` and `message` fields, the constructor, the getters and the `send()` method. An SMS **is a** notification, so inheriting this shared code makes sense.

`Schedulable` is an interface because it only describes something a class **can do**. It has no fields and no shared code. Only some channels can be scheduled: SMS and email can, but push cannot. If `schedule()` were in `Notification`, push notifications would be forced to have it too. A Java class can extend only one class but can implement many interfaces, so `SmsNotification` can be a `Notification` and also be `Schedulable`.

### Implementation notes

1. `send()` is `final`, so every channel follows the same steps. Only the three abstract methods differ.
2. `NotificationService` keeps a `List<Notification>` and never mentions SMS, email or push. A new channel could be added without changing it.
3. `Math.ceil()` rounds the number of SMS parts up, so a 200 character message is charged as 2 parts.
