# Project Card – YourHome

## Team

**Team name:** The Fixers

| Name | GitHub username |
|------|-----------------|
| Rineld Delimeta | RineldD |
| Alvin Komino | alvink01 |

**Repository:** https://github.com/alvink01/JavaProject

## The idea

YourHome is a House Management System that connects users with service providers who can help them with household tasks and maintenance. Users can book services, submit service requests, receive offers from providers, and manage their bookings.

**Who uses it, and what they want to get done:**

- **Users:** People who need household services and want to find providers, book services, and manage their requests.
- **Providers:** Professionals who want to offer their services, respond to service requests, and submit price offers.
- **Administrators:** People who manage users, providers, bookings, and service requests.

## Classes

| Class | What it is responsible for, in one sentence |
|-------|---------------------------------------------|
| User | Stores user information, including name, email, password, and address. |
| Admin | Stores administrator information and login credentials. |
| Provider | Stores service provider information, including skills, experience, availability, and hourly rate. |
| Booking | Represents a service booking made by a user with a provider, including date, hours, cost, and status. |
| Ticket | Represents a household service request submitted by a user, including its description, category, date, and offers. |
| Offer | Represents a price offer submitted by a provider in response to a service request. |

## Relationships

- **Hierarchy 1:** Abstract class Person with subclasses User, Provider, and Admin. The method each subclass does differently: getRole(), which returns the specific role of each person.

- **Hierarchy 2:** Abstract class Service with subclasses CleaningService, PlumbingService, and ElectricalService. The method each subclass does differently: calculatePrice(), which calculates the price according to the type of household service.
- **Enum:** Three enums are implemented:
  - `BookingStatus`: Pending, Confirmed, Cancelled.
  - `TicketStatus`: Open, InProgress, Closed.
  - `OfferStatus`: Pending, Accepted, Rejected.
  
  Each enum represents the current status of a booking, service request, or offer.

## Menu

At least four actions:

1. Register and log in as a user or service provider.
2. Browse available service providers and view their information.
3. Create and manage household service bookings.
4. Submit household service requests (tickets).
5. Submit, accept, and reject provider offers.
6. Manage users, providers, bookings, and tickets through the administrator dashboard.
