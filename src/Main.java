// CECS 281 Project - Cinema Ticket Booking System

import java.util.Scanner;

public class Main {

    static MyLinkedList<Customer> customers = new MyLinkedList<>();
    static MyLinkedList<Showtime> shows = new MyLinkedList<>();
    static Scanner sc = new Scanner(System.in);
    static int bookingCounter = 0;

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("\n===== Cinema Booking System =====");
            System.out.println("1. Add customer");
            System.out.println("2. Search customer");
            System.out.println("3. Update customer");
            System.out.println("4. Remove customer");
            System.out.println("5. Add showtime");
            System.out.println("6. Book ticket");
            System.out.println("7. Cancel booking");
            System.out.println("8. Check available seats");
            System.out.println("9. Show confirmed bookings");
            System.out.println("10. Show waiting list");
            System.out.println("11. Show last confirmed booking");
            System.out.println("12. Show all customers");
            System.out.println("13. Show all showtimes");
            System.out.println("0. Exit");
            choice = readInt("Choice: ");

            try {
                switch (choice) {
                    case 1: addCustomer(); break;
                    case 2: searchCustomer(); break;
                    case 3: updateCustomer(); break;
                    case 4: removeCustomer(); break;
                    case 5: addShow(); break;
                    case 6: bookTicket(); break;
                    case 7: cancelBooking(); break;
                    case 8: checkSeats(); break;
                    case 9: showConfirmed(); break;
                    case 10: showWaiting(); break;
                    case 11: showLast(); break;
                    case 12: customers.display(); break;
                    case 13: shows.display(); break;
                    case 0: System.out.println("Bye"); break;
                    default: System.out.println("Wrong choice, try again");
                }
            } catch (EmptyStructureException e) {
                System.out.println("Error: " + e.getMessage());
            }
        } while (choice != 0);
    }

    static void addCustomer() {
        int id = readId("Customer ID: ");
        if (customers.search(id) != null) {
            System.out.println("This ID is already used");
            return;
        }
        System.out.print("Name: ");
        String name = sc.nextLine().trim();
        if (name.isEmpty()) {
            System.out.println("Name can't be empty");
            return;
        }
        String phone = readPhone();
        customers.insertSorted(new Customer(id, name, phone));
        System.out.println("Customer added");
    }

    static void searchCustomer() {
        Customer c = findCustomer();
        if (c == null) return;
        System.out.println(c);

        // go through every show and print this customer's bookings
        System.out.println("Confirmed:");
        int found = 0;
        Node<Showtime> cur = shows.getHead();
        while (cur != null) {
            MyStack<Booking> st = cur.data.getConfirmed();
            MyStack<Booking> temp = new MyStack<>();
            while (!st.isEmpty()) {
                Booking b = st.pop();
                if (b.getCustomer().getId() == c.getId()) {
                    System.out.println("  " + b);
                    found++;
                }
                temp.push(b);
            }
            while (!temp.isEmpty()) st.push(temp.pop());
            cur = cur.next;
        }
        if (found == 0) System.out.println("  none");

        System.out.println("Waiting:");
        found = 0;
        cur = shows.getHead();
        while (cur != null) {
            MyQueue<Booking> q = cur.data.getWaiting();
            int n = q.size();
            for (int i = 1; i <= n; i++) {
                Booking b = q.dequeue();
                if (b.getCustomer().getId() == c.getId()) {
                    System.out.println("  " + b + " - position " + i);
                    found++;
                }
                q.enqueue(b);
            }
            cur = cur.next;
        }
        if (found == 0) System.out.println("  none");
    }

    static void updateCustomer() {
        Customer c = findCustomer();
        if (c == null) return;
        System.out.println(c);
        int op = readInt("1- change name  2- change phone: ");
        if (op == 1) {
            System.out.print("New name: ");
            String name = sc.nextLine().trim();
            if (name.isEmpty()) {
                System.out.println("Name can't be empty");
                return;
            }
            c.setName(name);
            System.out.println("Updated");
        } else if (op == 2) {
            c.setPhone(readPhone());
            System.out.println("Updated");
        } else {
            System.out.println("Wrong option");
        }
    }

    static void removeCustomer() {
        Customer c = findCustomer();
        if (c == null) return;
        if (hasBookings(c)) {
            System.out.println("This customer still has bookings, cancel them first");
            return;
        }
        customers.remove(c.getId());
        System.out.println("Customer removed");
    }

    static void addShow() {
        int id = readId("Show ID: ");
        if (shows.search(id) != null) {
            System.out.println("This ID is already used");
            return;
        }
        System.out.print("Movie name: ");
        String movie = sc.nextLine().trim();
        if (movie.isEmpty()) {
            System.out.println("Movie name can't be empty");
            return;
        }
        int hall = readId("Hall number: ");
        String time = readTime();
        int cap = readId("Number of seats: ");
        shows.insertSorted(new Showtime(id, movie, hall, time, cap));
        System.out.println("Showtime added");
    }

    static void bookTicket() {
        if (customers.isEmpty() || shows.isEmpty()) {
            System.out.println("Add customers and showtimes first");
            return;
        }
        Customer c = findCustomer();
        if (c == null) return;
        Showtime s = findShow();
        if (s == null) return;

        bookingCounter++;
        Booking b = new Booking(bookingCounter, c, s);
        int pos = s.book(b);
        if (pos == 0) {
            System.out.println("Booking " + b.getBookingId() + " confirmed. Seats left: " + s.seatsLeft());
        } else {
            System.out.println("Show is full. Booking " + b.getBookingId()
                    + " added to the waiting list, position: " + pos);
        }
    }

    static void cancelBooking() {
        int id = readId("Booking ID: ");
        Node<Showtime> cur = shows.getHead();
        while (cur != null) {
            Showtime s = cur.data;
            Booking b = s.cancelConfirmed(id);
            if (b != null) {
                System.out.println("Booking " + id + " cancelled");
                Booking next = s.moveFromWaiting();
                if (next != null) {
                    System.out.println("Booking " + next.getBookingId() + " for "
                            + next.getCustomer().getName() + " is now confirmed");
                }
                return;
            }
            b = s.cancelWaiting(id);
            if (b != null) {
                System.out.println("Booking " + id + " removed from the waiting list");
                return;
            }
            cur = cur.next;
        }
        System.out.println("Booking not found");
    }

    static void checkSeats() {
        Showtime s = findShow();
        if (s == null) return;
        System.out.println("Total: " + s.getCapacity() + "  Booked: " + s.getBooked()
                + "  Available: " + s.seatsLeft());
        if (s.seatsLeft() == 0) System.out.println("Show is full");
    }

    static void showConfirmed() {
        Showtime s = findShow();
        if (s == null) return;
        System.out.println("Confirmed bookings (newest first):");
        s.getConfirmed().display();
    }

    static void showWaiting() {
        Showtime s = findShow();
        if (s == null) return;
        System.out.println("Waiting list (oldest first):");
        s.getWaiting().display();
    }

    static void showLast() {
        Showtime s = findShow();
        if (s == null) return;
        try {
            System.out.println("Last confirmed: " + s.getConfirmed().peek());
        } catch (EmptyStructureException e) {
            System.out.println("No confirmed bookings for this show yet");
        }
    }

    // ---------- helpers ----------

    static boolean hasBookings(Customer c) {
        Node<Showtime> cur = shows.getHead();
        boolean found = false;
        while (cur != null) {
            MyStack<Booking> st = cur.data.getConfirmed();
            MyStack<Booking> temp = new MyStack<>();
            while (!st.isEmpty()) {
                Booking b = st.pop();
                if (b.getCustomer().getId() == c.getId()) found = true;
                temp.push(b);
            }
            while (!temp.isEmpty()) st.push(temp.pop());

            MyQueue<Booking> q = cur.data.getWaiting();
            int n = q.size();
            for (int i = 0; i < n; i++) {
                Booking b = q.dequeue();
                if (b.getCustomer().getId() == c.getId()) found = true;
                q.enqueue(b);
            }
            cur = cur.next;
        }
        return found;
    }

    static Customer findCustomer() {
        if (customers.isEmpty()) {
            System.out.println("No customers yet");
            return null;
        }
        int id = readId("Customer ID: ");
        Customer c = customers.search(id);
        if (c == null) System.out.println("Customer not found");
        return c;
    }

    static Showtime findShow() {
        if (shows.isEmpty()) {
            System.out.println("No showtimes yet");
            return null;
        }
        shows.display();
        int id = readId("Show ID: ");
        Showtime s = shows.search(id);
        if (s == null) System.out.println("Showtime not found");
        return s;
    }

    static int readInt(String msg) {
        while (true) {
            System.out.print(msg);
            if (!sc.hasNextLine()) System.exit(0);
            String line = sc.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a number");
            }
        }
    }

    // positive numbers only
    static int readId(String msg) {
        int x = readInt(msg);
        while (x <= 0) {
            System.out.println("Must be more than 0");
            x = readInt(msg);
        }
        return x;
    }

    static String readPhone() {
        while (true) {
            System.out.print("Phone (05xxxxxxxx): ");
            String p = sc.nextLine().trim();
            boolean ok = p.length() == 10 && p.startsWith("05");
            for (int i = 0; i < p.length() && ok; i++) {
                if (!Character.isDigit(p.charAt(i))) ok = false;
            }
            if (ok) return p;
            System.out.println("Wrong phone number");
        }
    }

    static String readTime() {
        while (true) {
            System.out.print("Time (HH:MM): ");
            String t = sc.nextLine().trim();
            if (t.length() == 5 && t.charAt(2) == ':') {
                try {
                    int h = Integer.parseInt(t.substring(0, 2));
                    int m = Integer.parseInt(t.substring(3));
                    if (h >= 0 && h < 24 && m >= 0 && m < 60) return t;
                } catch (NumberFormatException e) {
                    // falls to the message below
                }
            }
            System.out.println("Wrong time, example 21:30");
        }
    }
}
