import java.util.ArrayList;

public class InternalProcessing extends Processing {
    private int numIn;
   private ArrayList <Doctor>inP= new ArrayList<Doctor>();
    public int getNumIn() {
        return numIn;
    }
    public void setNumIn(int numIn) {
        this.numIn = numIn;
    }
    public ArrayList<Doctor> getInP() {
        return inP;
    }
    public void setInP(ArrayList<Doctor> inP) {
        this.inP = inP;
    }
    public  InternalProcessing (){}
    
    public InternalProcessing(int num , String date, int cost, int numIn, ArrayList <Doctor> inP) {
        super( num ,date, cost);
        this.numIn = numIn;
        this.inP = inP;
       
    }
    @Override
    public String toString() {
        return super.toString() + "InternalProcessing [numIn=" + numIn + ", inP=" + inP + "]";
    }

}
