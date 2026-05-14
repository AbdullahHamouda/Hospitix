
import java.util.*;
public class Main {

public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        ProvenDoctor p1 = new ProvenDoctor("Ahmad","Syria Damas","2004",2,500000);
        ProvenDoctor p2 = new ProvenDoctor("Samer","Syria Hama","2000",1,600000);
        TraineeDoctor p3 = new TraineeDoctor("Abood"," syria Aleppo","1970",70000,"1999","-",1);
        TraineeDoctor p4 = new TraineeDoctor("Sandy"," syria Homs","1995",1000000,"2010","-",2);
        DoctorP p5 = new DoctorP("Yaser","Syria Damas","1980","2004");
        DoctorP p6 = new DoctorP("Naya","Syria Tartous","1985","2010");
        ArrayList<Doctor> np2 = new ArrayList<Doctor>();
        ArrayList<Doctor> np1 = new ArrayList<Doctor>();
       np2.add(p6);
       np1.add(p4);
       np1.add(p1);
        InternalProcessing e3 = new InternalProcessing(5,"2006",300000,3,np1);
        
        np2.add(p3);
        np2.add(p2);
        np2.add(p5);
       
        InternalProcessing e4 = new InternalProcessing(3,"2007",400000,2,np2);
        ExternalProcessing e1 = new ExternalProcessing(2,"2005",1000000,1,p2);
        ExternalProcessing e2 = new ExternalProcessing(4,"2007",200000,2,p6);
        ArrayList<InternalProcessing> ip = new ArrayList<InternalProcessing>();
        ArrayList<InternalProcessing> ip1 = new ArrayList<InternalProcessing>();
        ArrayList<ExternalProcessing> ep = new ArrayList<ExternalProcessing>();
        ArrayList<ExternalProcessing> ep1 = new ArrayList<ExternalProcessing>();
        ip.add(e3);
        ip.add(e4);
        ep.add(e1);
        ep.add(e2);
        PatientInternal s1 = new PatientInternal("Sedra","Syria Damas","2004",ip,ep,false,"-");
        PatientInternal s2 = new PatientInternal("Nader","Syria Homs","2006",ip,ep,true,"2005");
        PatientExternal s3 = new PatientExternal("Kasem", "Syria Aleppo","2006", ep, false, "-");
        PatientExternal s4 = new PatientExternal("Saeed", "Syria Latakia","2007", ep, false, "-");
        Hospital H= new Hospital ();
          ArrayList o  =new ArrayList();
          

