package triply;

public class Destination {

    private final String destinationCode;
    private final String city;
    private final String country;
    private final String description;

    public Destination(String destinationCode, String city,
                       String country, String description) {

        if (destinationCode == null || destinationCode.isBlank()) {
            throw new IllegalArgumentException("Invalid destination code.");
        }

        if (city == null || city.isBlank()) {
            throw new IllegalArgumentException("City cannot be empty.");
        }

        if (country == null || country.isBlank()) {
            throw new IllegalArgumentException("Country cannot be empty.");
        }

        if (description == null || description.isBlank()) {
            throw new IllegalArgumentException("Description cannot be empty.");
        }

        this.destinationCode = destinationCode;
        this.city = city;
        this.country = country;
        this.description = description;
    }

    public String getDestinationCode() {
        return destinationCode;
    }

    public String getCity() {
        return city;
    }

    public String getCountry() {
        return country;
    }

    public String getDescription() {
        return description;
    }
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Destination)) return false;
        Destination other = (Destination) obj;
        return destinationCode.equals(other.destinationCode);
    }

    @Override
    public int hashCode() {
        return destinationCode.hashCode();
    }
}
