class HelloWorld {
    public static void main(String[] args) {
        // 1 for loop used to print line of stars
        for (int a = 0; a <= 10; a++) {
            // 2 for loop print stars when b<=a;
            for (int b = 0; b <= a; b++) {
                System.out.print("*");
            }
            // after second loop print next line(go to next line)
            System.out.println();
        }
    }
}