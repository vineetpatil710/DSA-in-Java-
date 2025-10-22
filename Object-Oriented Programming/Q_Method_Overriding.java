// Define the main class for the program
public class Q_Method_Overriding {
    // The main method, entry point of the program
    public static void main(String[] args) {
        // Create an instance of the Animal class
        Animal a = new Animal();
        // Call the eat method on the Animal instance
        a.eat();
        
        // Create an instance of the Deer class
        Deer d = new Deer();
        // Call the eat method on the Deer instance
        d.eat();
    }
}

// Define the Animal class
class Animal {
    // Method to simulate eating behavior for general animals
    void eat() {
        System.out.println("Eat anything");
    }
}

// Define the Deer class that extends the Animal class
class Deer extends Animal {
    // Override the eat method to specify eating behavior for deer
    void eat() {
        System.out.println("Eat grass only");
    }
}
