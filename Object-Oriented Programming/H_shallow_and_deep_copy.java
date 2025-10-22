// Define a public class named H_shallow_and_deep_copy
public class H_shallow_and_deep_copy {
    // Main method which is the entry point of the Java application
    public static void main(String[] args) {
        // Create a new Student object s1 using the default constructor
        Student s1 = new Student();
        // Set the fields of the Student object s1
        s1.Name = "vineet";
        s1.Rollno = 111;
        s1.Password = "aaaaa";
        s1.marks[0] = 100;
        s1.marks[1] = 90;
        s1.marks[2] = 80;

        // Create a new Student object s2 using the copy constructor
        Student s2 = new Student(s1);
        // Set the Password field of the Student object s2
        s2.Password = "bbbbbb";
        // Modify the marks array of the Student object s1
        s1.marks[2] = 10;
        
        // Loop through the marks array of the Student object s2 and print each element
        for (int i = 0; i < 3; i++) {
            System.out.println(s2.marks[i]);
        }
    }    
}

// Define a class named Student
class Student {
    // Declare instance variables
    int Rollno;
    String Name;
    String Password;
    int[] marks;
    
    // Define a copy constructor that takes another Student object as an argument
    //deep copy constructor
    Student(Student s1) {
        // Initialize the marks array
        marks = new int[3];
        // Copy the fields from the passed Student object to the new object
        this.Rollno = s1.Rollno;
        this.Name = s1.Name;
        for(int n=0; n<marks.length; n++) {
            this.marks[n] = s1.marks[n];
        }
    }

    // Define a default constructor
    Student() {
        // Initialize the marks array
        marks = new int[3];
        // Print a message when the constructor is called
        System.out.println("Constructor is called....!");
    }
    
    // Define a constructor that takes an integer argument
    Student(int rollno) {
        // Initialize the marks array
        marks = new int[3];
        // Assign the argument value to the Rollno field
        this.Rollno = rollno;
    }
    
    // Define a constructor that takes a String argument
    Student(String Name) {
        // Initialize the marks array
        marks = new int[3];
        // Assign the argument value to the Name field
        this.Name = Name;
    }
}
