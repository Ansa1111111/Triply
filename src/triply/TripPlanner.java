

package triply;

import java.util.List;

public class TripPlanner {

    public Trip planTrip(User user, Destination destination,
                         String tripCode, int durationDays) {

        if (user == null) {
            throw new IllegalArgumentException("User cannot be null.");
        }

        if (destination == null) {
            throw new IllegalArgumentException("Destination cannot be null.");
        }

        Trip trip = new Trip(tripCode, destination, durationDays);

        user.addTrip(trip);

        return trip;
    }

    public void addBooking(Trip trip, Booking booking) {

        if (trip == null) {
            throw new IllegalArgumentException("Trip cannot be null.");
        }

        trip.addBooking(booking);
    }

    public double calculateTotalServicePrices(
            List<BookableService> services) {

        if (services == null) {
            throw new IllegalArgumentException("List cannot be null.");
        }

        double total = 0;

        for (BookableService service : services) {

            if (service == null) {
                throw new IllegalArgumentException("Service cannot be null.");
            }

            total += service.calculatePrice();
        }

        return total;
    }
}


