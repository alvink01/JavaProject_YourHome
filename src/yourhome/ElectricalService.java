package yourhome;

public class ElectricalService extends Service {
    private static final double SAFETY_FEE = 15.0;
    private static final double SKILL_MULTIPLIER = 1.3;

    public ElectricalService() {
        super("Electrical");
    }

    @Override
    public double calculatePrice(double hourlyRate, int hours) {
        return hourlyRate * hours * SKILL_MULTIPLIER + SAFETY_FEE;
    }
}