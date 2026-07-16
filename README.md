# UC1 – User Registration

## Objective

Implement the **User Registration** feature for the MyContacts App using Object-Oriented Programming principles and Design Patterns.

The user can register as either a **Free User** or a **Premium User** by providing their name, email, and password. The password is securely hashed before being stored.

---

# Features

* Register a new user
* Name validation
* Email validation using Regular Expressions
* Password hashing using SHA-256
* Support for Free User and Premium User
* Store registered users in memory using `ArrayList`

---

# OOP Concepts Used

## Encapsulation

The `User` class encapsulates user data using private fields.

```java
private String name;
private String email;
private String password;
```

Data is accessed through getter methods.

---

## Abstraction

`User` is declared as an abstract class because users cannot be created directly.

```java
public abstract class User
```

Only subclasses such as `FreeUser` and `PremiumUser` can be instantiated.

---

## Inheritance

`FreeUser` and `PremiumUser` inherit from the `User` class.

```
          User
         /    \
 FreeUser   PremiumUser
```

This promotes code reuse and specialization.

---

## Polymorphism

A parent reference stores child objects.

```java
User user = new PremiumUser(...);
```

The actual object created depends on the user type selected during registration.

---

# Design Patterns Used

## Builder Pattern

The Builder Pattern constructs the `User` object step by step.

```java
User user = new UserBuilder()
        .setName(name)
        .setEmail(email)
        .setPassword(password)
        .build(type);
```

### Benefits

* Improves readability
* Supports method chaining
* Avoids constructors with many parameters
* Allows optional fields to be added easily in the future

---

## Factory Pattern

The Factory Pattern creates the appropriate user object.

```java
User user = UserFactory.createUser(type, name, email, password);
```

Instead of creating objects directly using `new`, the factory decides whether to create a `FreeUser` or `PremiumUser`.

### Benefits

* Centralizes object creation
* Eliminates duplicate `if-else` logic
* Makes it easy to add new user types (e.g., `AdminUser`) by modifying only the factory

---

# Core Java Concepts Used

* Abstract Classes
* Inheritance
* Polymorphism
* ArrayList
* Scanner
* Regular Expressions
* Exception Handling
* Method Chaining
* MessageDigest (SHA-256)
* StringBuilder

---

# Password Security

Passwords are **not stored in plain text**.

Example:

```
Original Password

hello123
```

↓

SHA-256 Hash

```
872e4e50ce9990d8...
```

The hexadecimal hash is stored instead of the original password.

During login, the entered password is hashed again and compared with the stored hash.

---

# Project Structure

```
com.mycontacts.uc1
│
├── User.java
├── FreeUser.java
├── PremiumUser.java
├── UserBuilder.java
├── UserFactory.java
├── PasswordUtil.java
├── UserService.java
└── Main.java
```

---

# Program Flow

```
Start
   │
   ▼
Display Registration Menu
   │
   ▼
Read User Details
(Name, Email, Password)
   │
   ▼
Validate Input
   │
   ▼
Hash Password using SHA-256
   │
   ▼
Create User using Builder Pattern
   │
   ▼
Builder calls Factory
   │
   ▼
Factory creates
FreeUser or PremiumUser
   │
   ▼
Store User in ArrayList
   │
   ▼
Registration Successful
```

---

# Sample Output

```
===== MyContacts =====

1. Register User
2. View Users
3. Exit

Enter Name:
Ram

Enter Email:
ram@gmail.com

Enter Password:
hello123

1. Free User
2. Premium User

2

Registration Successful
```

---

# Learning Outcomes

After completing UC1, you will understand:

* Encapsulation
* Abstraction
* Inheritance
* Polymorphism
* Builder Pattern
* Factory Pattern
* Password Hashing using SHA-256
* Regular Expression Validation
* Object Creation using Design Patterns
* Method Chaining
* Secure Password Storage
