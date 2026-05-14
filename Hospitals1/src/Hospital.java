import java.util.*;
public class Hospital {
   private static ArrayList ambulanceDepartment = new ArrayList();
   private static  ArrayList in_kindSection=new ArrayList();
   private static ArrayList horacicDepartment = new ArrayList();
   private static ArrayList departmentOfSurgery=new ArrayList();
   private static ArrayList internalClinics = new ArrayList();
   private static ArrayList eyeClinics  = new ArrayList();
   private static ArrayList gastrointestinalClinics  = new ArrayList();
   private static ArrayList <Doctor> doctors = new ArrayList();
   private static ArrayList <DoctorP> doctorp = new ArrayList<DoctorP>();
   private static ArrayList<TraineeDoctor> traineeDoctor= new ArrayList<TraineeDoctor>();
   private static ArrayList<ProvenDoctor> provenDoctor = new ArrayList<ProvenDoctor>();
   private static ArrayList<Thepatient> patients = new ArrayList();
   private static ArrayList Archives= new ArrayList();
   private static ArrayList <PatientInternal> patientInternal = new ArrayList<PatientInternal>();
   private static ArrayList <PatientExternal> patientExternal= new ArrayList<PatientExternal>();
   private static ArrayList <InternalProcessing> internalProcessing = new ArrayList<InternalProcessing>();
   private static ArrayList numberOfDoctorsWithinAcertainPeriod=new ArrayList();
   private static ArrayList <PatientInternal> ambulanceDepartmentp = new ArrayList<PatientInternal>();
   private static  ArrayList<PatientInternal> in_kindSectionp=new ArrayList<PatientInternal>();
   private static ArrayList <PatientInternal> horacicDepartmentp = new ArrayList<PatientInternal>();
   private static ArrayList<PatientInternal> departmentOfSurgeryp=new ArrayList<PatientInternal>();
   private static ArrayList allPatientsDuringACertainPeriod=new ArrayList();
   private static ArrayList allPatientsBeingTreatedInADepartmentDuringASpecificPeriodOfTime = new ArrayList();
   private static ArrayList<InternalProcessing> p=new ArrayList<InternalProcessing>();
    private ArrayList<Doctor> doct=new ArrayList();
   public ArrayList getInternalClinics() {
       return internalClinics;
   }
   public void setInternalClinics(ArrayList internalClinics) {
       this.internalClinics = internalClinics;
   }
   public ArrayList getEyeClinics() {
       return eyeClinics;
   }
   public void setEyeClinics(ArrayList eyeClinics) {
       this.eyeClinics = eyeClinics;
   }
   public ArrayList getGastrointestinalClinics() {
       return gastrointestinalClinics;
   }
   public void setGastrointestinalClinics(ArrayList gastrointestinalClinics) {
       this.gastrointestinalClinics = gastrointestinalClinics;
   }
   public ArrayList getAmbulanceDepartment() {
      return ambulanceDepartment;
   }
   public void setAmbulanceDepartment(ArrayList ambulanceDepartment) {
      this.ambulanceDepartment = ambulanceDepartment;
   }
   public ArrayList getIn_kindSection() {
      return in_kindSection;
   }
   public void setIn_kindSection(ArrayList in_kindSection) {
      this.in_kindSection = in_kindSection;
   }
   public ArrayList getHoracicDepartment() {
      return horacicDepartment;
   }
   public void setHoracicDepartment(ArrayList horacicDepartment) {
      this.horacicDepartment = horacicDepartment;
   }
   public ArrayList getDepartmentOfSurgery() {
      return departmentOfSurgery;
   }
   public void setDepartmentOfSurgery(ArrayList departmentOfSurgery) {
      this.departmentOfSurgery = departmentOfSurgery;
   }
   public Hospital(ArrayList ambulanceDepartment, ArrayList in_kindSection, ArrayList horacicDepartment,
         ArrayList departmentOfSurgery,ArrayList internalClinics,ArrayList eyeClinics ,ArrayList gastrointestinalClinics ) {
      this.ambulanceDepartment = ambulanceDepartment;
      this.in_kindSection = in_kindSection;
      this.horacicDepartment = horacicDepartment;
      this.departmentOfSurgery = departmentOfSurgery;
      this.internalClinics=internalClinics;
      this.eyeClinics = eyeClinics;
      this.gastrointestinalClinics = gastrointestinalClinics;
   }
   public Hospital(){}
    
