import java.util.Scanner;

class HelloWorld {
    public static void main(String[] args) {
        // table input
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter table");
        int table = sc.nextInt();
        // table input up to
        System.out.println("Enter table up to");
        int to = sc.nextInt();
        // for loop
        for (int i = 0; i <= to; i++) {
            // printing table in loop
            System.out.println(table + "*" + i + "=" + table * i);

        }
    }
}