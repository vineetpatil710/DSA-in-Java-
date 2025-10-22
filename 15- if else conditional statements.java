import java.util.Scanner;
import java.util.*;

class HelloWorld {
    public static void main(String[] args) {
        // input code
        Scanner sc = new Scanner(System.in);
        // print code
        System.out.print("Enter your age :: ");
        // input code into age
        float age = sc.nextFloat();
        // conditional statements (if else)
        // if statements
        System.out.println(age);
        if (age >= 18) {
            System.out.println("You are adult");
        }
        // else if
        else if (age > 0 && age <= 13) {
            System.out.println("You are teenager");
        }
        // else statements
        if (age < 18) {
            System.out.println("You are not adult");
        }
    }
}