    public static ArrayList<InternalProcessing> getInternalProcessing() {
      return internalProcessing;
   }
   public static void setInternalProcessing(ArrayList <InternalProcessing> internalProcessing) {
      Hospital.internalProcessing = internalProcessing;
   }
   public static ArrayList <PatientInternal>getPatientInternal() {
      return patientInternal;
   }
   public static ArrayList<PatientExternal> getPatientExternal() {
      return patientExternal;
   }
   public ArrayList getDoctors() {
    return doctors;
     }
     public  ArrayList<DoctorP> getDoctorp() {
      return  doctorp ;
   }
   public  ArrayList<TraineeDoctor> getTraineeDoctor() {
      return traineeDoctor;
   }   
   public  ArrayList<ProvenDoctor> getProvenDoctor() {
      return provenDoctor;
  }
  public static ArrayList getArchives() {
      if(Archives.isEmpty())System.out.println("[]");
   return Archives;
   } 
   public static ArrayList getPatients() {
            return patients;
         }
      static void addambulanceDepartment(Object o)
      {
         ambulanceDepartment.add(o);
      }
      static void addin_kindSection(Object o)
      {
         in_kindSection.add(o);
      }
      static void addhoracicDepartment(Object o)
      {
         horacicDepartment.add(o);
      }
      static void adddepartmentOfSurgery(Object o)
      {
         departmentOfSurgery.add(o);
      }
      static void adddoctor(DoctorP o)
      {
      doctors.add(o);
      }
      static void adddoctor(ProvenDoctor o)
      {
      doctors.add(o);
      }
      static void adddoctor(TraineeDoctor o)
      {
      doctors.add(o);
      }
     
      static void addPatient(PatientInternal o)
      {
         patients.add(o);
      }
      static void addPatient(PatientExternal o)
      {
         patients.add(o);
      }
      static void addDoctorP(DoctorP o)
      {
         doctorp.add(o);
      }

      static void addTraineeDoctor(TraineeDoctor o)
      {
         traineeDoctor.add(o);
      }
      static void addprovendoctor(ProvenDoctor o)
      {
         provenDoctor.add(o);
      }
      static void addpatientExternal(PatientExternal o)
      {
         patientExternal.add(o);
      }
      static void addpatientInternal(PatientInternal o)
      {
         patientInternal.add(o);
      }
      static void addInternalClinics( Object o)
      {
         internalClinics.add(o);
      }
      static void addEyeClinics( Object o)
      {
         eyeClinics.add(o);
      }
      static void addGastrointestinalClinics( Object o)
      {
         gastrointestinalClinics.add(o);
      }
      static void salaryp()
      {
         for(int i=0; i<doctorp.size();i++)
         {  
            doctorp.get(i).setSalary(0);
            for(int j=0;j<patientInternal.size();j++)
         {   
          for(int k=0;k<patientInternal.get(j).getIntProc().size();k++)
          {    internalProcessing.clear();
               internalProcessing.addAll(patientInternal.get(j).getIntProc());
              for(int s=0;s<internalProcessing.get(k).getInP().size();s++)
              {   
               String name1 = doctorp.get(i).getNameD();
               String name2= internalProcessing.get(k).getInP().get(s).getNameD();
               
               if (name1.equals(name2)) 
               {
                   double d1= doctorp.get(i).getSalary();
                  double d2=(double)internalProcessing.get(k).getCost();
                  doctorp.get(i).setSalary((d2*0.5)+d1);
                  break;
               }
              }
            }
            
            for(int s=0; s<patientInternal.get(j).getExtProc().size(); s++) 
            {
               String name1 = doctorp.get(i).getNameD();
               String name2=patientInternal.get(j).getExtProc().get(s).getDoctor().getNameD();
               if (name1.equals(name2)) 
               {
                   double d1= doctorp.get(i).getSalary();
                  double d2=(double)patientInternal.get(j).getExtProc().get(s).getCost();
                  doctorp.get(i).setSalary((d2*0.5)+d1);
                  break;
               }
            }
            }
            for(int o =0;o<patientExternal.size();o++)
            {
               for(int s=0; s<patientExternal.get(o).getExtproc().size(); s++) 
               {
                  String name1 = doctorp.get(i).getNameD();
                  String name2=patientExternal.get(o).getExtproc().get(s).getDoctor().getNameD();
                  if (name1.equals(name2)) 
                  {
                      double d1= doctorp.get(i).getSalary();
                     double d2=(double)patientExternal.get(o).getExtproc().get(s).getCost();
                     doctorp.get(i).setSalary((d2*0.5)+d1);
                     break;
                  }
               }
            }
         }
      }
   
