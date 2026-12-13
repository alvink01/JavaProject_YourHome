# Project Card – YourHome

## Team

**Team name:** The Fixers

| Name | GitHub username |
|------|-----------------|
| Alvin Komino | alvink01 |
| Rineld Delimeta | RineldD |


**Repository:** https://github.com/alvink01/JavaProject_YourHome

## The idea

YourHome is a Java console application for managing household service providers and their bookings. It allows users to create and view customers, service providers and bookings, as well as delete existing objects.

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
| Offer | Represents a price offer submitted by a provider in response to a service request. |

## Relationships

- **Hierarchy 1:** Abstract class Service with subclasses CleaningService, PlumbingService, and ElectricalService. The method each subclass does differently: calculatePrice(), which calculates the price according to the type of household service.

- **Enum:** Three enums are implemented:
  - `BookingStatus`: Pending, Confirmed, Cancelled.
  - `OfferStatus`: Pending, Accepted, Rejected.
  
  Each enum represents the current status of a booking, service request, or offer.

## Menu

At least four actions:

1.Create User – create a new customer object.

2.Show Users – display all registered customers.

3.Delete User – remove a customer object from the list.

4.Create Service Provider – create an independent service provider.

5.Show Service Providers – display all service providers.

6.Delete Service Provider – remove a provider object from the list.

7.Create Booking – create a booking by selecting a user and a service provider.

8.Show Bookings – display all existing bookings.

9.Delete Booking – remove a booking object from the list.

10.Exit - exits the program


## Sprint 2

What the finished program will do that this version will not, in one sentence:

Another abstract class gets added now differentiating each person that uses the app.
- **Hierarchy 2:** Abstract class Person with subclasses User, Provider, and Admin. The method each subclass does differently: getRole(), which returns the specific role of each person.

Also a user interface gets implemented into the app.

