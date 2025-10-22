public class F_Type_of_Constructor {
    // Main method which is the entry point of the Java application
    public static void main(String[] args) {
        // Create a new Student object using the default constructor
        Student s1 = new Student();

        // Create a new Student object using the constructor that takes a String argument
        Student s2 = new Student("vineet");
        // Print the Name field of the s2 object
        System.out.println(s2.Name);

        // Create a new Student object using the constructor that takes an integer argument
        Student s3 = new Student(111);
        // Print the Rollno field of the s3 object
        System.out.println(s3.Rollno);
    }
}

// Define a class named Student
class Student {
    int Rollno;
    String Name;

    // Default constructor
    Student() {
        // Print a message when the constructor is called
        System.out.println("Constructor is called....!");
    }
    
    // Define a constructor that takes an integer argument
    Student(int rollno) {
        // Assign the argument value to the Rollno field
        this.Rollno = rollno;
    }
    
    // Define a constructor that takes a String argument
    Student(String Name) {
        // Assign the argument value to the Name field
        this.Name = Name;
    }
}
