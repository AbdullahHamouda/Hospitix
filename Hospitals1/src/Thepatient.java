public class Thepatient {
    private  int numP;
    private String nameP;
    private String addressP;
    private String dateP;
    private static int cont=0;
    public int getNumP() {
        return numP;
    }
    
    public String getNameP() {
        return nameP;
    }
    public void setNameP(String nameP) {
        this.nameP = nameP;
    }
    public String getAddressP() {
        return addressP;
    }
    public void setAddressP(String addressP) {
        this.addressP = addressP;
    }
    public String getDateP() {
        return dateP;
    }
    public void setDateP(String dateP) {
        this.dateP = dateP;
    }
    public Thepatient( String nameP, String addressP, String dateP) {
        this.numP = ++cont;
        this.nameP = nameP;
        this.addressP = addressP;
        this.dateP = dateP;
       
    }

    @Override
    public String toString() {
        return "Thepatient [numP=" + numP + ", nameP=" + nameP + ", addressP=" + addressP + ", dateP=" + dateP + "]";
    }

    public void setNumP(int numP) {
        this.numP = numP;
    }

    public static int getCont() {
        return cont;
    }

    public static void setCont(int cont) {
        Thepatient.cont = cont;
    }
  
}
