import java.util.Scanner;

class HelloWorld {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("check whether year is leap or not ");
        float year = sc.nextFloat();
        boolean a;

        if (year % 4 == 0) {
            a = true;
        } else if (year % 100 == 0) {
            a = true;
        } else if (year % 400 == 0) {
            a = true;
        } else {
            a = false;
        }

        if (a == true) {
            System.out.println(year + " yes it is a leap year");
        } else if (a == false) {
            System.out.println(year + " no it is a leap year");
        } else {
            System.out.println("invalid ");
        }
    }
}