       void removeDoctor(String name){
          
          
            for (int i = 0; i <doctors.size();i++)
            {
               if ((doctors.get(i)).getNameD().equals(name)) {
                  Archives.add(doctors.get(i));
                   doctors.remove(i);
                   return;
               }
            
           
         } 
      }
      void removeDoctorP(String name)
         {  
               int i;
            for (i = 0; i <doctorp.size();i++)
            {
               if ((doctorp.get(i)).getNameD().equals(name)) {
                 removeDoctor(doctorp.get(i).getNameD());
                 doctorp.remove(i);
                 System.out.println("The removal has been done ");
                  return;
               }
            }
            if (i>=doctorp.size()) {
               System.out.println("The Archive is not found");
            }
         }
       void removeTraineeDoctor(String name)
          {
         int i;
         for(i=0;i<traineeDoctor.size();i++)
         {
         if ((traineeDoctor.get(i)).getNameD().equals(name)) {
            
            removeDoctor((traineeDoctor.get(i)).getNameD());
            traineeDoctor.remove(i);
            System.out.println("The removal has been done ");
            return;
         }
         }
         if (i>=traineeDoctor.size()) 
         {
            System.out.println("The Archive is not found");
         }
            
         }
         void removeprovenDoctor(String name)
         {
            int i;
         for(i=0;i<provenDoctor.size();i++)
         {
            if ((provenDoctor.get(i)).getNameD().equals(name)) {
              
               removeDoctor((provenDoctor.get(i)).getNameD());
                provenDoctor.remove(i);
                System.out.println("The removal has been done ");
               return;
            }
         }
         if (i>=provenDoctor.size()) {
            System.out.println("The Archive is not found");
         }
         }
         Scanner scanner = new Scanner(System.in);
         
         void installADoctorT(int index,ProvenDoctor o)
         {
            for(int i=0;i<doctors.size();i++)
            {
               if (doctors.get(i).getNumD()==index) {
                  doctors.set(i,o);
               }
            }
            
         }
          void installADoctor(String name)
          {    
           int i;
           for(i=0;i<traineeDoctor.size();i++)
           {
            if (traineeDoctor.get(i).getNameD().equals(name)) {
               System.out.println("Enter the training end date");
                  traineeDoctor.get(i).setDateEnd(scanner.nextLine());
                  System.out.println("enter numSection :");
                  int x=scanner.nextInt();
                  if (x<=4&&x>=1) {
                  ProvenDoctor p1=new ProvenDoctor((traineeDoctor.get(i)).getNameD(),(traineeDoctor.get(i)).getAddressD()
                  ,(traineeDoctor.get(i)).getDateD(),x,(traineeDoctor.get(i)).getSalary());
                  p1.setNumD((traineeDoctor.get(i)).getNumD());
                  int c=Doctor.getCont();
                  Doctor.setCont(--c);
                  provenDoctor.add( p1);
                  installADoctorT(traineeDoctor.get(i).getNumD(),p1);
                  doctors.remove(doctors.size()-1);
                  provenDoctor.remove(provenDoctor.size()-1);
                  System.out.println("the installing has been successfully completed  ");
                  return;}
                  else System.out.println("please enter num between 1 and 4 ");
            }
           }
            if (i>=traineeDoctor.size()) {
               System.out.println("is not found");
            }
          }
            int numDoctorP()
            {
            return doctorp.size();
            }
           
           public ArrayList getNumberOfDoctorsWithinAcertainPeriod() {
            return numberOfDoctorsWithinAcertainPeriod;
         }
         
