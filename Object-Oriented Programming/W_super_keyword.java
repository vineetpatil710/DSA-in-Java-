// Main class containing the main method
public class W_super_keyword {
    public static void main(String args[]) {
        // Create an instance of the Horse class
        Horse h = new Horse();  
        
        // Print the color of the Horse instance
        System.out.println(h.color);
    }
}

// Superclass Animal
class Animal {
    // Field to store color
    String color;
    
    // Constructor for Animal class
    Animal() {
        System.out.println("Animal Constructor is called");
    }
}

// Subclass Horse that extends Animal
class Horse extends Animal {
    // Constructor for Horse class
    Horse() {
        // Set the color field inherited from Animal class to "black"
        super.color = "black";
        
        // Print a message indicating that the Horse constructor is called
        System.out.println("Horse Constructor is called");
    }
}
