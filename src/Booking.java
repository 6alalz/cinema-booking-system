public class Booking {
    private int bookingId;
    private Customer customer;
    private Showtime show;
    private String status; // "Confirmed" or "Pending"

    public Booking(int bookingId, Customer customer, Showtime show) {
        this.bookingId = bookingId;
        this.customer = customer;
        this.show = show;
        status = "Pending";
    }

    public int getBookingId() { return bookingId; }
    public Customer getCustomer() { return customer; }
    public Showtime getShow() { return show; }
    public String getStatus() { return status; }
    public void setStatus(String s) { status = s; }

    public String toString() {
        return "Booking " + bookingId + " - " + customer.getName() + " - "
                + show.getMovie() + " at " + show.getTime() + " (" + status + ")";
    }
}
