public class ExternalProcessing extends Processing{
    private int numEx;
    private  Doctor doctor;
   public ExternalProcessing() {
     }  
    
public int getNumEx() {
       return numEx;
   }
   public void setNumEx(int numEx) {
       this.numEx = numEx;
   }
   public Doctor getDoctor() {
       return doctor;
   }
   public void setDoctor(Doctor doctor) {
       this.doctor = doctor;
   }
   public ExternalProcessing( int num ,String date, int cost, int numEx, Doctor doctor) {
       super(  num ,date, cost);
       this.numEx = numEx;
       this.doctor = doctor;
   }
@Override
public String toString() {
    return super.toString() +"numEx=" + numEx + ", doctor=" + doctor + "]";
}
}
