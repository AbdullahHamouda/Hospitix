public class ProvenDoctor extends Doctor {
    private int numSection;
    private int salary;
    
    
    public int getNumSection() {
        return numSection;
    }
    public void setNumSection(int numSection) {
        this.numSection = numSection;
    }
    public  int getSalary() {
        return salary;
    }
    public void setSalary(int salary) {
        this.salary = salary;
    }
    public ProvenDoctor( String nameD, String addressD, String dateD, int numSection, int salary) {
        super( nameD, addressD, dateD);
        this.numSection = numSection;
        this.salary = salary;
        
        switch (numSection) {
            case 1:
            Hospital.addambulanceDepartment(this);
                break;
             case 2 :
             Hospital.addin_kindSection(this);   
             break;
             case 3 :
             Hospital.addhoracicDepartment(this);
             break;
             case 4 :
             Hospital.adddepartmentOfSurgery(this);
             break;
                
             }
           
             Hospital.adddoctor(this);
             Hospital.addprovendoctor(this);
          
       
    }
    
    @Override
    public String toString() {
        return super.toString()+"  numSection = " + numSection + ", salary =" + salary 
                + "]";
    }   
}