           ArrayList addnumberOfDoctorsWithinAcertainPeriod(String dateStart,String dateEnd)
            {
               numberOfDoctorsWithinAcertainPeriod.clear();
               numberOfDoctorsWithinAcertainPeriod.addAll(provenDoctor);
               for(int i=0;i<doctorp.size();i++)
               {
                  if (((doctorp.get(i).getDatepanel()).compareTo(dateStart))>=0&&(dateEnd.compareTo((doctorp.get(i).getDatepanel())))>=0) {
                     numberOfDoctorsWithinAcertainPeriod.add(doctorp.get(i));
                  }
               }
               for(int i =0;i<traineeDoctor.size();i++)
               {
                  if (((traineeDoctor.get(i).getDateStart()).compareTo(dateStart))>=0&&(dateEnd.compareTo(traineeDoctor.get(i).getDateStart()))>=0
                  || ((traineeDoctor.get(i).getDateStart()).compareTo(dateStart))<=0&&(dateEnd.compareTo(traineeDoctor.get(i).getDateStart()))>=0 &&(traineeDoctor.get(i).getDateEnd().equals("-"))) {
                     numberOfDoctorsWithinAcertainPeriod.add(traineeDoctor.get(i));
                  }
               }
               return numberOfDoctorsWithinAcertainPeriod;
            }  
            void patienthisGraduation(int index,PatientInternal o)
            {
               for(int i=0;i<patientInternal.size();i++)
               if (patientInternal.get(i).getNumP()==index) {
                   patientInternal.set(i, o);
               }
               for(int i=0;i<patients.size();i++)
               if (patients.get(i).getNumP()==index) {
                   patients.set(i, o);
               }
              
            }
            
            void informationhisGraduation(String name)
            {
               for(int i =0 ;i<patientInternal.size();i++)
               {
                  if ((patientInternal.get(i)).getNameP().equals(name)) {
                     patientInternal.get(i).setHisGraduation(true);
                     System.out.println("enter date graduation :");
                     patientInternal.get(i).setDateGraduation(scanner.nextLine());
                     patienthisGraduation(patientInternal.get(i).getNumP(), patientInternal.get(i));
                     System.out.println("He was graduated");
                     return;
                  }
               }
               System.out.println("The patient not found");
            }
            
            void addintproc(String name)
            {  int i ;
               for ( i = 0; i <patientInternal.size(); i++)
               {
                  if ((patientInternal.get(i).getNameP().equals(name))&&!(patientInternal.get(i).getisHisGraduation())) {
                         patientInternal.get(i).getIntProc().add( addprocessing());
                         System.out.println("Processing added");
                      return;}   
                      
                 } 
               if (i>=patientInternal.size()) {
                  System.out.println("the patient is not found");
               }  }    
   
            InternalProcessing addprocessing()
            {
                    InternalProcessing procesing= new InternalProcessing();
                     System.out.println("enter the processing number  ");
                     int x=scanner.nextInt();
                     System.out.println("enter the date of the processing ");
                     String d=scanner.next();
                     System.out.println("enter the cost of the processing ");
                    int c=scanner.nextInt();
                    System.out.println("enter the num of the department (between 1 and 4 ) ");
                    int n=scanner.nextInt();
                    if (n<=4&&n>=1) {
                     System.out.println("enter number doctors");
                    int cnt=scanner.nextInt();
                    doct.clear();
                    for(int j=0;j<cnt;j++)
                    {
                       System.out.println("enter name doctor :");
                        String name1=scanner.next();
                       x:{  for(int s=0;s<doctorp.size();s++){
                           if (doctorp.get(s).getNameD().equals(name1)){
                              doct.add(doctorp.get(s));
                              break x; }}
                              for(int s=0;s<provenDoctor.size();s++){
                              if (provenDoctor.get(s).getNameD().equals(name1)) {
                                 doct.add(provenDoctor.get(s));
                                 break x;}}
                                 for(int s=0;s<traineeDoctor.size();s++){
                                 if (traineeDoctor.get(s).getNameD().equals(name1)) {
                                    doct.add(traineeDoctor.get(s));
                                    break x ;} }
                                 }
                     }         
                     if (!doct.isEmpty()) {
                        procesing = new InternalProcessing(x,d,c,n,doct);
                     }
                       else {System.out.println("the Doctor is not found"); 
                       addprocessing();  } } 
                       else{
                        System.out.println("please enter the num of the department (between 1 and 4 )");
                        addprocessing();
                       }
                         return procesing;
                   
                 
            }
                  ExternalProcessing addProc ()
                  {
                     ExternalProcessing p =new ExternalProcessing();
                     System.out.println("enter the processing number  ");
                     int x=scanner.nextInt();
                     System.out.println("enter the date of the processing ");
                     String d=scanner.next();
                     System.out.println("enter the cost of the processing ");
                    int c=scanner.nextInt();
                    System.out.println("enter the num of the clinic (between 1 and 3) ");
                    int n=scanner.nextInt();
                  
                       if (n>=1&&n<=4) {
                      System.out.println("enter name doctor :");
                        String name1=scanner.next();
                        int s;
                        for( s=0;s<doctorp.size();s++){
                           if (doctorp.get(s).getNameD().equals(name1)){
                              p=new ExternalProcessing(x,d,c,n,doctorp.get(s));
                              return p; }}
                              for( s=0;s<provenDoctor.size();s++){
                              if (provenDoctor.get(s).getNameD().equals(name1)) {
                                 p=new ExternalProcessing(x,d,c,n,provenDoctor.get(s));
                                 return p;}}
                                 for( s=0;s<traineeDoctor.size();s++){
                                 if (traineeDoctor.get(s).getNameD().equals(name1)) {
                                    p=new ExternalProcessing(x,d,c,n,traineeDoctor.get(s));
                                    return p ;} } 
                                
                                System.out.println("the Doctor is not found  "); 
                                addProc();}
                                else{
                                 System.out.println(" please enter the num of the clinic (between 1 and 3)");
                                 addProc();
                                }
                               return p;
     
                }
            
             
             
              
            void addExtproc(String name)
            {int i;
               for ( i = 0; i <patientExternal.size(); i++)
               {
                  if (patientExternal.get(i).getNameP().equals(name)) {
                     patientExternal.get(i).getExtproc().add(addProc());
                        return; }
                     
                  }
                  if (i>=patientExternal.size()) {
                     System.out.println("the patient is not found");
                  }     
               }
            
           
            static void addambulanceDepartmentp(PatientInternal o)
            {
               ambulanceDepartmentp.add(o);
            }
            static void addin_kindSectionp(PatientInternal o)
            {
               in_kindSectionp.add(o);
            }
            static void addhoracicDepartmentp(PatientInternal o)
            {
               horacicDepartmentp.add(o);
            }
            static void adddepartmentOfSurgeryp(PatientInternal o)
            {
               departmentOfSurgeryp.add(o);
            }
            public static ArrayList<PatientInternal> getAmbulanceDepartmentp() {
               return ambulanceDepartmentp;
            }
            public static ArrayList<PatientInternal> getIn_kindSectionp() {
               return in_kindSectionp;
            }
            public static ArrayList<PatientInternal> getHoracicDepartmentp() {
               return horacicDepartmentp;
            }
            public static ArrayList<PatientInternal> getDepartmentOfSurgeryp() {
               return departmentOfSurgeryp;
            }
          
