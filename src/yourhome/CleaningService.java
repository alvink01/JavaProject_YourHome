package yourhome;

public class CleaningService extends Service {
    private static final double SUPPLIES_FEE = 10.0;

    public CleaningService() {
        super("Cleaning");
    }

    @Override
    public double calculatePrice(double hourlyRate, int hours) {
        return hourlyRate * hours + SUPPLIES_FEE;
    }
}