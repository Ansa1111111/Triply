
package triply;

public class Transportation extends BookableService {

   private final String departure;
    private final String arrival;
    private final double distanceKm;

    public Transportation(String serviceCode, String name,
                           double basePrice, String departure,
                           String arrival, double distanceKm) {

    	super(serviceCode, name, basePrice, ServiceType.FLIGHT);

        if (departure == null || departure.isBlank()) {
            throw new IllegalArgumentException("Departure cannot be empty.");
        }

        if (arrival == null || arrival.isBlank()) {
            throw new IllegalArgumentException("Arrival cannot be empty.");
        }

        if (distanceKm <= 0 || Double.isNaN(distanceKm)
                || Double.isInfinite(distanceKm)) {
            throw new IllegalArgumentException("Invalid distance.");
        }

        this.departure = departure;
        this.arrival = arrival;
        this.distanceKm = distanceKm;
    }

    public String getDeparture() {
        return departure;
    }

    public String getArrival() {
        return arrival;
    }

    public double getDistanceKm() {
        return distanceKm;
    }

    @Override
    public double calculatePrice() {

        double price = getBasePrice() + (distanceKm * 0.10);

        if (Double.isInfinite(price)) {
            throw new IllegalStateException("Calculated price is too large.");
        }

        return price;
    }
}
