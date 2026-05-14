
public class Doctor {
    private  int numD;
    private String nameD;
    private String addressD;
    private String dateD;
    private static int cont=0;
     public void setNumD(int numD) {
        this.numD = numD;
    }
    public int getNumD() {
        return numD;
    }
   
    public String getNameD() {
        return nameD;
    }
    public void setNameD(String nameD) {
        this.nameD = nameD;
    }
    public String getAddressD() {
        return addressD;
    }
    public void setAddressD(String addressD) {
        this.addressD = addressD;
    }
    public String getDateD() {
        return dateD;
    }
    public void setDateD(String dateD) {
        this.dateD = dateD;
    }
    public Doctor( String nameD, String addressD, String dateD) {
        this.numD = ++cont;
        this.nameD = nameD;
        this.addressD = addressD;
        this.dateD = dateD;
        
    }

    @Override
    public String toString() {
        return "Doctor [numD = " + numD + ", nameD = " + nameD + ", addressD = " + addressD + ", dateD = " + dateD ;
    }
    public static int getCont() {
        return cont;
    }
    public static void setCont(int cont) {
        Doctor.cont = cont;
    }
    
    
}
