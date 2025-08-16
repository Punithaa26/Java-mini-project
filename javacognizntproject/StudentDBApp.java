

import java.util.Scanner;
public class StudentDBApp {

    public static void main(String[] args) {
        
        // Ask how many users you need to add 
        
        System.out.print("enter number of students you want to enroll: ");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        Student[] students=new Student[n];

        //Create n number of new students
        for(int i=0; i<n ;i++) {
            
            students[i]=new Student();
            students[i].enroll();
            students[i].payTuition();
            System.out.println();
            System.out.println("\n" + students[i].showInfo());
            System.out.println();
        }
        
            
        
    }

}
 