   int x;
    do {
        System.out.println("for information about doctor enter 1 ");
        System.out.println("for information about patient enter 2 ");
        System.out.println("to exit  enter 0 ");
         x=scanner.nextInt();
         switch(x){
            case 1:
            int y;
            do {
                System.out.println("for printing information about doctors press 1 ");
                System.out.println("for adding a doctor press 2 ");
                System.out.println("for deleting a doctor press 3 ");
                System.out.println("for install in a doctor press 4 ");
                System.out.println("to exit  enter 0 ");
                y=scanner.nextInt();
                switch (y) {
                    case 1:
                    int z;
                        do {
                          System.out.println("for printing information about proven doctors press 1 ");  
                          System.out.println("for printing information about trainee doctors press 2 ");
                          System.out.println("for printing information about contracted doctors press 3 ");
                          System.out.println("for printing information about all doctors press 4 ");
                          System.out.println("for printing numbers of doctors press 5 ");
                          System.out.println("for printing informations about doctors in specific period press 6 ");
                          System.out.println("for printing information about all Archives  press 7");
                          System.out.println("to exit  enter 0 ");
                          z=scanner.nextInt();
                          Hospital.salaryp();
                          switch (z) {
                            case 1:
                            o.clear();
                            o.addAll(H.getProvenDoctor());
                            for (Object r: o) {
                              System.out.println(r);  
                            }
                          
                                break;
                            case 2:
                           o.clear();
                            o.addAll(H.getTraineeDoctor());
                            for (Object r: o) {
                              System.out.println(r);  
                            }
                          break;
                          case 3:
                          
                          o.clear();
                          o.addAll(H.getDoctorp());
                          for (Object r: o) {
                            System.out.println(r);  
                          }
                       
                          break;
                          case 4:
                          o.clear();
                          o.addAll(H.getDoctors());
                          for (Object r: o) {
                            System.out.println(r);  
                          }
                          
                          break;
                          case 5:
                          System.out.println(H.numDoctorP());
                          break;
                          case 6:
                          System.out.println("please enter starting date and ending date");
                          o.clear();
                          o.addAll(H.addnumberOfDoctorsWithinAcertainPeriod(scanner.next(),scanner.next()));
                          for (Object r: o) {
                            System.out.println(r);  
                          }
                          break;
                          case 7:
                          o.clear();
                          o.addAll(H.getArchives());
                          for (Object r: o) {
                            System.out.println(r);  
                          }
                          break;
                            default:
                            if (z!=0) {
                                System.out.println("please enter num between 1 and 7 ");
                            }
                            
                                break;
                          }
                        } while (z!=0);
                        break;
                        case 2:
                        int a;
                        do{
                            System.out.println("for adding proven doctors press 1 ");  
                            System.out.println("for adding trainee doctors press 2 ");
                            System.out.println("for adding contracted doctors press 3 ");
                            System.out.println("to exit enter 0");
                            a=scanner.nextInt();
                            switch (a) {
                             case 1:
                              
                                System.out.println("enter the doctor name ");
                                String n1 = scanner.next();
                                System.out.println("enter the doctor address ");
                                String t1 = scanner.next();
                                System.out.println("enter the doctor birth date ");
                                String d1 = scanner.next();
                                System.out.println("enter the doctor department number ( between 1 and 4 ) ");
                                int i1 = scanner.nextInt();
                                System.out.println("enter the doctor salary ");
                                int e = scanner.nextInt();
                                if(i1>=1&&i1<=4) {ProvenDoctor p9=new ProvenDoctor(n1,t1,d1,i1,e);}
                                else System.out.println("please enter department number ( between 1 and 4 ) ");
                             break;
                             case 2:
                                System.out.println("enter the doctor name ");
                                String n2 = scanner.next();
                                System.out.println("enter the doctor address ");
                                String t2 = scanner.next();
                                System.out.println("enter the doctor birth date ");
                                String d2 = scanner.next();
                                System.out.println("enter the doctor salary ");
                                double h = scanner.nextDouble();
                                System.out.println("enter the doctor starting date ");
                                String j = scanner.next();
                                System.out.println("enter the doctor year ");
                                int l = scanner.nextInt();
                             TraineeDoctor p8=new TraineeDoctor(n2,t2,d2,h,j,"-",l);
                             break;
                             case 3:
                             System.out.println("enter the doctor name ");
                             String n3 = scanner.next();
                             System.out.println("enter the doctor address ");
                             String t3 = scanner.next();
                             System.out.println("enter the doctor birth date ");
                             String d3 = scanner.next();
                             System.out.println("enter the doctor contracted date ");
                             String j1 = scanner.next();
                           DoctorP p7 = new DoctorP(n3,t3,d3,j1);
                             break;
                             default:
                             if (a!=0) {
                                 System.out.println("please enter num between 1 and 3 ");
                             }
                                 break;
                            }
                        } 
                        while (a!=0);
                   break;
                   case 3:
                    int o1;
                   do{
                    System.out.println("for deleting proven doctors press 1 ");  
                    System.out.println("for deleting trainee doctors press 2 ");
                    System.out.println("for deleting contracted doctors press 3 ");
                    System.out.println("to exit enter 0");
                    o1=scanner.nextInt();
                    switch(o1){
                    case 1:
                        System.out.println("enter the doctor name ");
                          H.removeprovenDoctor(scanner.next());
                    break;
                    case 2:
                    System.out.println("enter the doctor name ");
                    H. removeTraineeDoctor(scanner.next());
                    break;
                    case 3:
                    System.out.println("enter the doctor name ");
                    H. removeDoctorP(scanner.next());
                    break;
                    default:
                    if (o1!=0) {
                        System.out.println("please enter num between 1 and 3 ");
                    }
                        break;
                    }

                   }while(o1!=0);             
                      break;
                    case 4:
                   System.out.println("enter the trainee name ");
                   H.installADoctor(scanner.next());

                    break;
                    default:
                    if (y!=0) {
                        System.out.println("please enter num between 1 and 4 ");
                    }
                        break;
                }
            } while (y!=0);
            break;
            case 2:
            int r;
            do{
              System.out.println("for printing information about patient press 1 ");
            System.out.println("for adding a patient press 2 ");
            System.out.println("for Graduation a patient press 3 ");
            System.out.println("for adding a processing press 4 ");
            System.out.println("to exit enter 0 ");
            r=scanner.nextInt();
            switch (r) {
                case 1:
                int v;
                do{
                   System.out.println("printing a internal patient press 1 ");
                    System.out.println("printing external patient press 2  ");
                    System.out.println("for printing information about all patient press 3");
                    System.out.println("for showing the patients that has been treated in the hospital in specific period  press 4 ");
                    System.out.println("for showing all the patient's processing press 5");
                    System.out.println("for showing the patients that exists in a department in specific period press 6 ");
                    System.out.println("to exit enter 0 ");
                    v=scanner.nextInt();
                    Hospital.salaryp();
                    switch (v) {
                      case 1:
                             o.clear();
                            o.addAll(H.getPatientInternal());
                            for (Object r1: o) {
                              System.out.println(r1);  
                            }
                            break;
                            case 2:
                            o.clear();
                            o.addAll(H.getPatientExternal());
                            for (Object r1: o) {
                              System.out.println(r1);  
                            }
                            break;
                            case 3:
                            o.clear();
                            o.addAll(H.getPatients());
                            for (Object r1: o) {
                              System.out.println(r1);  
                            }
                            break;
                            case 4:
                           System.out.println("enter the starting and ending date  ");
                           H.showAllPatientsDuringACertainPeriod(scanner.next(),scanner.next());
                           o.clear();
                           o.addAll(H.getAllPatientsDuringACertainPeriod());
                           for (Object r1: o) {
                             System.out.println(r1); } 
                            break;
                            case 5:
                            System.out.println("enter the patient name ");
                            H.showAllTreatmentsThatThePatientUnderwent(scanner.next());
                            break;
                            case 6:
                            System.out.println("enter the num of the department")   ;
                            int p = scanner.nextInt();
                            System.out.println("enter the starting and ending date ");
                            H.showAllPatientsBeingTreatedInADepartmentDuringASpecificPeriodOfTime(p,scanner.next(),scanner.next()); 
                            o.clear();
                            o.addAll(H.getAllPatientsBeingTreatedInADepartmentDuringASpecificPeriodOfTime());
                            for (Object r1: o) {
                              System.out.println(r1); } 
                            break;
                            default:
                            if (v!=0) {
                              System.out.println("please enter num between 1 and 6 ");
                          }
                              break;
                        }
                       }while (v!=0) ;
                      break;
                    
                case 2:
               int u;
                do{
                    System.out.println("adding a internal patient press 1 ");
                    System.out.println("adding external patient press 2  ");
                    System.out.println("to exit enter 0");
                    u=scanner.nextInt();
                    switch (u) {
                        case 1:
                           
                            System.out.println("enter the patient name ");
                            String n4 = scanner.next();
                            System.out.println("enter the patient address ");
                            String t4 = scanner.next();
                            System.out.println("enter the patient birth date ");
                            String d4 = scanner.next();
                            System.out.println("enter the number of patient's internal processing ");
                            int q1=scanner.nextInt();
                            ip1.clear();
                            for(int i=0;i<q1;i++)
                            {
                               ip1.add(H.addprocessing());
                                           
                              }  
                              System.out.println("enter the number of patient's External processing ");
                              int q2=scanner.nextInt();
                              ep1.clear();       
                               for(int i=0;i<q2;i++)
                               {
                                ep1.add(H.addProc());
                               }
                           PatientInternal p = new PatientInternal(n4,t4,d4,ip1,ep1,false,"-");
                            break;
                    case 2:
                    System.out.println("enter the patient name ");
                            String n5 = scanner.next();
                            System.out.println("enter the patient address ");
                            String t5 = scanner.next();
                            System.out.println("enter the patient birth date ");
                            String d5 = scanner.next();
                            System.out.println("enter the number of patient's External processing ");
                            int q=scanner.nextInt();
                            ep1.clear();       
                             for(int i=0;i<q;i++)
                             {
                              ep1.add(H.addProc());
                             }
                             PatientExternal n=new PatientExternal(n5,t5,d5,ep1,false,"-");
                    break;
                        default:
                        if (u!=0) {
                          System.out.println("please enter num between 1 and 2 ");
                       }   
                      
                            break;
                    }
                }while(u!=0);
                break;
                case 3:
                System.out.println("enter the patient name ");
                H.informationhisGraduation(scanner.next());
                break;
                case 4:
                System.out.println("enter the patient name ");
                H.addintproc(scanner.next());
                break;
             
                default:
                if (r!=0) {
                    System.out.println("please enter num between 1 and 4 ");
                }
                break;

            }
            }while (r!=0); 
                
            default:

            if (x!=0) {
                System.out.println("please enter num between 1 and 2 ");
                break;
            }
         }
        

        
    } while (x!=0);
}

}
