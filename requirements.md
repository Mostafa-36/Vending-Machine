# 📝 Vending Machine – Requirements

## 1. Overview

This document defines the functional requirements of the Vending Machine system.

The system models a simplified vending machine that allows users to purchase products by selecting a rack, inserting cash, and receiving the selected product. It also provides administrative operations for managing products inside the machine.

The requirements focus on product management, purchase processing, cash validation, product dispensing, and machine state management.

---

## 2. Actors

The system has two primary actors:

### 2.1 User

The User interacts with the vending machine to:

- Select a product by specifying its rack number.
- Insert cash into the machine.
- Receive the purchased product.
- Receive the remaining change when the inserted amount exceeds the product price.

### 2.2 Admin

The Admin is responsible for managing the machine's products and can:

- Add new products to the vending machine.
- Remove existing products from the vending machine.

---

## 3. Functional Requirements

### 3.1 Product Management

**R1 – Product Placement**

The vending machine contains multiple products organized into separate racks. Each product has an identifier, name, and price.

**R2 – Rack Organization**

Products are stored in racks, and each rack maintains its products in a queue.

**R3 – Product Administration**

The Admin can add new products to the vending machine and remove existing products.

### 3.2 Product Selection

**R4 – Product Selection**

The system must allow users to select a product by specifying the corresponding rack number.

**R5 – Product Retrieval Order**

The system must dispense the product located at the front of the selected rack.

### 3.3 Payment Processing

**R6 – Cash Insertion**

The system must allow users to insert cash into the vending machine.

**R7 – Inserted Amount Calculation**

The system must track and calculate the total amount of money inserted by the user.

**R8 – Payment Validation**

The system must compare the inserted amount with the selected product's price to determine whether the payment is sufficient.

### 3.4 Product Dispensing and Change Management

**R9 – Successful Payment**

When the inserted amount is equal to or greater than the product price:

- The system must deduct the product price from the inserted amount.
- If the remaining balance is greater than zero, the system must return the remaining amount as change.
- The system must dispense the selected product.

**R10 – Insufficient Payment**

When the inserted amount is less than the product price:

- The system must display an appropriate error message.
- The system must refund the inserted amount.
- The machine must return to its initial state.

### 3.5 Machine State Management

**R11 – Machine States**

The vending machine must operate using the following three states:

- **NoMoneyInsertedState:** The machine is waiting for a product selection and payment.
- **MoneyInsertedState:** A product has been selected, and the machine is processing the inserted money.
- **DispenseState:** The machine is dispensing the selected product and completing the purchase operation.

---

## 4. Business Rules

The system must follow these business rules:

1. A purchase must be associated with a valid rack number.
2. Products must be dispensed according to their position in the rack queue.
3. The product price must be deducted from the inserted amount before calculating the change.
4. The machine must not dispense a product when the inserted amount is insufficient.
5. Any remaining balance after a successful payment must be returned to the user.
6. An unsuccessful payment must result in a full refund of the inserted amount.
7. The machine must return to its initial state after completing a purchase or refund operation.

---

## 5. Requirements Summary

The Vending Machine system is designed to support two main workflows:

**User Purchase Workflow**

- Select a product.
- Insert cash.
- Validate the inserted amount.
- Return change if necessary.
- Dispense the product or refund the inserted amount.

**Admin Product Management Workflow**

- Add products to the machine.
- Remove products from the machine.

The system uses a state-based design to manage the purchase lifecycle and ensure that each operation is performed according to the machine's current state.
