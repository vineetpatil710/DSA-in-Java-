import java.util.Scanner;

class HelloWorld {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your income :: ");
        float TAX = sc.nextFloat();
        if (TAX < 500000) {
            System.out.println("0% TAX");

        } else if (TAX <= 1000000) {
            System.out.println("20% TAX");
            TAX = (float) (TAX * 0.2);
        }
        // TAX>1000000
        else {
            System.out.println("30% TAX");
            TAX = (float) (TAX * 0.3);
        }
        System.out.println("TAX ==" + TAX);
    }
}