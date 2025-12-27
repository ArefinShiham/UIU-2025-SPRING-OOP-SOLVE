public class FlightBooking {

    private String passengerName;
    private int seatNumber;
    private boolean confirm = false;

    public FlightBooking(String passengerName, int seatNumber) {
        this.passengerName = passengerName;
        this.seatNumber = seatNumber;
    }

    public boolean isConfirmed() {
        return confirm;
    }

    public void confirmBooking() {
        confirm = true;
    }

    public void setSeatNumber(int seatNumber) {
        this.seatNumber = seatNumber;
    }

    public int getSeatNumber() {
        return seatNumber;
    }
}

