public class Athlete {
    
    private String fullname, gender, sport;
    private int age, height, mass;
    private float experienceYears;
    public int getAge() {return age;}
    public int getHeight (){return height;}
    public int getMass() {return mass;}
    public float getExperienceYears() {return experienceYears;}
    public void setAthlete(String fullname, String gender, String sport, int age, int height, int mass, float experienceYears) {
        System.out.println("\n----INFORMATION OF THE ATHLETES----");
        System.out.println("fullname: " + fullname);
        this.fullname = fullname;
        System.out.println("gender: " + gender);
        this.gender = gender;
        System.out.println("sport: " + sport);
        this.sport = sport;
        System.out.println("age: " + age);
        this.age = age;
        System.out.println("height: " + height);
        this.height = height;
        System.out.println("mass: " + mass);
        this.mass = mass;
        System.out.println("experienceYears: " + experienceYears);
        this.experienceYears = experienceYears;
    }

    public void setAthlete2(String fullname, String gender, String sport, int age, int height, int mass, float experienceYears) {
        System.out.println("\n----INFORMATION OF THE SECOND ATHLETES----");
        System.out.println("fullname: " + fullname);
        this.fullname = fullname;
        System.out.println("gender: " + gender);
        this.gender = gender;
        System.out.println("sport: " + sport);
        this.sport = sport;
        System.out.println("age: " + age);
        this.age = age;
        System.out.println("height: " + height);
        this.height = height;
        System.out.println("mass: " + mass);
        this.mass = mass;
        System.out.println("experienceYears: " + experienceYears);
        this.experienceYears = experienceYears;

    }
}
