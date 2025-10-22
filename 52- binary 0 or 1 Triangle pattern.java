class HelloWorld {
    public static void main(String[] args) {
        int sum = 0;
        for (int i = 1; i <= 10; i++) {
            for (int a = 1; a <= i; a++) {
                sum++;
                // if sum is even then print 0
                if (sum % 2 == 0) {
                    System.out.print(0);
                    // else sum is odd then print 0
                } else {
                    System.out.print(1);
                }

            }
            System.out.println();
        }
    }
}