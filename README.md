# Chain of Responsibility – Customer Support Ticket System

## 1. Problem Statement

Design a customer support ticket handling system using the **Chain of Responsibility Design Pattern**.

The application receives support tickets with different priority levels. Each ticket should be handled by the appropriate support team based on its priority.

Instead of the client deciding which team should handle a ticket, the request should travel through a chain of handlers until one of them processes it.

## 2. Requirements

The system should support the following handlers:

| Handler | Responsibility |
|---|---|
| Junior Support | Handles Level 1 tickets |
| Senior Support | Handles Level 2 tickets |
| Manager Support | Handles Level 3 tickets |

Functional requirements:

1. Every support handler should implement a common interface.
2. Each handler should determine whether it can process a ticket.
3. If a handler cannot process a ticket, it should forward it to the next handler.
4. The client should not know which handler will eventually process the ticket.
5. The chain should be configurable at runtime.
6. If no handler can process a ticket, the system should return an appropriate unhandled response.

## 3. Expected Flow

The support chain:

`Junior Support → Senior Support → Manager Support`

Example:

- Level 1 ticket → Junior Support handles it.
- Level 2 ticket → Junior forwards it to Senior, who handles it.
- Level 3 ticket → Junior forwards to Senior, then Manager handles it.
- Level 5 ticket → No handler can process it; return an unhandled response.

## 4. Design Components

| Component | Responsibility |
|---|---|
| `Ticket` | Stores ticket information such as ID, level and name |
| `SupportHandler` | Defines the common handler contract |
| `AbstractSupportHandler` | Maintains the next handler and common chain behavior |
| `JuniorSupport` | Handles Level 1 tickets |
| `SeniorSupport` | Handles Level 2 tickets |
| `ManagerSupport` | Handles Level 3 tickets |
| `Main` | Creates and configures the handler chain |

## 5. Design Principles Demonstrated

- **Loose Coupling:** Handlers depend on the common `SupportHandler` abstraction rather than concrete handler classes.
- **Open/Closed Principle:** New handlers can be introduced without modifying existing handler implementations.
- **Single Responsibility Principle:** Each handler is responsible for handling its designated ticket level.
- **Delegation:** A handler forwards requests it cannot process to the next handler.
- **Dependency Injection:** The next handler is supplied externally instead of being instantiated inside the handler.

## 6. Test Cases

| Test | Input | Expected Result |
|---|---|---|
| 1 | Level 1 ticket | Junior Support handles it |
| 2 | Level 2 ticket | Senior Support handles it |
| 3 | Level 3 ticket | Manager Support handles it |
| 4 | Level 5 ticket | Unhandled response |
| 5 | Add Director Support | Existing handlers remain unchanged; chain configuration is updated |

## 7. Key Takeaway

The Chain of Responsibility Pattern allows a request to pass through a sequence of handlers. Each handler either processes the request or forwards it to the next handler.

The sender does not need to know which handler will ultimately process the request.

Pattern: Behavioral Design Pattern

Primary Goal: Decouple the sender of a request from the receiver by allowing multiple handlers to process the request in sequence.
