public class Sport {

    private String name;
    private String type;
    private int maxAthletes;

    public Sport(String name, String type, int maxAthletes) {
        this.name = name;
        this.type = type;
        this.maxAthletes = maxAthletes;
    }

    @Override
    public String toString() {
        return "Sport{" +
                "name='" + name + '\'' +
                ", type='" + type + '\'' +
                ", maxAthletes=" + maxAthletes +
                '}';
    }
}
