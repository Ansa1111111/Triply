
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

Triply is a travel planning and booking application that allows users to discover destinations, plan trips, compare flights, hotels, Airbnb accommodations, restaurants and sightseeing activities, and make reservations in one place. Users can set a travel budget, compare available options according to their budget, manage their expenses, and organize all their bookings and payment methods through one application.

Who uses it, and what they want to get done:

Travelers who want to organize their trips, discover destinations, find and compare travel services, make bookings and payments, manage their expenses, and organize their entire journey without using multiple applications.

## Classes

| Class | What it is responsible for |
|-------|----------------------------|
| `User` | Stores user information, account details, preferences and planned trips. |
| `Destination` | Stores destination information, location, descriptions and available attractions. |
| `TripPlanner` | Creates, organizes and manages the user's travel plans and itineraries. |
| `Trip` | Stores trip details, destination, travel dates, selected bookings and trip information. |
| `Booking` | Records reservations for flights, accommodation, restaurants and activities, including booking status and payment information. |
| `BookableService` | Abstract class that defines the common information and operations of bookable travel services, such as name, price and availability. |
| `Transportation` | Manages transportation options, including flights, prices, departure information and availability. |
| `Accommodation` | Manages accommodation options, including hotels and Airbnb stays, prices, locations and availability. |
| `Activity` | Manages sightseeing attractions, tours and recreational activities, including descriptions, prices and availability. |
| `Restaurant` | Stores restaurant information, including name, location, menus, price ranges and reservation availability. |
| `BudgetManager` | Manages the user's travel budget, calculates estimated expenses, compares service prices and helps users choose options that fit within their budget. |
| `PaymentMethod` | Enum that defines the available payment methods: credit card, debit card and PayPal. |
| `ServiceType` | Enum that identifies the different service categories: flights, hotels, Airbnb, restaurants, sightseeing and activities. |

## Relationships

- **Hierarchy:** Abstract class `BookableService` has subclasses `Transportation`, `Accommodation`, `Activity` and `Restaurant`. Each subclass implements its own `calculatePrice()` method according to the type of service.

- **Owns a list:** `User` holds a list of `Trip` objects and can add or remove trips. `Trip` holds a list of `Booking` objects and manages the reservations belonging to that trip.

- **Trip planning relationship:** `TripPlanner` works with `User`, `Destination` and `Trip` to create and organize personalized travel plans.

- **Budget relationship:** `BudgetManager` manages the budget of a `Trip`, calculates the total estimated cost of bookings, compares prices and checks whether selected services fit within the user's available budget.

- **Booking relationship:** `Booking` is associated with a `BookableService` and stores the selected service, reservation details, price and booking status.

- **Enum:** `ServiceType` identifies the type of each bookable service using the constants `FLIGHT`, `HOTEL`, `AIRBNB`, `RESTAURANT`, `SIGHTSEEING` and `ACTIVITY`.

- **Payment relationship:** Each `Booking` stores payment information and uses the `PaymentMethod` enum with the constants `CREDIT_CARD`, `DEBIT_CARD` and `PAYPAL`.

## Menu

1. Discover destinations and view available travel services.
2. Create a trip and select a destination and travel dates.
3. Search, compare and book flights and other transportation options.
4. Find hotels and Airbnb accommodations.
5. Discover restaurants, view menus and make reservations.
6. Discover sightseeing attractions, tours and activities.
7. Compare prices and available services.
8. Set a travel budget and compare options according to the available budget.
9. Make bookings and select a payment method.
10. View and manage existing trips and bookings.
11. Track estimated expenses and check the remaining travel budget.

## Sprint 2

The second version will include improved availability checking, more detailed trip itineraries, advanced budget comparisons, restaurant reservation management, activity scheduling, saved payment methods, booking management and a graphical user interface instead of the console menu.

## Who builds what first

| Member | The part they build first |
|--------|---------------------------|
| Ansa | `User`, `Destination`, `Trip`, `TripPlanner`, `BudgetManager` and the trip creation, destination selection and budget management functionality. |
| Gilda | `Booking`, `BookableService`, `Transportation`, `Accommodation`, `Activity`, `Restaurant`, `PaymentMethod`, `ServiceType` and the booking, service management and payment functionality. |
