// Define a public class named E_Constructor
public class E_Constructor {
    // Main method which is the entry point of the Java application
    public static void main(String[] args) {
        // Create a new instance of the Student class
        Student s1 = new Student();
    }    
}

// Define a class named Student
class Student {
    // Declare an integer variable Rollno
    int Rollno;
    // Declare a String variable Name
    String Name;
    
    // Define a constructor for the Student class
    Student() {
        // Print a message when the constructor is called
        System.out.println("Constructor is called....!");
    }
}
