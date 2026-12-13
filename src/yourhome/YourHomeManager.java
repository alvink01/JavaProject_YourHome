package yourhome;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Owns the lists of users, providers and bookings.
 * It is the only class that adds to or removes from them.
 */
public class YourHomeManager {
    private final List<User> users = new ArrayList<>();
    private final List<Provider> providers = new ArrayList<>();
    private final List<Booking> bookings = new ArrayList<>();

    // ---------- Read-only views ----------
    public List<User> getUsers() {
        return Collections.unmodifiableList(users);
    }

    public List<Provider> getProviders() {
        return Collections.unmodifiableList(providers);
    }

    public List<Booking> getBookings() {
        return Collections.unmodifiableList(bookings);
    }

    // ---------- Users ----------
    public void addUser(User user) {
        users.add(user);
    }

    /** Removes the user at the given index (0-based) and their bookings. */
    public boolean removeUser(int index) {
        if (index < 0 || index >= users.size()) {
            return false;
        }
        User removed = users.remove(index);
        bookings.removeIf(b -> b.getUser() == removed);
        return true;
    }

    // ---------- Providers ----------
    public void addProvider(Provider provider) {
        providers.add(provider);
    }

    /** Removes the provider at the given index (0-based) and their bookings. */
    public boolean removeProvider(int index) {
        if (index < 0 || index >= providers.size()) {
            return false;
        }
        Provider removed = providers.remove(index);
        bookings.removeIf(b -> b.getProvider() == removed);
        return true;
    }

    // ---------- Bookings ----------
    /**
     * Creates a booking and stores it.
     * @throws IllegalArgumentException if something about the request is invalid
     */
    public Booking createBooking(int userIndex, int providerIndex,
                                 Service service, LocalDate date, int hours) {
        if (users.isEmpty() || providers.isEmpty()) {
            throw new IllegalArgumentException("You need at least one user and one provider first.");
        }
        if (userIndex < 0 || userIndex >= users.size()
                || providerIndex < 0 || providerIndex >= providers.size()) {
            throw new IllegalArgumentException("Invalid selection.");
        }
        Provider provider = providers.get(providerIndex);
        if (!provider.isAvailable()) {
            throw new IllegalArgumentException("That provider is not available.");
        }
        if (hours <= 0) {
            throw new IllegalArgumentException("Hours must be positive.");
        }
        Booking booking = new Booking(users.get(userIndex), provider, service, date, hours);
        bookings.add(booking);
        return booking;
    }

    /** Removes the booking with the given ID. Returns true if one was found. */
    public boolean removeBooking(int id) {
        return bookings.removeIf(b -> b.getId() == id);
    }
}