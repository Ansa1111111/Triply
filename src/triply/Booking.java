

package triply;

public class Booking {

    private final String bookingCode;
    private final BookableService service;
    private final String reservationDetails;
    private final double price;
    private String status;

    public Booking(String bookingCode, BookableService service,
                   String reservationDetails) {

        if (bookingCode == null || bookingCode.isBlank()) {
            throw new IllegalArgumentException("Booking code cannot be empty.");
        }

        if (service == null) {
            throw new IllegalArgumentException("Service cannot be null.");
        }

        if (!service.isAvailable()) {
            throw new IllegalArgumentException("Service is unavailable.");
        }

        if (reservationDetails == null || reservationDetails.isBlank()) {
            throw new IllegalArgumentException("Reservation details required.");
        }

        this.bookingCode = bookingCode;
        this.service = service;
        this.reservationDetails = reservationDetails;
        this.price = service.calculatePrice();
        this.status = "PENDING";
    }

    public String getBookingCode() {
        return bookingCode;
    }

    public BookableService getService() {
        return service;
    }

    public String getReservationDetails() {
        return reservationDetails;
    }

    public double getPrice() {
        return price;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {

        if (status == null) {
            throw new IllegalArgumentException("Status cannot be null.");
        }

        String newStatus = status.toUpperCase();

        if (!newStatus.equals("PENDING")
                && !newStatus.equals("CONFIRMED")
                && !newStatus.equals("CANCELLED")) {

            throw new IllegalArgumentException("Invalid booking status.");
        }

        this.status = newStatus;
    }
}
