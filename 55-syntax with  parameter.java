import java.util.Scanner;

class HelloWorld {
    public static int calculatorsum(int num1, int num2) {
        // caculating a and b;
        int sum = num1 + num2;
        // return sum
        return sum;
    }
    public static void main(String[] args) {
        // input function
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter first num :: ");
        int a = sc.nextInt();
        System.out.println("Enter second num :: ");
        int b = sc.nextInt();
        // runnin calculatorsum and storing into sum
        int sum = calculatorsum(a, b);// this is function call
        // and printing sum
        System.out.println("sum of a and b is " + sum);
    }
}