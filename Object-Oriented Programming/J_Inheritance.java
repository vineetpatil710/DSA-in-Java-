public class J_Inheritance {
    public static void main(String[] args) {
        // Create an instance of the 'fish' class
        fish shark = new fish();

        // Call the 'eat' method from the 'shark' object, which is inherited from the 'Animal' class
        shark.eat();

        // Call the 'fast' method from the 'shark' object, which is inherited from the 'Animal' class
        shark.fast();

        // Call the 'swim' method from the 'shark' object, which is defined in the 'fish' class
        shark.swim();

        // Create an instance of the 'Animal' class
        Animal animal = new Animal();

        // Call the 'eat' method from the 'animal' object, which is defined in the 'Animal' class
        animal.eat();

        // Call the 'fast' method from the 'shark' object again, demonstrating inherited behavior
        shark.fast();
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

    // Method to simulate the animal moving fast, printing a number
    void fast() {
        System.out.println(32);
    }
}

// Derived class / subclass that inherits from the Animal class
class fish extends Animal {
    // Declare an integer variable to store the number of fins
    int fins;

    // Method to simulate the fish swimming
    void swim() {
        System.out.println("swims in water..!!");
    }
}
