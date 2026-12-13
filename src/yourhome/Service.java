package yourhome;

public abstract class Service {
    private String name;

    public Service(String name) {
        this.name = name;
    }

    public String getName() { return name; }

    // Each subclass calculates the price differently
    public abstract double calculatePrice(double hourlyRate, int hours);

    @Override
    public String toString() {
        return name;
    }
}