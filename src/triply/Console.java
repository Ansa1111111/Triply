package triply;

import java.util.List;
import java.util.Scanner;

public class Console {
    public void run() {
        Scanner input = new Scanner(System.in);
        User user = new User("U1", "Sample user", "user@example.com");
        Destination destination = new Destination("D1", "Rome", "Italy", "City trip");
        TripPlanner planner = new TripPlanner();
        Trip trip = planner.planTrip(user, destination, "T1", 3);
        List<BookableService> services = List.of(
            new Accommodation("S1", "Hotel", 50, ServiceType.HOTEL, "Rome", 3),
            new Transportation("S2", "Flight", 80, "Tirana", "Rome", 600)
        );
        while (true) {
            System.out.println("\n1. Book service\n2. View trip\n3. View services\n4. Total cost\n0. Exit");
            String choice = input.nextLine();
            switch (choice) {
                case "1":
                    System.out.println("1. Hotel\n2. Flight");
                    String selected = input.nextLine();
                    if (!selected.equals("1") && !selected.equals("2")) {
                        System.out.println("Invalid service.");
                        break;
                    }
                    BookableService service = services.get(Integer.parseInt(selected) - 1);
                    Booking booking = new Booking("B" + (trip.getBookings().size() + 1), service, "Sample reservation");
                    planner.addBooking(trip, booking);
                    System.out.println("Booking added.");
                    break;
                case "2":
                    System.out.println(trip.getDestination().getCity() + ", " + trip.getDurationDays() + " days");
                    for (Booking b : trip.getBookings())
                        System.out.println(b.getService().getName() + ": " + b.getPrice());
                    break;
                case "3":
                    for (BookableService s : services)
                        System.out.println(s.getName() + ": " + s.calculatePrice());
                    break;
                case "4":
                    System.out.println("Total: " + trip.calculateTotalCost());
                    break;
                case "0":
                    input.close();
                    return;
                default:
                    System.out.println("Invalid option.");
            }
        }
    }
}
