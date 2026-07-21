# UC2 – User Authentication

## Objective

Implement secure user authentication for the MyContacts App.

A registered user can log in using their **email** and **password**. The entered password is hashed using **SHA-256** and compared with the stored hashed password. If both hashes match, the user is successfully authenticated and a session is created.

---

# Features

* User Login
* Email-based Authentication
* Password Verification
* SHA-256 Password Hashing
* Session Management
* Authentication Status

---

# OOP Concepts Used

## Abstraction

Authentication is defined through an interface.

```java
public interface Authentication {
    boolean login(String email, String password);
}
```

The interface hides the implementation details of the authentication process.

---

## Polymorphism

The interface reference stores different authentication implementations.

```java
Authentication auth = new BasicAuthentication();
```

In the future, additional authentication methods such as OAuth or Social Login can be introduced without changing the client code.

---

## Encapsulation

User credentials and session information are encapsulated inside their respective classes.

Private fields prevent direct modification and improve security.

---

# Design Patterns Used

## Strategy Pattern

Different authentication mechanisms are implemented through the `Authentication` interface.

Example:

```text
Authentication
      ▲
      │
------------------------
│                      │
BasicAuthentication   OAuthAuthentication
```

The client interacts only with the `Authentication` interface, making the authentication algorithm interchangeable.

### Benefits

* Loose coupling
* Easy to add new authentication methods
* Follows the Open/Closed Principle

---

## Singleton Pattern

The `SessionManager` is implemented as a Singleton.

```java
SessionManager session = SessionManager.getInstance();
```

Only one session manager object exists throughout the application.

### Responsibilities

* Store the currently logged-in user
* Maintain login status
* Perform logout operations

### Benefits

* Ensures a single session across the application
* Prevents multiple session objects
* Provides global access to the current session

---

# Core Java Concepts Used

* Interface
* Polymorphism
* Optional
* ArrayList
* Exception Handling
* MessageDigest (SHA-256)
* Singleton Pattern
* Strategy Pattern

---

# Authentication Flow

```text
User enters Email
        │
        ▼
User enters Password
        │
        ▼
Hash Password using SHA-256
        │
        ▼
Search User by Email
        │
        ▼
Compare Stored Hash
        │
        ▼
Authentication Successful?
        │
    ┌───┴───────────┐
    │               │
   Yes             No
    │               │
    ▼               ▼
Create Session   Login Failed
```

---

# Password Verification

The password entered during login is **never compared directly**.

Instead:

1. Read the entered password.
2. Generate its SHA-256 hash.
3. Compare the generated hash with the stored hash.

```java
String enteredHash = PasswordUtil.hashPassword(password);

if(storedHash.equals(enteredHash)){
    // Login Successful
}
```

This ensures that the original password is never stored or exposed.

---

# Session Management

After successful authentication:

```text
Current User
      │
      ▼
SessionManager
      │
      ▼
Logged In
```

When the user logs out:

```text
SessionManager
      │
      ▼
Current User = null
```

---

# Project Structure

```text
com.mycontacts.uc2
│
├── Authentication.java
├── BasicAuthentication.java
├── SessionManager.java
├── LoginService.java
├── UserRepository.java
└── Main.java
```

---

# Program Flow

```text
Start
   │
   ▼
Enter Email
   │
   ▼
Enter Password
   │
   ▼
Generate SHA-256 Hash
   │
   ▼
Find User by Email
   │
   ▼
Compare Password Hash
   │
   ▼
Authentication Strategy
   │
   ▼
Create Session
   │
   ▼
Display Login Status
```

---

# Sample Output

```text
===== User Login =====

Enter Email:
ram@gmail.com

Enter Password:
hello123

Login Successful

Welcome Ram
```

Invalid credentials:

```text
===== User Login =====

Enter Email:
ram@gmail.com

Enter Password:
wrong123

Invalid Email or Password
```

---

# Learning Outcomes

After completing UC2, you will understand:

* Authentication Workflow
* Strategy Pattern
* Singleton Pattern
* Interface-based Design
* Password Hash Verification
* Session Management
* Secure Login Process
* Object-Oriented Authentication Design
* Separation of Authentication Logic from Client Code
