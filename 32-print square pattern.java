class HelloWorld {
    public static void main(String[] args) {
        // 1 for loop
        for (int i = 0; i <= 1000; i++) {
            // 2 for loop
            for (int n = 0; n <= 50; n++) {
                int sum = 0;
                // if statement
                if (n % 2 == 0) {
                    while (sum <= n) {
                        System.out.print("*");
                        sum++;
                    }
                } else if (n % 2 != 0) {
                    System.out.println("");
                }
            }
        }
    }
}