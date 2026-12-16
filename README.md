# Triply – Go Beyond

Java console application for planning a trip and booking travel services.

Team: Ansa1111111 and gildav27.

## Sprint 1
View a sample trip, list hotel and flight prices, add bookings and calculate the total. Budget management, restaurants, activities and payments are future features.

## Run
Use JDK 11 or newer. In Eclipse, import the source folder into a Java project and run triply.Main as a Java Application. Alternatively, from the repository root:
```sh
javac -d bin src/triply/*.java
java -cp bin triply.Main
```

## Menu
1. Book service
2. View trip
3. View services
4. Total cost
0. Exit

## Class diagram
```mermaid
classDiagram
User "1" --> "0..*" Trip
Trip "0..*" --> "1" Destination
Trip "1" --> "0..*" Booking
Booking "0..*" --> "1" BookableService
BookableService <|-- Accommodation
BookableService <|-- Transportation
BookableService --> ServiceType
TripPlanner ..> User
TripPlanner ..> Trip
TripPlanner ..> Destination
TripPlanner ..> Booking
Main ..> Console
Console ..> TripPlanner
class User {
-userId: String
-name: String
-email: String
-trips: List
}
class Trip {
-tripCode: String
-durationDays: int
-bookings: List
}
class Destination {
-destinationCode: String
-city: String
-country: String
-description: String
}
class Booking {
-bookingCode: String
-price: double
-status: String
-reservationDetails: String
}
class BookableService {
<<abstract>>
-serviceCode: String
-name: String
-basePrice: double
-available: boolean
+calculatePrice() double
}
class Accommodation {
-location: String
-nights: int
}
class Transportation {
-departure: String
-arrival: String
-distanceKm: double
}
class ServiceType {
<<enumeration>>
FLIGHT
HOTEL
AIRBNB
RESTAURANT
SIGHTSEEING
ACTIVITY
}
```

## AI usage
ChatGPT assisted with Java code, console design, repository integration and documentation. Team members are responsible for reviewing, testing and explaining the implementation.
