import java.util.Scanner;
//program to print num from 1 to n using while loop 
class HelloWorld {
    public static void main(String[] args) {
        // input code
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number ");
        int n = sc.nextInt();
        // while loop  printing 1 to n numbers :
        int num = 1;
        while (num <= n) {
            System.out.println(num);
            num++;
        }
    }
}