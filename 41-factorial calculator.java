import java.util.Scanner;

class HelloWorld {
    public static void main(String[] args) {
        int f;
        System.out.println("Enter number to know num is factorial or not ");
        Scanner sc = new Scanner(System.in);
        f = sc.nextInt();
        int sum = 1;
        // factorial loop
        for (int i = 1; i <= f; i++) {
            // factorial calculator
            sum *= i;
        }
        // printing factorial
        System.out.println("factorial is " + sum);
    }
}