            public ArrayList getAllPatientsDuringACertainPeriod() {
               return allPatientsDuringACertainPeriod;
            }
        void showAllPatientsDuringACertainPeriod(String dateStart, String dateEnd)
            {
               allPatientsDuringACertainPeriod.clear();
               for (int i=0; i<patientInternal.size();i++)
               {
                  if ((patientInternal.get(i).getDateGraduation()).compareTo(dateStart)>=0&&
                   (patientInternal.get(i).getDateGraduation()).compareTo(dateEnd)<=0) {
                     allPatientsDuringACertainPeriod.add(patientInternal.get(i));
                  }

               }
             if (allPatientsDuringACertainPeriod.isEmpty()) {
               System.out.println("The patient not found");
             }
            }
            void showAllTreatmentsThatThePatientUnderwent(String name)
            {
               for (int i = 0; i <patientExternal.size(); i++)
               {
                  if (patientExternal.get(i).getNameP().equals(name)&&!patientExternal.get(i).isHisAccept()) {
                     System.out.println(patientExternal.get(i).getExtproc());
                    return;
                  }
               }
               for(int i=0; i<patientInternal.size(); i++)
               {
                  if (patientInternal.get(i).getNameP().equals(name)) {
                     System.out.println(patientInternal.get(i).getIntProc());
                     System.out.println(patientInternal.get(i).getExtProc());
                        return;
                  }
               }
               System.out.println("The patient not found");
            }
            
