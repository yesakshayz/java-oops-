
// Q2. Write a simple program in Java to create a Student class which has two fields ID and Name. Then create objects of that class and display all details. (3 students)

class sDetails {
    int ID;
    String Name;

    // Method to display student details
    void display() {
        System.out.println("Student ID: " + ID);
        System.out.println("Student Name: " + Name);
        System.out.println();
    }

    public static void main(String[] args) {

        // Creating three objects
        sDetails s1 = new sDetails();
        sDetails s2 = new sDetails();
        sDetails s3 = new sDetails();

        // Assigning values
        s1.ID = 101;
        s1.Name = "Rahul";

        s2.ID = 102;
        s2.Name = "Priya";

        s3.ID = 103;
        s3.Name = "Amit";

        // Displaying student details
        s1.display();
        s2.display();
        s3.display();
    }
}