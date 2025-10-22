// Define the main class for the program
public class T_abstract_classes {
    // The main method, entry point of the program
    public static void main(String[] args) {
        // Create an instance of Horse
        Horse h = new Horse();
        // Call the eat method for Horse
        h.eat();
        // Call the walk method for Horse
        h.walk();
        // Print the color attribute of Horse
        System.out.println(h.color);

        // Create an instance of Chicken
        Chicken c = new Chicken();
        // Call the walk method for Chicken
        c.walk();
        // Call the eat method for Chicken
        c.eat();
        // Print the color attribute of Chicken
        System.out.println(c.color);

        // Create an instance of Mustang
        Mustang myHorse = new Mustang();
    }
}

// Define an abstract class Animal
abstract class Animal {
    // Declare a String attribute for color
    String color;
    
    // Constructor for Animal class
    Animal() {
        System.out.println("Animal constructor called");
    }
    
    // Method to simulate eating
    void eat() {
        System.out.println("eat food");
    }
    
    // Abstract method for walking (to be implemented by subclasses)
    abstract void walk();
}

// Define a class Horse that extends Animal
class Horse extends Animal {
    // Constructor for Horse class
    Horse() {
        System.out.println("Horse constructor called");
    }
    
    // Method to change the color attribute
    void changeColor() {
        color = "Gray";
    }
    
    // Implementation of the abstract walk method
    void walk() {
        System.out.println("Horse walk at 4 legs");
    }
}

// Define a class Mustang that extends Animal
class Mustang extends Animal {
    // Constructor for Mustang class
    Mustang() {
        System.out.println("Mustang constructor called");
    }
}

// Define a class Chicken that extends Animal
class Chicken extends Animal {
    // Method to change the color attribute
    void changeColor() {
        color = "White";
    }
    
    // Implementation of the abstract walk method
    void walk() {
        System.out.println("Chicken walk at 2 legs");
    }
}
