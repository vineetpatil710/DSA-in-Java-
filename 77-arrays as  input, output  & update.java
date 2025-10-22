import java.util.Scanner;
class HelloWorld {
    public static void main(String[] args) {
        // diclaring array
        int marks[] = new int[100];
        Scanner sc = new Scanner(System.in);
        // inputing the num and storing in
        System.out.println("Enter marks ::");
        marks[0] = sc.nextInt();// phy
        marks[1] = sc.nextInt();// chem
        marks[2] = sc.nextInt();// math
        // printing the output of marks place [0]
        System.out.println("phy " + marks[0]);
        // printing the output of marks place [1]
        System.out.println("chem " + marks[1]);
        // printing the output of marks place [2]
        System.out.println("math " + marks[2]);
        // update function
        // update the marks[2] =97;
        marks[2] = 97;
        // adding 10 ot marks[1]
        marks[1] = marks[1] + 10;
        System.out.println("adding 10 marks[1] to " + marks[1]);
        System.out.println("marks[2]= " + marks[2]);
        // finding average of 3 marks
        int sum = marks[0] + marks[1] + marks[2] / 3;
        System.out.println("average of 3 marks  " + sum + " %");
        // length of marks is 100
        // marks.length used to print
        System.out.println("length of marks.length " + marks.length);
    }
}