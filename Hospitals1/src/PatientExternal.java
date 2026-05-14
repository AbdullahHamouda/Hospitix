import java.util.ArrayList;

public class PatientExternal extends Thepatient {
    private  ArrayList <ExternalProcessing>extproc=new ArrayList();
    private boolean hisAccept;
    private String dateAccept;
    public ArrayList <ExternalProcessing> getExtproc() {
        return extproc;
    }
    public void setExtproc(ArrayList <ExternalProcessing> extproc) {
        this.extproc = extproc;
    }
    public boolean isHisAccept() {
        return hisAccept;
    }
    public void setHisAccept(boolean hisAccept) {
        this.hisAccept = hisAccept;
    }
    public String getDateAccept() {
        return dateAccept;
    }
    public void setDateAccept(String dateAccept) {
        this.dateAccept = dateAccept;
    }
    public PatientExternal( String nameP, String addressP, String dateP, ArrayList <ExternalProcessing>extproc, boolean hisAccept,
            String dateAccept) {
        super( nameP, addressP, dateP);
        this.extproc = extproc;
        this.hisAccept = hisAccept;
        this.dateAccept = dateAccept;
        for(int i = 0; i < extproc.size(); i++)
        {   
            int x=extproc.get(i).getNumEx();
            switch (x) {
                case 1:
                    Hospital.addInternalClinics(this);
                    break;
                case 2 :
                Hospital.addEyeClinics(this);
                break;
                case 3 :
                Hospital.addGastrointestinalClinics(this);
                break;
            }}
        Hospital.addPatient(this);
        Hospital.addpatientExternal(this);
    }
    @Override
    public String toString() {
        return super.toString() + " [extproc=" + extproc + ", hisAccept=" + hisAccept + ", dateAccept=" + dateAccept
                +  "]";
    }
    
}
