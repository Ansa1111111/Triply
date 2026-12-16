


package triply;

import java.util.ArrayList;
import java.util.List;

public class User {

    private final String userId;
    private String name;
    private final String email;
    private final List<Trip> trips;

    public User(String userId, String name, String email) {

        if (userId == null || userId.isBlank()) {
            throw new IllegalArgumentException("User ID cannot be empty.");
        }

        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be empty.");
        }

        if (email == null || !email.contains("@")
                || email.contains(" ")) {
            throw new IllegalArgumentException("Invalid email.");
        }

        this.userId = userId;
        this.name = name;
        this.email = email;
        this.trips = new ArrayList<>();
    }

    public String getUserId() {
        return userId;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public void setName(String name) {

        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be empty.");
        }

        this.name = name;
    }

    public void addTrip(Trip trip) {

        if (trip == null) {
            throw new IllegalArgumentException("Trip cannot be null.");
        }

        if (!trips.contains(trip)) {
            trips.add(trip);
        }
    }

    public void removeTrip(Trip trip) {

        if (trip == null) {
            throw new IllegalArgumentException("Trip cannot be null.");
        }

        trips.remove(trip);
    }

    public List<Trip> getTrips() {
        return new ArrayList<>(trips);
    }
}

