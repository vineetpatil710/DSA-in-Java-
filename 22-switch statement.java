import java.util.Scanner;

class HelloWorld {
    public static void main(String[] args) {
        // input code
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter ur number :: ");
        int num = sc.nextInt();
        // switch code
        switch (num) {
            case 1:
                System.out.println("num is 1");
                break;
            case 2:
                System.out.println("num is 2");
                break;
            case 3:
                System.out.println("num is 3");
                break;
            case 4:
                System.out.println("num is 4");
                break;
            case 5:
                System.out.println("num is 5");
                break;
            case 6:
                System.out.println("num is 6");
                break;
            case 7:
                System.out.println("num is 7");
                break;
            case 8:
                System.out.println("num is 8");
                break;
            case 9:
                System.out.println("num is 9");
                break;
            case 10:
                System.out.println("num is 10");
                break;

            default:
                System.out.println("invalid number ");
                break;
        }
    }
}