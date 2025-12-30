import java.util.Objects;

public abstract class Athlete {

    protected String fullname;
    protected String gender;
    protected String sport;
    protected int age;
    protected int height;
    protected int mass;
    protected float experienceYears;

    public Athlete(String fullname, String gender, String sport,
                   int age, int height, int mass, float experienceYears) {
        this.fullname = fullname;
        this.gender = gender;
        this.sport = sport;
        this.age = age;
        this.height = height;
        this.mass = mass;
        this.experienceYears = experienceYears;
    }

    public String getFullname() {
        return fullname;
    }

    public int getAge() {
        return age;
    }

    public int getHeight() {
        return height;
    }

    public int getMass() {
        return mass;
    }

    public float getExperienceYears() {
        return experienceYears;
    }

    // абстрактный метод
    public abstract String getLevel();

    @Override
    public String toString() {
        return "Athlete{" +
                "fullname='" + fullname + '\'' +
                ", gender='" + gender + '\'' +
                ", sport='" + sport + '\'' +
                ", age=" + age +
                ", height=" + height +
                ", mass=" + mass +
                ", experienceYears=" + experienceYears +
                ", level='" + getLevel() + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Athlete)) return false;
        Athlete athlete = (Athlete) o;
        return age == athlete.age &&
                height == athlete.height &&
                mass == athlete.mass &&
                Float.compare(athlete.experienceYears, experienceYears) == 0 &&
                Objects.equals(fullname, athlete.fullname);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fullname, age, height, mass, experienceYears);
    }
}
