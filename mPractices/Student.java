
// Create a Student class with roll number and marks. Display student details.

/* 
class Student {

    int rollNumber;
    String name;

    void displayDetails() {

        System.out.println(rollNumber);
        System.out.println(name);

    }


public static void main(String[] args) {

    Student sd1 = new Student();
    sd1.name = "xyz";
    sd1.rollNumber = 12;

    sd1.displayDetails();

}
}
 */

/* 
import java.util.Scanner;

class Student {

    int rollNumber;
    String name;

    // Method to accept student details
    void getDetails() {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Student's Roll Number:");
        rollNumber = sc.nextInt();

        System.out.println("Enter Student's Name:");
        name = sc.next();
    }

    // Method to display student details
    void displayDetails() {

        System.out.println("--- Student Details ---");
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Name: " + name);

    }

    public static void main(String[] args) {

        Student s1 = new Student();

        s1.getDetails();
        s1.displayDetails();

        

    }
}
 */