class HelloWorld {
    public static void main(String[] args) {
        // 1 for loop
        for (int i = 0; i <= 100; i++) {
            // 2 for loop
            for (int n = 0; n <= 10; n++) {
                int sum = 1;
                // if statement
                if (n % 2 != 0) {
                    // print *
                    while (sum <= n) {
                        System.out.print("*");
                        sum++;
                    }
                } else if (n % 2 == 0) {
                    System.out.println("");
                }
            }
        }
    }
}