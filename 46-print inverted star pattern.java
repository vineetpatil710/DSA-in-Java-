class HelloWorld {
    public static void main(String[] args) {
        int n = 10;
        // 1 for loop print line of stars
        for (int line = 1; line <= n; line++) {
            // 2 for loop print stars of one line
            for (int star = 1; star <= n - line; star++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}