public class C_Getter_Setter { // Main class
    public static void main(String args[]) { // Main method
        pen s1 = new pen(); // Create a new pen object
        s1.setColor("Blue"); // Set the color of the pen to "Blue"
        System.out.println(s1.getColor()); // Print the color of the pen (expected output: Blue)

        s1.setTip(5); // Set the tip size of the pen to 5
        System.out.println(s1.getTip()); // Print the tip size of the pen (expected output: 5)

        s1.setColor("Yellow"); // Change the color of the pen to "Yellow"
        // or
        s1.setColor("Red"); // Directly set the color of the pen to "Red"
        System.out.println(s1.getColor()); // Print the color of the pen (expected output: Red)
    }    
} 

class pen { // Pen class definition
    private String Color; // Attribute to store the color of the pen
    private int Tip; // Attribute to store the tip size of the pen

    String getColor() { // Getter method for color
        //In Java, the keyword this is a reference variable that represents the current object in a method or constructor. 
        return this.Color; // Return the color of the pen
    }
    int getTip() { // Getter method for tip size
        return this.Tip; // Return the tip size of the pen
    }

    void setTip(int newTip) { // Setter method for tip size
        this.Tip = newTip; // Assign the new tip size to the Tip attribute
    }
    void setColor(String newColor) { // Setter method for color
        this.Color = newColor; // Assign the new color to the Color attribute
    }
}
