class HelloWorld {
    public static void main(String[] args) {
        // 1 for loop print line
        for (int i = 1; i <= 10; i++) {
            // 2 for loop print num
            for (int a = 1; a <= i; a++) {
                System.out.print(a);
            }
            System.out.println();
        }
    }
}