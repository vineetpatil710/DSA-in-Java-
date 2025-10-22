
//program to find the number is positive or negative
import java.util.Scanner;

class HelloWorld {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number :: ");
        float num = sc.nextFloat();
        if (num > 0) {
            System.out.println("num is positive value is :: " + num);
        } else if (num == 0) {
            System.out.println("numis 0 and value is ::" + num);
        } else {
            System.out.println("num is negative value is ::" + num);
        }

    }
}
