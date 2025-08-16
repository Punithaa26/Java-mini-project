import java.util.*;

public class Student {
	
	private String firstName;
	private String lastName;
	private int gradeYear;
	private String studentID;
	private List<String> courses;
	private int tuitionBalance;
	private static int costOfCourse=600;
	private static int ID=1000;
	private static final String[] AVAILABLE_COURSES = {"BEEE", "Physics", "AI", "DS", "Cybersecurity"};
	
	//constructor: Prompt for user to enter student's name and year
	public Student() {
		Scanner sc=new Scanner(System.in);
		
		System.out.print("Enter student first name:");
		this.firstName = sc.nextLine();
		
		System.out.print("Enter student last name:");
		this.lastName = sc.nextLine();
		
		
		do {
		    System.out.print("1 - Freshmen\n2 - Sophomore\n3 - Junior\n4 - Senior\nEnter Student class level: ");
		    this.gradeYear = sc.nextInt();

		    if (gradeYear < 1 || gradeYear > 4) {
		        System.out.println("Invalid choice! Please enter a number between 1 and 4.");
		    }
		} while (gradeYear < 1 || gradeYear > 4);
		
		setStudentID();
		
		this.courses = new ArrayList<>(); 
	    this.tuitionBalance = 0;
		
		
	}
	
	//Generate an ID
	private void setStudentID() {
		ID++;
		this.studentID= gradeYear + "" + ID;
	}
	
	//Enroll in courses
	public void enroll() {
		Scanner sc = new Scanner(System.in);

        System.out.println("\nAvailable Courses:");
        for (String course : AVAILABLE_COURSES) {
            System.out.println("- " + course);
        }

        while (courses.size() < 5) {
            System.out.print("Enter course to enroll (Q to quit): ");
            String course = sc.nextLine().trim();

            if (course.equalsIgnoreCase("Q")) {
                break;
            } else if (!isValidCourse(course)) {
                System.out.println("Invalid course! Choose from the available list.");
            } else if (courses.contains(course)) {
                System.out.println("You are already enrolled in " + course + ".");
            } else {
                courses.add(getCorrectCourseName(course));
                tuitionBalance += costOfCourse;
                //System.out.println(getCorrectCourseName(course) + " enrolled successfully!");
            }
        }
        System.out.println("\nEnrolled Courses: " + courses);
        System.out.println("Number of Courses Enrolled: " + courses.size());
        System.out.println("Total Tuition Balance: $" + tuitionBalance);
	}
	private boolean isValidCourse(String course) {
        for (String c : AVAILABLE_COURSES) {
            if (c.equalsIgnoreCase(course)) {
                return true;
            }
        }
        return false;
    }
	private String getCorrectCourseName(String course) {
	    for (String c : AVAILABLE_COURSES) {
	        if (c.equalsIgnoreCase(course)) {
	            return c; 
	        }
	    }
	    return course;
	}

	
	//View balance
	public void viewBalance() {
		System.out.println("\nYour tuition balance is: $"+ tuitionBalance);
	}
	
	//Pay tuition
	public void payTuition() {
		viewBalance();
		Scanner sc=new Scanner(System.in);
		System.out.print("Enetr your payment amount: $");
		int payment=sc.nextInt();
		tuitionBalance=tuitionBalance - payment;
		System.out.println("Thankyou for your payment of $" + payment);
		viewBalance();
	}
	//SHow status
	public String showInfo() {
		return "Name of the student: " + firstName + " " + lastName+
				"\nGrade Year :" + gradeYear +
				"\nStudent ID: "+ studentID+
				"\nEnrolled Courses: "+ courses+
				"\nNumber of Courses enrolled: "+ courses.size()+
				"\nTution Balance: "+ tuitionBalance; 
	}
}
