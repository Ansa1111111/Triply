

package triply;

public abstract class BookableService {

    private final String serviceCode;
    private final String name;
    private final double basePrice;
    private final ServiceType serviceType;
    private boolean available;

    public BookableService(String serviceCode, String name,
                           double basePrice, ServiceType serviceType) {

        if (serviceCode == null || serviceCode.isBlank()) {
            throw new IllegalArgumentException("Invalid service code.");
        }

        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be empty.");
        }

        if (basePrice < 0 || Double.isNaN(basePrice)
                || Double.isInfinite(basePrice)) {
            throw new IllegalArgumentException("Invalid base price.");
        }

        if (serviceType == null) {
            throw new IllegalArgumentException("Service type cannot be null.");
        }

        this.serviceCode = serviceCode;
        this.name = name;
        this.basePrice = basePrice;
        this.serviceType = serviceType;
        this.available = true;
    }

    public String getServiceCode() {
        return serviceCode;
    }

    public String getName() {
        return name;
    }

    public double getBasePrice() {
        return basePrice;
    }

    public ServiceType getServiceType() {
        return serviceType;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public abstract double calculatePrice();
}
