


package triply;

import java.util.ArrayList;
import java.util.List;

public class Trip {

    private final String tripCode;
    private final Destination destination;
    private final int durationDays;
    private final List<Booking> bookings;

    public Trip(String tripCode, Destination destination,
                int durationDays) {

        if (tripCode == null || tripCode.isBlank()) {
            throw new IllegalArgumentException("Trip code cannot be empty.");
        }

        if (destination == null) {
            throw new IllegalArgumentException("Destination cannot be null.");
        }

        if (durationDays <= 0) {
            throw new IllegalArgumentException("Duration must be positive.");
        }

        this.tripCode = tripCode;
        this.destination = destination;
        this.durationDays = durationDays;
        this.bookings = new ArrayList<>();
    }

    public String getTripCode() {
        return tripCode;
    }

    public Destination getDestination() {
        return destination;
    }

    public int getDurationDays() {
        return durationDays;
    }

    public void addBooking(Booking booking) {

        if (booking == null) {
            throw new IllegalArgumentException("Booking cannot be null.");
        }

        if (!bookings.contains(booking)) {
            bookings.add(booking);
        }
    }

    public void removeBooking(Booking booking) {

        if (booking == null) {
            throw new IllegalArgumentException("Booking cannot be null.");
        }

        bookings.remove(booking);
    }

    public List<Booking> getBookings() {
        return new ArrayList<>(bookings);
    }

    public double calculateTotalCost() {

        double total = 0;

        for (Booking booking : bookings) {
            total += booking.getPrice();
        }

        return total;
    }
}


