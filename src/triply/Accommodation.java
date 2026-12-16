

package triply;

public class Accommodation extends BookableService {

    private final String location;
    private final int nights;

    public Accommodation(String serviceCode, String name,
                         double basePrice, ServiceType serviceType,
                         String location, int nights) {

        super(serviceCode, name, basePrice, serviceType);

        if (serviceType != ServiceType.HOTEL
                && serviceType != ServiceType.AIRBNB) {
            throw new IllegalArgumentException(
                "Accommodation must be a hotel or Airbnb."
            );
        }

        if (location == null || location.isBlank()) {
            throw new IllegalArgumentException("Location cannot be empty.");
        }

        if (nights <= 0) {
            throw new IllegalArgumentException("Nights must be positive.");
        }

        this.location = location;
        this.nights = nights;
    }

    public String getLocation() {
        return location;
    }

    public int getNights() {
        return nights;
    }

    @Override
    public double calculatePrice() {

        double price = getBasePrice() * nights;

        if (Double.isInfinite(price)) {
            throw new IllegalStateException("Calculated price is too large.");
        }

        return price;
    }
}
