import java.util.Scanner;

class HelloWorld {
    public static void main(String[] args) {
        // input number
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter num for sum of n natural numbers ");
        int num = sc.nextInt();
        // diclaring num =0
        int n = 0;
        // diclaring sum =0
        int sum = 0;
        // while loop calculating sum of n natural numbers
        while (n <= num) {
            sum = sum + n;
            n++;
        }
        // printing output
        System.out.println("sum of n natural numbers is:: " + sum);
    }
}