public class A_OOPS { // Main class
    public static void main(String args[]){ // Main method
        pen s1 = new pen(); // Create a new pen object
        s1.setColor("Blue"); // Set the color of the pen to "Blue"
        System.out.println(s1.Color); // Print the color of the pen (expected output: Blue)

        s1.setTip(5); // Set the tip size of the pen to 5
        System.out.println(s1.Tip); // Print the tip size of the pen (expected output: 5)

        s1.setColor("Yellow"); // Change the color of the pen to "Yellow"
        //or 
        s1.Color="Red"; // Directly set the color of the pen to "Red"
        System.out.println(s1.Color); // Print the color of the pen (expected output: Red)
    }    
} 

class pen { // Pen class definition
    String Color; // Attribute to store the color of the pen
    int Tip; // Attribute to store the tip size of the pen

    void setTip(int newTip){ // Method to set the tip size
        Tip = newTip; // Assign the new tip size to the Tip attribute
    }
    void setColor(String newColor){ // Method to set the color
        Color = newColor; // Assign the new color to the Color attribute
    }
}

class Student { // Student class definition
    String name; // Attribute to store the name of the student
    int age; // Attribute to store the age of the student
    float Persentage; // Attribute to store the percentage of the student
    
    void calcPersentage(int phy, int chem, int math){ // Method to calculate the percentage
        Persentage = (phy + chem + math) / 3; // Calculate the average of three subjects and store in Persentage
    }
}
