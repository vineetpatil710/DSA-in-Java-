import java.util.Scanner;

class HelloWorld {
    public static void main(String[] args) {
        // num 1 input
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter num 1:: ");
        float num1 = sc.nextFloat();
        // num 2 input
        System.out.println("Enter num 2:: ");
        float num2 = sc.nextFloat();
        // num 3 input
        System.out.println("Enter num 3:: ");
        float num3 = sc.nextFloat();

        if (num1 > num2 && num1 > num3) {
            System.out.println("num 1 is greatest value is " + num1);
        } else if (num2 > num3) {
            System.out.println("num 2 is greatest value is " + num2);
        } else {
            System.out.println("num 3 is greatest value is " + num3);
        }

    }
}