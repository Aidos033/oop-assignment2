public class Sport {
    private String Sportname;
    private String Sporttype;
    private int Maxathlete;

    public void setSport (String Sportname, String Sporttype, int Maxathlete) {
        System.out.println("\n----SPORT----");
        System.out.println("Sportname: " + Sportname);
        this.Sportname=Sportname;

        System.out.println("Sporttype: " + Sporttype);
        this.Sporttype=Sporttype;

        System.out.println("Maxathlete: " + Maxathlete);
        this.Maxathlete=Maxathlete;
    }
}