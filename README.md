# Cinema Ticket Booking System

A console-based cinema ticket booking system written in Java, built as a Data Structures course project (CECS 281). All core data structures — a sorted linked list, a stack, and a queue — are implemented from scratch without using the Java Collections Framework.

## Features

- **Customers:** add, search, update (name / phone), remove, and list all customers
- **Showtimes:** add showtimes with movie name, hall number, time, and seat capacity
- **Booking:** book tickets; when a show is full, new bookings go to a waiting list
- **Cancellation:** cancel a confirmed or waiting booking — when a seat frees up, the first booking in the waiting list is automatically confirmed
- **Reports:** check available seats, view confirmed bookings (newest first), the waiting list (oldest first), and the last confirmed booking
- **Input validation:** positive IDs, non-empty names, phone format (`05xxxxxxxx`), and time format (`HH:MM`)

## Data Structures

| Structure | Implementation | Used for |
|---|---|---|
| Sorted singly linked list | `MyLinkedList<T extends HasId>` | Customers and showtimes, kept sorted by ID |
| Stack (LIFO) | `MyStack<T>` | Confirmed bookings per showtime |
| Queue (FIFO) | `MyQueue<T>` | Waiting list per showtime |

`EmptyStructureException` is thrown when accessing an empty stack, queue, or list.

## Tech Stack

- Java (standard library only — no external dependencies)
- No build tool required

## Getting Started

### Prerequisites

- JDK 8 or newer

### Command line

```bash
cd src
javac *.java
java Main
```

### IntelliJ IDEA

1. **File > Open** and choose the project folder
2. Open `src/Main.java`
3. Click the green run button next to `main`

### NetBeans

1. **File > New Project > Java with Ant > Java Project with Existing Sources**
2. Add the `src` folder as the source folder
3. Right-click `Main.java` > **Run File**

## Usage

After starting, a numbered menu appears. Enter the number of an action, or `0` to exit.

A quick way to try it out:

1. Add a showtime (`5`) with a small number of seats
2. Add some customers (`1`)
3. Book tickets (`6`) until the show is full — extra bookings go to the waiting list
4. Cancel a confirmed booking (`7`) — the first booking in the waiting list gets the seat

## Environment Variables

None. The application does not use any configuration, credentials, or external services. All data is kept in memory and is lost when the program exits.

## Project Structure

```
cinema-booking-system/
├── src/
│   ├── Main.java                     # Menu and application logic
│   ├── Customer.java                 # Customer model
│   ├── Showtime.java                 # Showtime model with confirmed stack and waiting queue
│   ├── Booking.java                  # Booking model
│   ├── HasId.java                    # Interface for items stored in the linked list
│   ├── Node.java                     # Linked list node
│   ├── MyLinkedList.java             # Sorted singly linked list
│   ├── MyStack.java                  # Stack implementation
│   ├── MyQueue.java                  # Queue implementation
│   └── EmptyStructureException.java  # Thrown on empty stack/queue access
├── .gitignore
├── LICENSE
└── README.md
```

## License

This project is licensed under the MIT License — see [LICENSE](LICENSE) for details.
