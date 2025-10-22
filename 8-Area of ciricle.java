import java.util.Scanner;

//code to find area  of circle
class HelloWorld {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Center circle radius :: ");
        float r = sc.nextFloat();
        float sum = 3.14f * r * r;
        System.out.println("Area of circle is :: " + sum);

    }
}