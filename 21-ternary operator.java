import java.util.Scanner;
class HelloWorld {
    public static void main(String[] args) {
        // input code
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number to know num is even or odd:: ");
        float num = sc.nextFloat();
        // ternary operator
        String num1 = ((num % 2.0) == 0) ? "even" : "odd";
        // printing ans
        System.out.println(num1);
        // student fail or not using
        System.out.println("\n program to find student fail or not using ternary operator \n");
        System.out.println("Enter marks :: ");
        float marks = sc.nextFloat();
        String ans = (marks >= 35) ? "your pass " : "your fale ";
        System.out.println(ans);
    }
}
