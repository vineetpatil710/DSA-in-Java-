//Type of input in java 
import java.util.*;

class HelloWorld {
    public static void main(String[] args) {
        // Name input
        // input type next
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter name :: ");
        String num1 = sc.next();
        System.out.println("Your number is :: " + num1);
        // sentence input
        // input type nextLine
        Scanner cs = new Scanner(System.in);
        System.out.println("Enter quation::");
        String sentence = cs.nextLine();
        System.out.println("Your quation is :: " + sentence);
        // number int input
        // input type nextInt
        System.out.println("Enter your age :: ");
        int intnum = sc.nextInt();
        System.out.println("your age is :: " + intnum);
        // number float input
        // input type numfloat
        System.out.println("Enter your hight ::");
        float floatnum = sc.nextFloat();
        System.out.println("Your hight is :: " + floatnum);
        // True of False input
        // input type nextBoolean
        System.out.println("Enter true or fales :: ");
        boolean bo = sc.nextBoolean();
        System.out.println("You enter :: " + bo);
        // This help to store short numbers example 5000,3222,43 etc
        // input type nextshort
        System.out.println("Enter short number :: ");
        short sh = sc.nextShort();
        System.out.println("your short" + sh);
        // nextLong is used for storing long numbers
        // input type nextLong
        System.out.println("Enter long number :: ");
        long lo = sc.nextLong();
        System.out.println("Your long number is :: " + lo);

    }
}
