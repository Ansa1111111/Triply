
package triply;

public enum ServiceType {

    FLIGHT("Flight"),
    HOTEL("Hotel"),
    AIRBNB("Airbnb"),
    RESTAURANT("Restaurant"),
    SIGHTSEEING("Sightseeing"),
    ACTIVITY("Activity");

    private final String displayName;

    ServiceType(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}

