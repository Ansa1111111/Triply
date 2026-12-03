# Project card

## Team

Team name: Triply

| Name | GitHub username |
|------|-----------------|
| Ansa Faslia | Ansa1111111 |
| Gilda Vërçani | gildav27 |

Repository: https://github.com/Ansa1111111/Triply

## The idea

What the program does, in two sentences:

Triply is a travel planning and booking application that allows users to discover destinations, plan trips, compare flights, hotels, Airbnb accommodations, restaurants and sightseeing activities, and make reservations in one place. Users can set a travel budget, compare available options according to their budget, and manage their bookings and payment methods.

Who uses it, and what they want to get done:

Travelers who want to organize their trips, discover destinations, find and compare travel services, make bookings and payments, and manage their entire journey without using multiple applications.

## Classes

| Class | What it is responsible for |
|-------|----------------------------|
| `User` | Stores user information, account details, preferences and planned trips. |
| `Destination` | Stores destination information, location and available attractions. |
| `TripPlanner` | Creates, organizes and manages the user's travel plans. |
| `Trip` | Stores trip details, destination, dates, budget and selected bookings. |
| `Booking` | Records reservations for flights, accommodation, restaurants and activities, including payment information. |
| `BookableService` | Abstract class that defines the common information and operations of bookable travel services. |
| `Transportation` | Manages transportation options, including flights, prices and availability. |
| `Accommodation` | Manages accommodation options, including hotels and Airbnb stays, prices and availability. |

## Relationships

- **Hierarchy:** Abstract class `BookableService`, with subclasses `Transportation` and `Accommodation`. Each subclass implements its own `calculatePrice()` method.

- **Owns a list:** `User` holds a list of `Trip` objects and is responsible for adding and removing trips. `Trip` holds a list of `Booking` objects and is responsible for adding and removing bookings.

- **Enum:** `ServiceType`, with the constants `FLIGHT`, `HOTEL`, `AIRBNB`, `RESTAURANT`, `SIGHTSEEING` and `ACTIVITY`, each carrying a descriptive label.

- **Budget relationship:** `Trip` stores the user's budget and calculates the estimated total cost of its bookings to help compare options against the available budget.

- **Payment relationship:** Each `Booking` stores payment information and uses a `PaymentMethod` enum with the constants `CREDIT_CARD`, `DEBIT_CARD` and `PAYPAL`.

## Menu

1. Discover destinations and view available travel services.
2. Create a trip and select a destination and travel dates.
3. Search, compare and book flights, hotels, Airbnb accommodations, restaurants and activities.
4. Set a budget and compare available options according to the budget.
5. View and manage existing trips and bookings.
6. Select a payment method and complete a booking.

## Sprint 2

The second version will include improved availability checking, more detailed trip itineraries, advanced budget comparisons, saved payment methods, booking management and a graphical user interface instead of the console menu.

## Who builds what first

| Member | The part they build first |
|--------|---------------------------|
| Ansa | `User`, `Destination`, `Trip`, `TripPlanner` and the trip creation and management functionality. |
| Gilda | `Booking`, `BookableService`, `Transportation`, `Accommodation` and the booking, payment and budget comparison functionality. |
 Accommodation and the booking, payment and budget comparison functionality.