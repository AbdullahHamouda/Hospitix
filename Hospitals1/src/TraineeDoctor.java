public class TraineeDoctor extends Doctor {
    private double salary;
    private String dateStart;
    private String dateEnd;
    public int getYear() {
        return year;
    }
    public void setYear(int year) {
        this.year = year;
    }
    private int year;
    
   
    public void getSalaryb(int x) {
        if (x==1) salary=salary*0.50;
        else salary = salary*0.75;
          
       
        
    }
    public int getSalary()
    {
        return (int)salary;
    }
    public void setSalary(int salary) {
        this.salary = salary;
    }
    public String getDateStart() {
        return dateStart;
    }
    public void setDateStart(String dateStart) {
        this.dateStart = dateStart;
    }
    public String getDateEnd() {
        return dateEnd;
    }
    public void setDateEnd(String dateEnd) {
        this.dateEnd = dateEnd;
    }
    public TraineeDoctor( String nameD, String addressD, String dateD, double salary, String dateStart,
            String dateEnd,int year) {
        super( nameD, addressD, dateD);
        this.salary = salary;
        this.dateStart = dateStart;
        this.dateEnd = dateEnd;
        Hospital.adddoctor(this);
        Hospital.addTraineeDoctor(this);
        getSalaryb(year);
    }
    @Override
    public String toString() {
        return super.toString() + " salary=" + salary + ", dateStart=" + dateStart + ", dateEnd=" + dateEnd 
                +  "]";
    }
    
}
