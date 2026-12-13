package yourhome;

public class PlumbingService extends Service {
    private static final double CALL_OUT_FEE = 25.0;
    private static final double SKILL_MULTIPLIER = 1.2;

    public PlumbingService() {
        super("Plumbing");
    }

    @Override
    public double calculatePrice(double hourlyRate, int hours) {
        return hourlyRate * hours * SKILL_MULTIPLIER + CALL_OUT_FEE;
    }
}