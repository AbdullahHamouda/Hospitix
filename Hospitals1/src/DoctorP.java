
public class DoctorP extends Doctor{
    private double salary;
    private String datepanel ;
    public double getSalary() {
        return (salary);
    }
    public void setSalary(double salary) {
        this.salary = salary;
    }
    public String getDatepanel() {
        return datepanel;
    }
    public void setDatepanel(String datepanel) {
        this.datepanel = datepanel;
    }
    public DoctorP( String nameD, String addressD, String dateD,  String datepanel) {
        super(nameD, addressD, dateD);
        this.datepanel = datepanel;
        Hospital.adddoctor(this);
        Hospital.addDoctorP(this);
    }
    

    
    @Override
    public String toString() {
        return super.toString() +" salary=" + salary + ", datepanel=" + datepanel +  "]";
    }
   
    
}
