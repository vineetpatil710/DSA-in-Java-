import java.util.Scanner;

class HelloWorld {
    public static void printHelloWorld() {
        // this is a code which we can run using printHelloWorld(); this is the name of
        // the function
        System.out.println("Hello World");
        System.out.println("Hello World");
        System.out.println("Hello World");
        System.out.println("Hello World");
        return;
    }// this is calculator we can use by calling the name is calculatorsum

    public static void calculatorsum() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter first num :: ");
        int a = sc.nextInt();
        System.out.println("Enter second num :: ");
        int b = sc.nextInt();
        int sum = a + b;
        System.out.println("sum of a and b is " + sum);
    }

    public static void main(String[] args) {
        printHelloWorld();// this is function call
        calculatorsum();// this is function call
    }
}