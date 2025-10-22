public class L_multi_level_inheritance {
    public static void main(String[] args) {
        // Create an instance of the dog class
        dog rocky = new dog();
        // Set the breed of the dog instance to "german shepherd"
        rocky.breed = "german shepherd";
        // Print the breed of the dog instance
        System.out.println(rocky.breed);

        // Create an instance of the mammels class
        mammels elephants = new mammels();
        // Set the number of legs of the mammels instance to 5
        elephants.legs = 5;
        // Print the number of legs of the mammels instance
        System.out.println(elephants.legs);

        // Create an instance of the Animal class
        Animal horse = new Animal();
        // Call the fast() method on the Animal instance, which prints 32
        System.out.print("seed is ");
        horse.fast();
        
    }
}

// Base class
class Animal {
    // Declare a String variable to store the color of the animal
    String color;

    // Method to simulate the animal eating
    void eat() {
        System.out.println("fish");
    }

    // Method to print the speed of the animal
    void fast() {
        System.out.println(32);
    }
}

// Mammels class inherits from Animal
class mammels extends Animal {
    // Declare an integer variable to store the number of legs of the mammal
    int legs;
}

// Dog class inherits from Mammels
class dog extends mammels {
    // Declare a String variable to store the breed of the dog
    String breed;
}
