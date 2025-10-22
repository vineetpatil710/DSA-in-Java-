public class V_static_keyword {
    public static void main(String[] args) {
        // Create the first student instance and set the school name
        Student s1 = new Student();
        s1.SchoolName = "KLE";
        // Print the school name of the first student
        System.out.println(s1.SchoolName);

        // Create the second student instance and print the school name
        Student s2 = new Student();
        System.out.println(s2.SchoolName);

        // Create the third student instance, change the school name and print it
        Student s3 = new Student();
        s3.SchoolName = "BVB";
        // Print the school name of the third student
        System.out.println(s3.SchoolName);

        // Calculate and print the percentage for given marks
        int percentage = Student.ReturnPercentage(85, 90, 80);
        System.out.println("Percentage: " + percentage);
    }
}

class Student {
    // Instance variables for the student's name and roll number
    String name;
    int roll;

    // Static variable for the school name
    static String SchoolName;

    // Static method to calculate the percentage from three subject marks
    static int ReturnPercentage(int math, int phy, int chem) {
        return (math + phy + chem) / 3;
    }

    // Method to set the student's name
    void setName(String name) {
        this.name = name;
    }

    // Method to get the student's name
    String getName() {
        return this.name;
    }
}
