package yourhome;

public class Provider extends Person {
    private String skills;
    private int experienceYears;
    private boolean available;
    private double hourlyRate;

    public Provider(String name, String email, String password, String address,
                    String skills, int experienceYears, boolean available, double hourlyRate) {
        super(name, email, password, address);
        this.skills = skills;
        this.experienceYears = experienceYears;
        this.available = available;
        this.hourlyRate = hourlyRate;
    }

    @Override
    public String getRole() {
        return "Provider";
    }

    public String getSkills() { return skills; }
    public void setSkills(String skills) { this.skills = skills; }

    public int getExperienceYears() { return experienceYears; }
    public void setExperienceYears(int experienceYears) { this.experienceYears = experienceYears; }

    public boolean isAvailable() { return available; }
    public void setAvailable(boolean available) { this.available = available; }

    public double getHourlyRate() { return hourlyRate; }
    public void setHourlyRate(double hourlyRate) { this.hourlyRate = hourlyRate; }

    @Override
    public String toString() {
        return super.toString() + " | Skills: " + skills
                + " | Experience: " + experienceYears + " yrs"
                + " | Available: " + (available ? "Yes" : "No")
                + " | Rate: " + String.format("%.2f", hourlyRate) + "/h";
    }
}