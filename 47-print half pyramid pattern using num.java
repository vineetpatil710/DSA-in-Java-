class HelloWorld {
    public static void main(String[] args) {
        // 1 for loop print line
        for (int num = 1; num <= 10; num++) {
            // 2 for loop print num
            for (int n = 1; n <= num; n++) {
                System.out.print(n);
            }
            // next line ofter for loop
            System.out.println();
        }
    }
}