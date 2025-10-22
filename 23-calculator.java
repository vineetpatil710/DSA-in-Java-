import java.util.Scanner;

class HelloWorld {
    public static void main(String[] args) {
        // inputting num1
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter num1 :: ");
        float num1 = sc.nextFloat();
        // inputting num1
        System.out.println("Enter num2 :: ");
        float num2 = sc.nextFloat();
        // inputting operation
        System.out.println("Enter mathematical operation :: ");
        char operation = sc.next().charAt(0);
        // switch
        switch (operation) {
            case '-':
                System.out.println("");
                System.out.println(num1 - num2);
                break;
            case '+':
                System.out.println();
                System.out.println(num1 + num2);

                break;
            case '*':
                System.out.println();
                System.out.println(num1 * num2);

                break;
            case '/':
                System.out.println();
                System.out.println(num1 / num2);

                break;
            default:
                System.out.println("invalid number");
                break;
        }

    }
}