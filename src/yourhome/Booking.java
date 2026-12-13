package yourhome;

import java.time.LocalDate;

public class Booking {
    private static int nextId = 1;

    private final int id;
    private final User user;
    private final Provider provider;
    private final Service service;
    private final LocalDate date;
    private final int hours;
    private final double cost;
    private BookingStatus status;

    public Booking(User user, Provider provider, Service service, LocalDate date, int hours) {
        this.id = nextId++;
        this.user = user;
        this.provider = provider;
        this.service = service;
        this.date = date;
        this.hours = hours;
        this.cost = service.calculatePrice(provider.getHourlyRate(), hours);
        this.status = BookingStatus.PENDING;
    }

    public int getId() { return id; }
    public User getUser() { return user; }
    public Provider getProvider() { return provider; }
    public Service getService() { return service; }
    public LocalDate getDate() { return date; }
    public int getHours() { return hours; }
    public double getCost() { return cost; }
    public BookingStatus getStatus() { return status; }
    public void setStatus(BookingStatus status) { this.status = status; }

    @Override
    public String toString() {
        return "Booking #" + id + " | " + service + " | User: " + user.getName()
                + " | Provider: " + provider.getName()
                + " | Date: " + date + " | Hours: " + hours
                + " | Cost: " + String.format("%.2f", cost)
                + " | Status: " + status;
    }
}