          void showAllPatientsBeingTreatedInADepartmentDuringASpecificPeriodOfTime(int n,String dateStart,String dateEnd)
            {
               allPatientsBeingTreatedInADepartmentDuringASpecificPeriodOfTime.clear();
               switch (n) {
                  case 1:
                  for (int i=0; i<ambulanceDepartmentp.size();i++)
                  {
                     if (((ambulanceDepartmentp.get(i).getDateGraduation()).compareTo(dateStart)>=0
                        &&(ambulanceDepartmentp.get(i).getDateGraduation()).compareTo(dateEnd)>=0)
                        ||(ambulanceDepartmentp.get(i).getDateGraduation()).equals("-"))
                       {
                       if (ambulanceDepartmentp.get(i).getIntProc().get(ambulanceDepartmentp.get(i).getIntProc().size()-1).getNumIn()==1) {
                        allPatientsBeingTreatedInADepartmentDuringASpecificPeriodOfTime.add(ambulanceDepartmentp.get(i));}}}
                     
                        
                     break;
               case 2 :
               for (int i=0; i<in_kindSectionp.size(); i++) 
               {
                  if (( (in_kindSectionp.get(i).getDateGraduation()).compareTo(dateStart)>=0
                     &&(in_kindSectionp.get(i).getDateGraduation()).compareTo(dateEnd)>=0)
                     ||(in_kindSectionp.get(i).getDateGraduation()).equals("-"))
                 {if (in_kindSectionp.get(i).getIntProc().get(in_kindSectionp.get(i).getIntProc().size()-1).getNumIn()==2) {
                     allPatientsBeingTreatedInADepartmentDuringASpecificPeriodOfTime.add(in_kindSectionp.get(i));
                  }}
               }
               break;
               case 3 :
               for(int i=0; i<horacicDepartmentp.size();i++)
               {
                  if (((horacicDepartmentp.get(i).getDateGraduation()).compareTo(dateStart)>=0
                     &&(horacicDepartmentp.get(i).getDateGraduation()).compareTo(dateEnd)>=0)
                     ||(horacicDepartmentp.get(i).getDateGraduation()).equals("-"))
                   {
                    if ((horacicDepartmentp.get(i).getIntProc().get(horacicDepartmentp.get(i).getIntProc().size()-1).getNumIn()==3)) {
                     allPatientsBeingTreatedInADepartmentDuringASpecificPeriodOfTime.add(horacicDepartmentp.get(i));}
                  }
               }
               break;
               case 4 :
               for(int i=0;i<departmentOfSurgeryp.size();i++)
               {
                  if (((departmentOfSurgeryp.get(i).getDateGraduation().compareTo(dateStart) >=0)
                     &&(departmentOfSurgeryp.get(i).getDateGraduation().compareTo(dateEnd) >=0))
                     ||(departmentOfSurgeryp.get(i).getDateGraduation()).equals("-"))
                  {
                     if (departmentOfSurgeryp.get(i).getIntProc().get(departmentOfSurgeryp.get(i).getIntProc().size()-1).getNumIn()==4) {          
                     allPatientsBeingTreatedInADepartmentDuringASpecificPeriodOfTime.add(departmentOfSurgeryp.get(i)); }
                  }
               }
               
                  break;
                  default:
                  System.out.println("please enter num of the department 1 to 4 :");
                     break;
               }
                     if (allPatientsBeingTreatedInADepartmentDuringASpecificPeriodOfTime.isEmpty())
                     {
                        System.out.println("The patient not found");
                     }
            } 
            ArrayList <PatientExternal>patientExternalsAccept=new ArrayList<PatientExternal>();
            void patienthisAccept(int index,PatientInternal o)
            {
               for(int i=0;i<patients.size();i++)
               if (patients.get(i).getNumP()==index) {
                   patients.set(i, o);
               }
            }
         void addpataientOnHospital (String name)
         { 
            for(int i=0;i<patientExternal.size();i++)
            {
               if (patientExternal.get(i).getNameP().equals(name)) {
                  p.clear();
                  System.out.println("enter dateAccept :");
                  patientExternal.get(i).setDateAccept(scanner.nextLine());
                  patientExternal.get(i).setHisAccept(true);
                  PatientInternal p1 =new PatientInternal ((patientExternal.get(i).getNameP()),( patientExternal.get(i).getAddressP()),
               (patientExternal.get(i).getDateP()), p , (patientExternal.get(i).getExtproc()) ,false, "-");
               p1.setNumP(patientExternal.get(i).getNumP());
               int x=Thepatient.getCont();
               Thepatient.setCont(--x);
                patienthisAccept(patientExternal.get(i).getNumP(),p1);
                patients.remove(patients.size() - 1);
                patientInternal.remove(patientInternal.size()-1);
               
               }
            }
         }
       
         public ArrayList<PatientExternal> getPatientExternalsAccept() {
            return patientExternalsAccept;
         }
       
         public ArrayList getAllPatientsBeingTreatedInADepartmentDuringASpecificPeriodOfTime() {
            return allPatientsBeingTreatedInADepartmentDuringASpecificPeriodOfTime;
         }
        
}
 
