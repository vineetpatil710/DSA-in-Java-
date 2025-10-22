import java.util.Scanner;

class HelloWorld {
    public static void main(String[] args) {
        // for loop only stop when u will enter multiple of 10
        for (;;) {
            // input camand
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter number:: ");
            int num = sc.nextInt();
            // if statement run break statement when u enter multiple of 10
            if (num % 10 == 0) {
                System.out.println("you enter multiple of 10");
                break;
            }
            System.out.println(num);
        }

    }
}