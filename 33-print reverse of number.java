import java.util.Scanner;

class HelloWorld {
    public static void main(String[] args) {
        // inputing long number for reverse
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number for reverse :: ");
        long n = sc.nextLong();
        // for loop
        for (; n > 0;) {
            // adding last number from n to sum
            long sum = n % 10;
            // printing last number of n in loop
            System.out.print(sum);
            // removing last number from n
            n = n / 10;
        }
    }
}