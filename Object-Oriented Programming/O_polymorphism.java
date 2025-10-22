// Define the main class for the program
public class P_Multiple_overloading {
    // The main method, entry point of the program
    public static void main(String[] args) {
        // Create an instance of the Caculater class
        Caculater cacu = new Caculater();
        
        // Call the sum method with three integer arguments and print the result
        System.out.println(cacu.sum(10, 20, 5));
        
        // Call the sum method with two integer arguments and print the result
        System.out.println(cacu.sum(10, 20));
        
        // Call the sum method with two float arguments and print the result
        // Casting the numbers to float to match the method signature
        System.out.println(cacu.sum((float)2.5, (float)2.5));
    }
}

// Define the Caculater class
class Caculater {
    // Method to sum two integers
    int sum(int a, int b) {
        return a + b;
    }

    // Method to sum two floats
    float sum(float a, float b) {
        return a + b;
    }

     // Method to subtraction three floats
     float sum(float a, float b,float c,float d) {
        return  a-b-c-d;
    }


    // Method to sum three integers
    int sum(int a, int b, int c) {
        return a + b + c;
    }
}
