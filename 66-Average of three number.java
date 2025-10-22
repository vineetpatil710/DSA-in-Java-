import java.util.Scanner;

class HelloWorld {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter first num");
        int num1 = sc.nextInt();
        System.out.println("Enter second num");
        int num2 = sc.nextInt();
        System.out.println("Enter third num");
        int num3 = sc.nextInt();
        System.out.println("Average of 3 num is:: " + average(num1, num2, num3));
    }

    public static int average(int num1, int num2, int num3) {
        int sum = num1 + num2 + num3;
        int d = sum / 3;
        return d;
    }
}