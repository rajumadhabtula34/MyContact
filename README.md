# UC12 – Apply Tags to Contacts

## Objective

Implement the **Apply Tags to Contacts** feature using the **Chain of Responsibility Pattern**.

This use case allows users to assign tags (such as **Work**, **Family**, or **Friends**) to contacts. Before a tag is applied, the request passes through a chain of handlers that validate the contact and the tag, ensuring that only valid requests are processed.

---

# Features

* Apply tags to contacts
* Validate contact before applying a tag
* Validate tag before applying
* Modular request processing using handlers
* Reusable validation logic

---

# OOP Concepts Used

## Abstraction

The abstract `Handler` class defines a common contract for all request handlers.

```java
public abstract class Handler {

    protected Handler next;

    public void setNext(Handler next) {
        this.next = next;
    }

    public abstract void handle(Contact contact, Tag tag);
}
```

---

## Inheritance

Each handler extends the `Handler` class.

Examples:

* `ContactValidationHandler`
* `TagValidationHandler`
* `ApplyTagHandler`

---

## Polymorphism

All handlers are executed through the common `Handler` reference.

```java
Handler handler = new ContactValidationHandler();
```

The application can process different handlers without knowing their implementation.

---

## Encapsulation

Each handler is responsible for only one task:

* Contact validation
* Tag validation
* Applying the tag

This follows the **Single Responsibility Principle (SRP)**.

---

# Design Pattern Used

## Chain of Responsibility Pattern

The request is passed through a sequence of handlers.

```text
ContactTagService
        │
        ▼
ContactValidationHandler
        │
        ▼
TagValidationHandler
        │
        ▼
ApplyTagHandler
```

Each handler decides whether to:

* Process the request
* Pass it to the next handler
* Stop the chain if validation fails

---

# Benefits of Chain of Responsibility

* Separates validation logic into independent classes
* Easy to add new handlers
* Reduces coupling between components
* Follows the Open/Closed Principle
* Improves code maintainability

---

# Core Java Concepts Used

* Abstract Classes
* Inheritance
* Polymorphism
* Object Composition
* Method Overriding

---

# Project Structure

```text
com.mycontacts.uc12
│
├── Handler.java
├── ContactValidationHandler.java
├── TagValidationHandler.java
├── ApplyTagHandler.java
├── ContactTagService.java
└── Main.java
```

---

# Program Flow

```text
Start
   │
   ▼
Create Contact
   │
   ▼
Get/Create Tag
   │
   ▼
ContactTagService
   │
   ▼
ContactValidationHandler
   │
   ▼
TagValidationHandler
   │
   ▼
ApplyTagHandler
   │
   ▼
Tag Applied Successfully
   │
   ▼
Display Contact Tags
```

---

# Sample Output

```text
New Tag Created : Work

Tag Applied Successfully.

Applied Tags

[Work]
```

---

# Learning Outcomes

After completing UC12, you will understand:

* Chain of Responsibility Pattern
* Request processing using handlers
* Validation pipeline design
* Abstract classes and inheritance
* Runtime polymorphism
* Separation of responsibilities
* Extensible application architecture
