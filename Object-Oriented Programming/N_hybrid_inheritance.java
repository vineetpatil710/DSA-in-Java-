public class N_hybrid_inheritance {
    public static void main(String[] args) {
        // Create an instance of the bird class
        bird eagle = new bird();
        // Call the eat() method from the Animal class
        eagle.eat();
        // Call the breathe() method from the Animal class
        eagle.breathe();
        // Call the fly() method from the bird class
        eagle.fly();

        // Create an instance of the mammels class
        mammels elephant = new mammels();
        // Call the walk() method from the mammels class
        elephant.walk();
        // Call the breathe() method from the Animal class
        elephant.breathe();
        // Set the color property of the mammels instance to "Gray"
        elephant.color = "Gray";
        // Print the color of the mammels instance
        System.out.println(elephant.color);

        // Create an instance of the Animal class
        Animal cat = new Animal();
        // Call the breathe() method from the Animal class
        cat.breathe();
        // Set the color property of the Animal instance to "black cat"
        cat.color = "black cat";
        // Print the color of the Animal instance
        System.out.println(cat.color);

        // Create an instance of the fish class
        fish dolphin = new fish();
        // Call the swim() method from the fish class
        dolphin.swim();
        // Set the color property of the fish instance to "black dolphin"
        dolphin.color = "black dolphin";
        // Print the color of the fish instance
        System.out.println(dolphin.color);
        // Call the eat() method from the Animal class
        dolphin.eat();



        shark sharkss=new shark();
        sharkss.sharks();
    }
}

// Base class
class Animal {
    // Declare a String variable to store the color of the animal
    String color;

    // Method to simulate the animal eating
    void eat() {
        System.out.println("eats");
    }

    // Method to simulate the animal breathing
    void breathe() {
        System.out.println("breathes");
    }
}

// Mammels class inherits from Animal
class mammels extends Animal {
    // Method to simulate the mammal walking
    void walk() {
        System.out.println("walks");
    }
}
class cow extends mammels{
    int milk;
    void color(){
        System.out.println("white");
    }
}
class human extends mammels{
    void Place(){
        System.out.println("living in hubli");
    }
}

// Fish class inherits from Animal
class fish extends Animal {
    // Method to simulate the fish swimming
    void swim() {
        System.out.println("swims");
    }
}
class shark extends fish{
    void sharks(){
        System.out.println("It is shark");
    }
}

// Bird class inherits from Animal
class bird extends Animal {
    // Method to simulate the bird flying
    void fly() {
        System.out.println("flies");
    }
}
class peacock extends bird{
    void beautiful(){
        System.out.println("peacock is beautiful");
    }
}

