import java.util.Scanner;

class HelloWorld {
    public static void main(String[] args) {
        // first num input
        Scanner sc = new Scanner(System.in);
        System.out.println("Ente first number :: ");
        float sum1 = sc.nextFloat();
        // second num input
        System.out.println("Enter second number :: ");
        float sum2 = sc.nextFloat();
        // adding num1 and num2 and storing in sum
        float sum = sum1 + sum2;
        // printing the sum
        System.out.println("sum of num1 and num2 is :: " + sum);
        // This code is multiplacation of two number
        System.out.println("\n\n");
        System.out.println("Enter values for Multiplication:: \n");
        System.out.println("ENTER first NUM :: ");
        float mul1 = sc.nextFloat();
        ;
        System.out.println("ENTER SECOND NUM :: ");
        float mul2 = sc.nextFloat();
        float multi = mul1 * mul2;
        System.out.println("The Multiplication of two numbers is:: " + multi);

    }
}