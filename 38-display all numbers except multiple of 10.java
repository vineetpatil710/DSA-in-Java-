import java.util.Scanner;

class HelloWorld {
    public static void main(String[] args) {
        // for loop
        for (;;) {
            // input code
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter number");
            int num = sc.nextInt();
            // if statement
            if (num % 10 == 0) {
                // continue statement
                System.out.println("You enter multiple of 10");
                continue;
            }
            // print statement
            System.out.println(num);
        }
    }
}