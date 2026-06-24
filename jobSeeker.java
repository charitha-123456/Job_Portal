import java.util.*;
import java.util.Scanner;

public class jobSeeker {
    public void applyjob(ArrayList<ApplicantDetails> applications,Scanner sc){
        System.out.println("enter the name");
        String name=sc.next();
        System.out.println("enter phno");
        long phno=sc.nextLong();
        System.out.println("enter email");
        String email=sc.next();
        System.out.println("enter your passedout year");
        int passedout=sc.nextInt();
        System.out.println("enter your cgpa");
        double cgpa=sc.nextDouble();
        System.out.println("enter job id");
        int jobid=sc.nextInt();
        applications.add(new ApplicantDetails(name,phno,email,passedout,cgpa,jobid));
        System.out.println("job applied successfully");
    }
    public void filterByYear(ArrayList<Job>jobs,Scanner sc){
        System.out.println("enter year to filter");
        int year=sc.nextInt();
        boolean found=false;
        for(Job j:jobs){
            if(year==j.getYear()){
                j.viewjob();
                found=true;
            }
        }
        if(found==true){
            System.out.println("No jobs found....");
        }
    }

    
}
    

