# DCIT 201 Assignment 1

- **Name:** Brendan Agyeman Dapaah
- **Student ID:** 22446248
- **Repository:** https://github.com/BreadyOrNot2008/dcit201-assignment1-java-22446248

## Question 1: Encapsulation

### How to run

```
cd q1-encapsulation
javac *.java
java WalletTest
```

### Output

```
Valid deposit: true
Invalid deposit (-50): false
Wrong PIN withdraw: false
Valid withdraw (500): true
Transfer to Kwame (1000): true
Withdraw > balance: false
Break daily limit (4600): false
Transfer to null: false
Transfer to same wallet: false
Change PIN (wrong old): false
Change PIN (valid): true
Change PIN (invalid new): false
Caught invalid phone: Phone number must be 10 digits starting with 0.
Caught invalid PIN: PIN must be exactly 4 digits.
Ama Mensah (024****567): GHS 6500.00 | txns=3
Kwame Boateng (020****543): GHS 1000.00 | txns=1
```

### Answers

There is no `setBalance()` because the balance must only change through `deposit()`, `withdraw()` and `transfer()`, which check the rules first. There is no `getPin()` because nothing outside the class needs to read the PIN. The wallet compares it itself.

If `balance` were public, any code could set it to any value, including a negative one. That would skip the PIN, the daily limit and the transaction count.

## Question 2: Inheritance

### How to run

```
cd q2-inheritance
javac *.java
java VehicleTest
```

### Output

```
Reg: GR-1234-24 | Capacity: 15 | Route: Legon - Circle | 20km Fare: GHS 19.00
Reg: GW-4410-23 | Capacity: 4 | A/C: Yes | 20km Fare: GHS 42.00
Reg: GT-8821-22 | Capacity: 45 | Company: STC | 20km Fare: GHS 50.00
Reg: GE-9001-25 | Capacity: 32 | Company: VIP Jeoun | Wi-Fi: Yes | 20km Fare: GHS 82.50
```

### Answers

Class hierarchy:

```
Vehicle
    Trotro
    Taxi
    IntercityBus
        VipBus
```

Compiler error after trying to override `getRegistrationNumber()` in `Taxi`:

```
Taxi.java:22: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() {
                  ^
  overridden method is final
1 error
```

The method is declared `final` in `Vehicle`, so subclasses inherit it but cannot replace it.

## Question 3: Polymorphism

### How to run

```
cd q3-polymorphism
javac *.java
java PayrollTest
```

### Output

```
[STF-01] Dr. Mensah (Salaried) - GHS 4500.00
  -> Dr. Mensah is on a fixed amount.
[STF-02] Kojo (Hourly) - GHS 4562.50
  -> Kojo worked 175.0 hours.
[STF-03] Efua (Commission) - GHS 2500.00
  -> Efua made GHS 20000.00 in sales.
[INT-01] Yaw (Intern) - GHS 1200.00
  -> Yaw is on a fixed amount.
Total Payroll: GHS 12762.50
Kojo 10% bonus: GHS 456.25
Kojo 15% bonus: GHS 684.38
```

### Answers

Compile-time polymorphism is shown by the two overloaded `calculateBonus()` methods in `Payroll`. The compiler picks one from the arguments given.

Run-time polymorphism is shown by the overridden `calculatePay()` and `getRole()` methods, which are called from `toString()` and `totalPayroll()`.

Each employee prints the correct role because Java chooses the overridden method from the actual object's class while the program runs, not from the array type. `Employee[]` only decides which methods can be called.

## Question 4: Abstraction

### How to run

```
cd q4-abstraction
javac *.java
java NotificationTest
```

### Output

```
[SMS] To 0241112233: "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAA..." (GHS 0.10)
[SMS] Failed: invalid recipient (12345)
[EMAIL] To student@ug.edu.gh: "Registration opens Monday." (GHS 0.00)
[PUSH] To tok_device_998877: "New DCIT 201 slides posted." (GHS 0.00)
Total Cost: GHS 0.10
SMS scheduled for 2026-12-28 08:00 to 0241112233
Email scheduled for 2026-12-28 08:00 to student@ug.edu.gh
```

### Answers

Compiler error after writing `Notification n = new Notification("x", "y");` in `main`:

```
NotificationTest.java:7: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("x", "y");
                         ^
1 error
```

`Notification` is abstract and has methods with no body, so only its concrete subclasses can be created.

It is an abstract class because all notifications share fields, a constructor, getters and the `send()` method. `Schedulable` is an interface because it only describes an ability that some notifications have. SMS and email implement it, but push does not.


No AI was used in this work.