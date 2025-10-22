import java.util.Scanner;

class HelloWorld {
    public static void main(String[] args) {
        // inputing number
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter how many time you want to print ur name::  ");
        int num = sc.nextInt();
        // inputing name
        System.out.println("Enter your name :: ");
        String name = sc.next();
        // for loop
        for (int a = 0;; a++) {
            // break statement
            if (a >= num) {
                break;
                // continue statement
            } else if (a <= num) {
                continue;
            }
            System.out.println("Hello " + name + "..!!");
        }
    }
}