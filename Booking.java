public class Booking {

    public int bookingId;
    public String date;
    public String time;
    public String status;

    public Booking(int bookingId, String date, String time, String status) {
        this.bookingId = bookingId;
        this.date = date;
        this.time = time;
        this.status = status;
    }
    public void printBookingDetails() {
        System.out.println("--- Booking Data ---");
        System.out.println("Booking ID: " + bookingId);
        System.out.println("Date: " + date);
        System.out.println("Time: " + time);
        System.out.println("Status: " + status);
    }
    public int getBookingId() { return bookingId; }
    public void setBookingId(int bookingId) { this.bookingId = bookingId; }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }

    public String getTime() { return time; }
    public void setTime(String time) { this.time = time; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}

