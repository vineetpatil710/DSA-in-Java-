import java.util.Scanner;

class HelloWorld {
    public static boolean eve(int num) {
        if (num % 2 == 0) {
            return true;
        } else {
            return false;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter num to know even ot odd");
        int num = sc.nextInt();
        if (eve(num)) {
            System.out.println(num + " is even num");
        } else if (eve(num) == false) {
            System.out.println(num + " is odd num");
        } else {
            System.out.println("Improper input");
        }
    }
}