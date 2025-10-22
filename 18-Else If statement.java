import java.util.Scanner;

class HelloWorld {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your age :: ");
        Float age = sc.nextFloat();
        // if
        if (age >= 18) {
            System.out.println("Your adult");
        }
        // else if
        else if (age >= 13 && age < 18) {
            System.out.println("Your teenager");
            // else
        } else {
            System.out.println("Your child");
        }

    }
}