# 🥤 Vending Machine --- README

## 📌 Overview

This project is a Low-Level Design (LLD) exercise for a simplified
Vending Machine, implemented using Java.

The primary goal is to demonstrate sound **Object-Oriented Design
(OOD)** through a clear design that models product organization, product
selection, cash insertion, payment validation, product dispensing,
change handling, and administrative product management.

The project focuses on the core business rules and object-oriented
design of a vending machine rather than implementing a complete
commercial vending platform.

The designed system models workflows including:

- Product organization across multiple racks
- Product selection using a rack number
- Cash insertion and inserted-amount calculation
- Payment validation against the selected product's price
- Product dispensing after sufficient payment
- Returning change when the inserted amount exceeds the product price
- Refunding the inserted amount when payment is insufficient
- Administrative product addition and removal
- Machine state management using the State design pattern

The project emphasizes:

- Object-Oriented Design (OOD)
- Requirements Analysis
- Responsibility Assignment
- UML Modeling
- State Design Pattern
- Separation of Concerns
- Queue-based product management
- Practical engineering decision-making
- Avoiding unnecessary complexity
- Implementation by Java

---

## 📄 Requirements and Assumptions

The functional requirements and design assumptions are documented in:

- 👉 [`Requirements.md`](requirements.md)
- 👉 [`Assumptions.md`](assumptions.md)

These documents define the expected system behavior, business rules, and
the boundaries of the current design.

---

## 🎯 Key Design Goals

- Model the main vending machine workflows clearly.
- Apply object-oriented design principles.
- Assign each responsibility to an appropriate component.
- Encapsulate state-specific behavior.
- Represent rack product ordering explicitly.
- Keep the design maintainable and understandable.
- Make business rules and design assumptions explicit.
- Avoid unnecessary abstractions and overengineering.
- Keep the project focused on vending machine operations rather than a
  complete retail or payment platform.

---

## 🏢 System Components

The design centers on the following domain concepts and
responsibilities, as represented in the UML class diagram.

### Core Domain Concepts

- **`VendingMachine`** --- Represents the vending machine context. It
  maintains the racks, inserted money, selected product, selected
  rack, and current machine state. It exposes operations for product
  selection, cash insertion, dispensing, refunds, and product
  administration.
- **`Product`** --- Represents a product available in the machine,
  including its identifier, name, and price.
- **`Rack`** --- Represents a product rack. It maintains its products
  in a `Queue<Product>` and exposes queue operations such as peeking
  at, adding, and removing a product.
- **`Actor`** --- Represents an actor interacting with the system. It
  contains an actor identifier, name, and role.
- **`ActorRole`** --- Defines the supported actor roles: `USER` and
  `ADMIN`.

### State Management

- **`MachineState`** --- Defines the operations supported by a vending
  machine state, including product selection, money insertion, and
  product dispensing.
- **`IdleState`** --- Represents the state in which no money has been
  inserted.
- **`MoneyInsertedState`** --- Represents the state after a product
  has been selected and the machine is processing payment.
- **`DispenseState`** --- Represents the state responsible for
  completing product dispensing.

The `VendingMachine` delegates state-dependent operations to its current
`MachineState`. This keeps behavior associated with each state in its
corresponding state class.

---

## ⚙️ Key Engineering Decisions

### ✔ Actor Representation Using Roles

**Decision:** Represent both User and Admin using a single `Actor` class
with an `ActorRole` attribute, rather than creating separate `User` and
`Admin` subclasses that inherit from `Actor`.

The `ActorRole` enumeration contains:

- `USER`
- `ADMIN`

**Reasoning:**

- User and Admin share the same basic actor attributes.
- Their distinction in this design is their role within the system.
- Using an enum avoids introducing inheritance that is not needed for
  the current requirements.
- It keeps actor representation simple and makes role identification
  explicit.

### ✔ State Design Pattern

**Decision:** Use the **State Design Pattern** to manage the vending
machine's states.

The design defines three concrete states:

- `IdleState` (the no-money-inserted state)
- `MoneyInsertedState`
- `DispenseState`

**Reasoning:**

