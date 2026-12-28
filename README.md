# dcit201-assignment1-java-22433093
DCIT 201 Assignment 1 -- Java Object-Oriented Programming
# DCIT 201 Assignment 1 — Java Object-Oriented Programming

**Student Name:** Yasmin Jaafar  
**Student ID:** 22433093  
**Course:** DCIT 201  
**Repository:** https://github.com/Yjaafar-code/dcit201-assignment1-java-22433093

## Project Overview

This project contains four Java programming questions demonstrating the fundamental concepts of Object-Oriented Programming (OOP):

1. Encapsulation — Mobile Money Wallet
2. Inheritance — Transport Fare System
3. Polymorphism — Employee Payroll System
4. Abstraction — Notification Service

## Project Structure

```text
dcit201-assignment1-java-22433093/
│
├── q1-encapsulation/
├── q2-inheritance/
├── q3-polymorphism/
├── q4-abstraction/
├── README.md
└── .gitignore
```

## Question 1: Encapsulation — Mobile Money Wallet

This question implements a Mobile Money Wallet using encapsulation.

The `MoMoWallet` class protects its data using private fields, including the owner's name, phone number, PIN, balance, withdrawn amount and transaction count.

**Main concepts demonstrated:**
- Private fields and public getter methods.
- Constructors and data validation.
- Deposit, withdrawal and transfer operations.
- PIN verification and changing PINs.
- Daily withdrawal limits.
- Exception handling using `IllegalArgumentException`.

**Why are `setBalance()` and `getPin()` not provided?**

A public balance setter could allow unauthorized changes to the wallet balance. A PIN getter could expose confidential security information. Keeping these fields private protects the wallet.

## Question 2: Inheritance — Transport Fare System

This question implements a transport fare system using inheritance.

The parent class `Vehicle` contains common vehicle information and fare calculation methods. The subclasses are `Trotro`, `Taxi`, `IntercityBus` and `VipBus`.

**Main concepts demonstrated:**
- Inheritance using `extends`.
- Constructors using `super()`.
- Method overriding using `@Override`.
- Protected and private access modifiers.
- Final methods and constants.
- Reusing parent-class methods.

**Why can't `getRegistrationNumber()` be overridden?**

The method is declared `final` in the parent class. Java does not allow subclasses to override final methods.

## Question 3: Polymorphism — Employee Payroll System

This question implements an employee payroll system using polymorphism.

The parent class `Employee` is extended by `HourlyEmployee`, `CommissionEmployee` and `Intern`.

**Main concepts demonstrated:**
- Method overriding.
- Method overloading.
- Runtime polymorphism.
- Pattern matching with `instanceof`.
- Processing different employee types through an `Employee[]` array.

**Compile-time vs runtime polymorphism**

Compile-time polymorphism occurs through method overloading, where methods have the same name but different parameters.

Runtime polymorphism occurs through method overriding, where a subclass provides its own implementation of a parent-class method.

When different employee objects are stored in an `Employee[]` array, Java calls the appropriate overridden methods for each object's actual type. This is why each employee displays the correct role and pay.

## Question 4: Abstraction — Notification Service

This question implements a notification service using abstraction and interfaces.

The abstract class `Notification` provides common notification information and methods. The subclasses are `SmsNotification`, `EmailNotification` and `PushNotification`.

The `Schedulable` interface defines the scheduling behaviour.

**Main concepts demonstrated:**
- Abstract classes and methods.
- Interfaces using `implements`.
- Method overriding.
- Final methods.
- Recipient validation.
- Notification cost calculation.
- Scheduling valid notifications.

Abstract Class Instantiation Test

The Notification class is abstract, so attempting to create an object directly using new Notification(...) produces a compilation error. This demonstrates that abstract classes cannot be instantiated directly. Objects must be created from concrete subclasses.

**Why is Notification abstract?**

The `Notification` class provides common features for all notification types but should not be instantiated directly. Each notification type provides its own implementation of the abstract methods.

**Why is Schedulable an interface?**

An interface defines a behaviour that different classes can implement. SMS and Email notifications can be scheduled, while Push notifications do not implement this interface.

## How to Compile and Run

Java JDK must be installed before running the programs.

Open a terminal in the relevant question folder and compile the files using:

```bash
javac *.java
```

Run each test program using:

| Question | Run command |
|---|---|
| Q1 — Encapsulation | `java WalletTest` |
| Q2 — Inheritance | `java VehicleTest` |
| Q3 — Polymorphism | `java PayrollTest` |
| Q4 — Abstraction | `java NotificationTest` |

Each question is stored in a separate folder and should be compiled independently.

## AI Usage Disclosure

ChatGPT was used as a learning and debugging support tool to explain Java and Object-Oriented Programming concepts, clarify compiler errors and review code for mistakes and used for explaining and writing README.md file.

The code was written and tested by the student.

## Repository Link

https://github.com/Yjaafar-code/dcit201-assignment1-java-22433093
