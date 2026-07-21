# UC4 – Create Contact

## Objective

Implement the **Create Contact** feature for the MyContacts App.

A logged-in user can create contacts by providing details such as name, phone number, email, and contact type. Depending on the selected type, the application creates either a **Person** or an **Organization** contact. Contact creation is implemented using the **Builder Pattern** and **Factory Pattern** to promote flexibility and maintainability.

---

# Features

* Create a new contact
* Support Person contacts
* Support Organization contacts
* Builder-based object creation
* Factory-based contact instantiation
* Store contacts using `ArrayList`

---

# OOP Concepts Used

## Encapsulation

The `Contact` class encapsulates contact information.

```java
private String name;
private String phone;
private String email;
```

Access is provided through getters and setters.

---

## Abstraction

`Contact` is declared as an abstract class because a generic contact should not be instantiated directly.

```java
public abstract class Contact
```

Only subclasses such as `Person` and `Organization` are created.

---

## Inheritance

`Person` and `Organization` inherit from the `Contact` class.

```text
            Contact
           /       \
      Person   Organization
```

This avoids duplicate code and allows specialization.

---

## Polymorphism

A parent reference stores child objects.

```java
Contact contact = ContactFactory.createContact(...);
```

The application works with the `Contact` type regardless of the concrete implementation.

---

# Design Patterns Used

## Builder Pattern

The Builder Pattern constructs a contact object step by step.

```java
Contact contact = new ContactBuilder()
        .setName(name)
        .setPhone(phone)
        .setEmail(email)
        .build(type);
```

### Benefits

* Improves readability
* Supports optional fields
* Eliminates large constructors
* Enables method chaining

---

## Factory Pattern

The Factory Pattern decides which contact object to create.

```java
Contact contact =
    ContactFactory.createContact(
        type,
        name,
        phone,
        email);
```

The client code does not directly instantiate `Person` or `Organization`.

### Benefits

* Centralizes object creation
* Eliminates duplicate object creation logic
* Makes it easy to add new contact types in the future

---

# Core Java Concepts Used

* Abstract Classes
* Inheritance
* Polymorphism
* ArrayList
* Scanner
* Method Chaining
* Builder Pattern
* Factory Pattern

---

# Project Structure

```text
uc4_create_contact/
│
├── Contact.java
├── Person.java
├── Organization.java
├── ContactBuilder.java
├── ContactFactory.java
├── ContactService.java
└── Main.java
```

---

# Program Flow

```text
Start
   │
   ▼
Read Contact Details
(Name, Phone, Email)
   │
   ▼
Choose Contact Type
(Person / Organization)
   │
   ▼
Builder Creates Contact
   │
   ▼
Builder Calls Factory
   │
   ▼
Factory Creates
Person / Organization
   │
   ▼
Store Contact in ArrayList
   │
   ▼
Display Success Message
```

---

# Sample Output

```text
===== Create Contact =====

Enter Name:
John

Enter Phone:
9876543210

Enter Email:
john@gmail.com

1. Person
2. Organization

1

Contact Created Successfully.
```

---

# Learning Outcomes

After completing UC4, you will understand:

* Contact creation workflow
* Encapsulation
* Abstraction
* Inheritance
* Polymorphism
* Builder Pattern
* Factory Pattern
* Method Chaining
* Centralized object creation
* Managing collections using ArrayList