- Each state encapsulates the behavior associated with that state.
- The vending machine delegates state-dependent operations to its
  current state.
- State transitions are explicit.
- This avoids placing all state-specific behavior and conditional
  logic inside the `VendingMachine` class.

### ✔ Rack Representation Using FIFO Queues

**Decision:** Represent each rack as a FIFO queue (`Queue<Product>`).

Each rack contains products of the same type. The user retrieves the
product at the front, while the Admin adds new products to the rear.

**Reasoning:**

- FIFO (First-In, First-Out) matches the required product retrieval
  order.
- Users can only retrieve the product at the front of the rack.
- The Admin adds products at the rear.
- A queue naturally supports these operations.
- The data structure reflects the business rules without requiring
  additional product-position management.

### ✔ Fixed Number of Racks

**Decision:** The vending machine contains exactly **10 racks**.

**Reasoning:**

- The number of racks is fixed by the project assumptions.
- Dynamic rack creation and deletion are outside the current
  requirements.
- A fixed collection is sufficient for the modeled system.

---

## 🔄 Main System Workflows

### User Purchase

The purchase workflow is modeled as follows:

1.  The user selects a product by specifying a rack number.
2.  The machine delegates the selection operation to its current state.
3.  The selected product is identified from the front of the
    corresponding rack.
4.  The machine transitions to `MoneyInsertedState`.
5.  The user inserts cash.
6.  The machine calculates the inserted amount and compares it with the
    selected product's price.
7.  If the inserted amount is insufficient, the machine refunds the
    inserted amount, displays an error message, and resets.
8.  If the inserted amount is sufficient, the product price is deducted
    from the inserted amount.
9.  Any remaining balance is returned to the user as change.
10. The machine transitions to `DispenseState`, dispenses the product,
    and resets to its initial state.

### Admin Product Management

The Admin can manage products by:

- Adding a product to a rack.
- Removing a product from a rack.

According to the design assumptions, new products are added to the rear
of the rack. Product retrieval takes place from the front.

---

## 🧱 UML Diagrams

The following diagrams describe the system from different perspectives.

### Use Case Diagram

Shows the interactions between the User, Admin, and the Vending Machine
System.

![Vending Machine Use Case
Diagram](diagrams/Vending%20Machine%20Usecase%20Diagram.drawio.png)

### Class Diagram

Shows the main classes, their attributes and operations, and the
relationships between the vending machine, racks, products, actors, and
machine states.

![Vending Machine Class
Diagram](diagrams/Vending%20Machine%20Class%20Diagram.drawio.png)

### State Machine Diagram

Shows the vending machine's states and the events that trigger
transitions between them.

![Vending Machine State Machine
Diagram](diagrams/Vending%20Machine%20StateMachine%20Diagram.drawio.png)

### Sequence Diagram

Illustrates the interaction between the vending machine and its state
objects during product selection, cash insertion, payment validation,
refund or change handling, dispensing, and reset.

![Vending Machine Sequence
Diagram](diagrams/Vending%20Machine%20Sequance%20Diagram.drawio.png)

---

## 🚧 Scope and Simplifications

This project is an educational LLD design, not a production-ready
vending machine platform.

The current design is based on the following assumptions:

- The machine contains exactly 10 racks.
- Each rack contains products of one product type only.
- Each rack is modeled as a FIFO queue.
- Users can retrieve only the product at the front of a rack.
- Admins can add products only to the rear of a rack.
- Users select products by specifying a rack number.

The project does not define additional behavior for scenarios that are
not covered by the requirements and assumptions. Such behavior should be
clarified before extending the design.

---

## 🚀 Summary

The Vending Machine project is an exercise in designing a clear,
maintainable object-oriented system around a small set of realistic
business rules.

It focuses on:

- Requirements analysis
- Object-Oriented Design
- Responsibility assignment
- UML modeling
- State-based behavior management
- FIFO queue-based product management
- Payment validation
- Product dispensing and change handling
- Administrative product management
- Deliberate engineering decisions
- Avoiding unnecessary complexity

The goal is not to introduce as many abstractions or design patterns as
possible. It is to make deliberate design decisions, explain why they
fit the requirements, and keep the system understandable and
maintainable.
