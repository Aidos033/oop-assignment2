public class ProfessionalAthlete extends Athlete {

    public ProfessionalAthlete(String fullname, String gender, String sport,
                               int age, int height, int mass, float experienceYears) {
        super(fullname, gender, sport, age, height, mass, experienceYears);
    }

    @Override
    public String getLevel() {
        return "Professional";
    }
}
