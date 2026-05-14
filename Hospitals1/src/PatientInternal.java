import java.util.ArrayList;

public class PatientInternal extends Thepatient {
    private ArrayList<InternalProcessing> intProc=new ArrayList<InternalProcessing>();
     private  ArrayList <ExternalProcessing> extProc=new ArrayList<ExternalProcessing>();
   
     private boolean  hisGraduation;
     private String dateGraduation;
    public ArrayList<InternalProcessing>  getIntProc() {
        return intProc;
    }
    public void setIntProc(ArrayList<InternalProcessing>  intProc) {
        this.intProc = intProc;
    }
    public ArrayList <ExternalProcessing> getExtProc() {
        return extProc;
    }
    public void setExtProc(ArrayList <ExternalProcessing>extProc) {
        this.extProc = extProc;
    }
    public boolean getisHisGraduation() {
        return hisGraduation;
    }
    public void setHisGraduation(boolean hisGraduation) {
        this.hisGraduation = hisGraduation;
    }
    public String getDateGraduation() {
        return dateGraduation;
    }
    public void setDateGraduation(String dateGraduation) {
        this.dateGraduation = dateGraduation;
    }
    public PatientInternal( String nameP, String addressP, String dateP, ArrayList <InternalProcessing>intProc, ArrayList <ExternalProcessing>extProc,
            boolean hisGraduation, String dateGraduation) {
        super( nameP, addressP, dateP);
        this.intProc = intProc;
        this.extProc = extProc;
        this.hisGraduation = hisGraduation;
        this.dateGraduation = dateGraduation;
        for(int i=0; i<intProc.size(); i++)
        {
           int x = intProc.get(i).getNumIn();
           switch (x) {
            case 1:
                Hospital.addambulanceDepartmentp(this);
                Hospital.addambulanceDepartment(this);
                break;
            case 2:
            Hospital. addin_kindSectionp(this);
            Hospital. addin_kindSection(this);
            break;
            case 3 :
            Hospital.addhoracicDepartmentp(this);
            Hospital.addhoracicDepartment(this);
            break;
            case 4 :
            Hospital.adddepartmentOfSurgeryp(this);
            Hospital.adddepartmentOfSurgery(this);
            break;
        
           }
        }
        Hospital.addPatient(this);
        Hospital.addpatientInternal(this);
    }
  
    @Override
    public String toString() {
        return super.toString() + " [intProc=" + intProc+
     ", extProc=" + extProc + ", hisGraduation=" + hisGraduation
                + ", dateGraduation=" + dateGraduation +  "]";
    }

}
