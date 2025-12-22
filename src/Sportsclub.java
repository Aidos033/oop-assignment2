public class Sportsclub {
    private String clubName;
    private String clubaddres;
    private String clubphone;
    public void setClub (String clubName, String clubaddress,String clubphone) {
        System.out.println("\n----SPORTSCLUB----");
        System.out.println("clubName: "+clubName);
        this.clubName=clubName;
        System.out.println("clubaddres: "+clubaddress);
        this.clubaddres=clubaddress;
        System.out.println("clubphone: "+clubphone);
        this.clubphone=clubphone;
    }

}
