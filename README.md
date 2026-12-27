# CENG 201 - Airport Passenger and Flight Management System

Java implementation of an Airport Passenger and Flight Management System built using custom data structures from scratch (no built-in `LinkedList`, `Stack`, `Queue`, or `Arrays.sort`).

## Project Structure (`src/`)
- **Task 1 (Singly Linked List):** `Passenger.java`, `PassengerList.java`
- **Task 2 (Queue - FIFO):** `BoardingRequest.java`, `BoardingQueue.java`
- **Task 3 (Stack - LIFO):** `BoardingRecord.java`, `BoardingStack.java`
- **Task 4 (Integration & Insertion Sort):** `AirportSystem.java`
- **Test Runner:** `Main.java`

## Extra Features
- `filterByFlight(String flightNumber)` — filters registered passengers by flight number.
- `undoLastBoarding()` — undoes the most recent boarding record using Stack (LIFO).
