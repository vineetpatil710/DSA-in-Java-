import java.util.Scanner;

class HelloWorld {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num;
        int choice;
        int evensum = 0;
        int oddsum = 0;
        do {
            System.out.println("Enter number :: ");
            num = sc.nextInt();
            if (num % 2 == 0) {
                evensum += num;
            } else if (num % 2 != 0) {
                oddsum += num;
            }
            System.out.println("do u want to continur yes for 1 or no for 0");
            choice = sc.nextInt();
        } while (choice == 1);
        System.out.println("addition of even number is " + evensum);
        System.out.println("addition of odd number is " + oddsum);

    }
}