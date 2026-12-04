public class Showtime implements HasId {
    private int id;
    private String movie;
    private int hall;
    private String time;
    private int capacity;
    private int booked; // counter so we can check seats in O(1)

    private MyStack<Booking> confirmed = new MyStack<>();
    private MyQueue<Booking> waiting = new MyQueue<>();

    public Showtime(int id, String movie, int hall, String time, int capacity) {
        this.id = id;
        this.movie = movie;
        this.hall = hall;
        this.time = time;
        this.capacity = capacity;
        booked = 0;
    }

    public int getId() { return id; }
    public String getMovie() { return movie; }
    public int getHall() { return hall; }
    public String getTime() { return time; }
    public int getCapacity() { return capacity; }
    public int getBooked() { return booked; }
    public MyStack<Booking> getConfirmed() { return confirmed; }
    public MyQueue<Booking> getWaiting() { return waiting; }

    public int seatsLeft() {
        return capacity - booked;
    }

    // returns 0 if confirmed, otherwise the position in the waiting list
    public int book(Booking b) {
        if (booked < capacity) {
            b.setStatus("Confirmed");
            confirmed.push(b);
            booked++;
            return 0;
        }
        b.setStatus("Pending");
        waiting.enqueue(b);
        return waiting.size();
    }

    // remove a confirmed booking from anywhere in the stack
    public Booking cancelConfirmed(int bookingId) {
        MyStack<Booking> temp = new MyStack<>();
        Booking found = null;
        while (!confirmed.isEmpty()) {
            Booking b = confirmed.pop();
            if (b.getBookingId() == bookingId) {
                found = b;
                break;
            }
            temp.push(b);
        }
        // put the others back in the same order
        while (!temp.isEmpty()) confirmed.push(temp.pop());

        if (found != null) booked--;
        return found;
    }

    public Booking cancelWaiting(int bookingId) {
        Booking found = null;
        int count = waiting.size();
        for (int i = 0; i < count; i++) {
            Booking b = waiting.dequeue();
            if (found == null && b.getBookingId() == bookingId) found = b;
            else waiting.enqueue(b);
        }
        return found;
    }

    // move the first one in the waiting list to confirmed if there is a seat
    public Booking moveFromWaiting() {
        if (booked < capacity && !waiting.isEmpty()) {
            Booking b = waiting.dequeue();
            b.setStatus("Confirmed");
            confirmed.push(b);
            booked++;
            return b;
        }
        return null;
    }

    public String toString() {
        return "Show " + id + ": " + movie + " | Hall " + hall + " | " + time
                + " | booked " + booked + "/" + capacity + " | waiting " + waiting.size();
    }
}
