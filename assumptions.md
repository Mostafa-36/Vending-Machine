# 📋 Vending Machine – Design Assumptions

## 1. Overview

This document describes the assumptions and design decisions made during the requirements analysis and Low-Level Design (LLD) of the Vending Machine system.

These assumptions simplify the problem scope, define the expected system behavior, and establish clear boundaries for the implementation.

---

## 2. Rack Organization

### 2.1 Fixed Number of Racks

**Assumption:** The vending machine contains exactly **10 racks**, and the number of racks is fixed.

**Reasoning:**

- The number of racks does not change during runtime.
- There is no need to implement dynamic rack creation or deletion.
- A fixed-size collection is sufficient to represent the machine's racks.

### 2.2 Single Product Type per Rack

**Assumption:** Each rack contains products of the same type only.

For example:

- Rack 1 contains water bottles.
- Rack 2 contains juice bottles.
- Rack 3 contains chocolate bars.

**Reasoning:**

- This simplifies product organization and rack management.
- Each rack can be treated as a queue of products of the same type.
- Product selection can be performed using the rack number without requiring individual product selection.

---

## 3. Product Access and Placement

### 3.1 FIFO Product Retrieval

**Assumption:** The user can only retrieve the product located at the front of a rack.

**Reasoning:**

- Each rack follows the FIFO (First-In, First-Out) principle.
- The oldest available product in the selected rack is dispensed first.
- Users cannot select or retrieve products located behind the front product.

### 3.2 Product Addition

**Assumption:** The Admin can only add new products to the rear (end) of a rack.

**Reasoning:**

- Adding products to the rear preserves the FIFO ordering.
- Existing products maintain their positions in the queue.
- The rack's queue abstraction naturally supports this operation.

---

## 4. System Scope and Simplifications

The current design focuses on the core vending machine operations and does not attempt to model a complete commercial vending machine platform.

The design uses the following simplifications:

- The machine has a fixed number of 10 racks.
- Each rack contains products of a single product type.
- Product retrieval follows FIFO ordering.
- Users interact with the machine through rack numbers.
- The Admin adds products only to the rear of a rack.
- The machine is modeled using three states: NoMoneyInsertedState, MoneyInsertedState, and DispenseState.

---

## 5. Design Boundaries

The current assumptions establish the behavior of rack organization, product placement, and product retrieval.

Other behaviors that are not explicitly defined by the requirements or assumptions should not be treated as established system rules. They should be clarified before being added to the implementation.
