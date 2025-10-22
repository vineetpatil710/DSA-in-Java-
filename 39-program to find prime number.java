import java.util.Scanner;

class HelloWorld {
    public static void main(String[] args) {
        // Scanner
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number to know your number is prime number or not");
        int num = sc.nextInt();
        boolean bo = true;

        if (num == 2) {
            System.out.println(num + " is a prime  number");
        } else {
            for (int a = 2; a <= num - 1; a++) {
                if (num % a == 0) {
                    bo = false;
                }
            }
            if (bo == true) {
                System.out.println(num + " is a prime  number");
            } else {
                System.out.println(num + " is not a prime  number");
            }

        }

    }
}