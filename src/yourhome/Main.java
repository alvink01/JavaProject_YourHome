package yourhome;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final YourHomeManager manager = new YourHomeManager();

    public static void main(String[] args) {
        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt("Choose an option: ");
            switch (choice) {
                case 1 -> createUser();
                case 2 -> showUsers();
                case 3 -> deleteUser();
                case 4 -> createProvider();
                case 5 -> showProviders();
                case 6 -> deleteProvider();
                case 7 -> createBooking();
                case 8 -> showBookings();
                case 9 -> deleteBooking();
                case 10 -> {
                    System.out.println("Goodbye!");
                    running = false;
                }
                default -> System.out.println("Invalid option, try again.");
            }
        }
    }

    private static void printMenu() {
        System.out.println("\n===== YourHome =====");
        System.out.println("1. Create User");
        System.out.println("2. Show Users");
        System.out.println("3. Delete User");
        System.out.println("4. Create Service Provider");
        System.out.println("5. Show Service Providers");
        System.out.println("6. Delete Service Provider");
        System.out.println("7. Create Booking");
        System.out.println("8. Show Bookings");
        System.out.println("9. Delete Booking");
        System.out.println("10. Exit");
    }

    // ---------- Users ----------
    private static void createUser() {
        String name = readLine("Name: ");
        String email = readLine("Email: ");
        String password = readLine("Password: ");
        String address = readLine("Address: ");
        manager.addUser(new User(name, email, password, address));
        System.out.println("User created.");
    }

    private static void showUsers() {
        List<User> users = manager.getUsers();
        if (users.isEmpty()) {
            System.out.println("No users registered.");
            return;
        }
        for (int i = 0; i < users.size(); i++) {
            System.out.println((i + 1) + ". " + users.get(i));
        }
    }

    private static void deleteUser() {
        if (manager.getUsers().isEmpty()) {
            System.out.println("No users to delete.");
            return;
        }
        showUsers();
        int index = readInt("Number of user to delete: ") - 1;
        if (manager.removeUser(index)) {
            System.out.println("User deleted (and their bookings).");
        } else {
            System.out.println("Invalid number.");
        }
    }

    // ---------- Providers ----------
    private static void createProvider() {
        String name = readLine("Name: ");
        String email = readLine("Email: ");
        String password = readLine("Password: ");
        String address = readLine("Address: ");
        String skills = readLine("Skills: ");
        int experience = readInt("Years of experience: ");
        boolean available = readLine("Available? (y/n): ").equalsIgnoreCase("y");
        double rate = readDouble("Hourly rate: ");
        manager.addProvider(new Provider(name, email, password, address,
                skills, experience, available, rate));
        System.out.println("Provider created.");
    }

    private static void showProviders() {
        List<Provider> providers = manager.getProviders();
        if (providers.isEmpty()) {
            System.out.println("No providers registered.");
            return;
        }
        for (int i = 0; i < providers.size(); i++) {
            System.out.println((i + 1) + ". " + providers.get(i));
        }
    }

    private static void deleteProvider() {
        if (manager.getProviders().isEmpty()) {
            System.out.println("No providers to delete.");
            return;
        }
        showProviders();
        int index = readInt("Number of provider to delete: ") - 1;
        if (manager.removeProvider(index)) {
            System.out.println("Provider deleted (and their bookings).");
        } else {
            System.out.println("Invalid number.");
        }
    }

    // ---------- Bookings ----------
    private static void createBooking() {
        if (manager.getUsers().isEmpty() || manager.getProviders().isEmpty()) {
            System.out.println("You need at least one user and one provider first.");
            return;
        }
        showUsers();
        int u = readInt("Select user number: ") - 1;
        showProviders();
        int p = readInt("Select provider number: ") - 1;

        System.out.println("Service type: 1) Cleaning  2) Plumbing  3) Electrical");
        Service service;
        switch (readInt("Choose: ")) {
            case 1 -> service = new CleaningService();
            case 2 -> service = new PlumbingService();
            case 3 -> service = new ElectricalService();
            default -> {
                System.out.println("Invalid service.");
                return;
            }
        }

        LocalDate date;
        try {
            date = LocalDate.parse(readLine("Date (YYYY-MM-DD): "));
        } catch (DateTimeParseException e) {
            System.out.println("Invalid date format.");
            return;
        }
        int hours = readInt("Hours: ");

        try {
            Booking booking = manager.createBooking(u, p, service, date, hours);
            System.out.println("Booking created:\n" + booking);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    private static void showBookings() {
        List<Booking> bookings = manager.getBookings();
        if (bookings.isEmpty()) {
            System.out.println("No bookings yet.");
            return;
        }
        bookings.forEach(System.out::println);
    }

    private static void deleteBooking() {
        if (manager.getBookings().isEmpty()) {
            System.out.println("No bookings to delete.");
            return;
        }
        showBookings();
        int id = readInt("Booking ID to delete: ");
        System.out.println(manager.removeBooking(id) ? "Booking deleted." : "No booking with that ID.");
    }

    // ---------- Input helpers ----------
    private static String readLine(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    private static int readInt(String prompt) {
        while (true) {
            try {
                return Integer.parseInt(readLine(prompt));
            } catch (NumberFormatException e) {
                System.out.println("Please enter a whole number.");
            }
        }
    }

    private static double readDouble(String prompt) {
        while (true) {
            try {
                return Double.parseDouble(readLine(prompt));
            } catch (NumberFormatException e) {
                System.out.println("Please enter a number (e.g. 12.5).");
            }
        }
    }
}