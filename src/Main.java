import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Sport sport = new Sport();
        sport.setSport("Water polo", "Team sport", 11);
        Athlete athlete = new Athlete();
        athlete.setAthlete("Aidos Zholmyrzayev", "man", "Water polo", 17, 176, 85, 10.5f);
        Sportsclub sc = new Sportsclub();
        sc.setClub(" <Dostyq> swimming pool of the Youth Sports School for Water Sports " , "Mangilik el street , 6 " , "+7(7132)41-60-69" )  ;
        Athlete athlete2 = new Athlete();
        athlete2.setAthlete2("Islam Bazarbai" , "man", "Water polo", 17, 174, 67, 5.6f);
        comparison(athlete, athlete2);
    }


        public static void comparison(Athlete first, Athlete second) {
            System.out.println("\n----COMPARISON OF TWO ATHLETES----");
            System.out.print("comparison of two athletes age: ");
            if (first.getAge() > second.getAge()) System.out.println("First athlete older than second athlete");
            else if (first.getAge() < second.getAge()) System.out.println("Second athlete older than first athlete");
             else System.out.println("athletes of the same age");

            System.out.print("comparison of two athletes height: ");
            if (first.getHeight() >  second.getHeight() ) System.out.println("the first athlete is taller than the second");
            else if (first.getHeight() < second.getHeight()) System.out.println("the second athlete is taller than the first");
            else System.out.println("the athletes' heights are the same");

            System.out.print("comparison of two athletes mass: ");
            if (first.getMass() > second.getMass() ) System.out.println("the first athlete's weight is greater than the second's");
            else if (first.getMass() < second.getMass()) System.out.println("the first athlete's weight is less than the second's");
            else System.out.println("the athletes' weights are the same");

            System.out.print("comparison of two athletes experience years: ");
            if (first.getExperienceYears() > second.getExperienceYears()) System.out.println("the first athlete has more experience than the second");
            else if (first.getExperienceYears() < second.getExperienceYears()) System.out.println("the second athlete has more experience than the first");
            else System.out.println("the athletes' experience are the same");
        }
}

