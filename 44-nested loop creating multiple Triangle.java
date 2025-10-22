class HelloWorld {
    public static void main(String[] args) {
        // for loop use for print multiple trangle
        for (int i = 0; i <= 100; i++) {
            // for loop used to print trangle
            for (int a = 0; a <= 10; a++) {

                int sum = 1;
                // if statement used to print * when a%2!=0
                if (a % 2 != 0) {
                    // while loop used to print * until sum<=a;
                    while (sum <= a) {
                        System.out.print("*");
                        // sum=sum+sum;
                        sum++;
                    }
                    // else enter next line
                } else if (a % 2 == 0) {
                    System.out.println("");
                }
            }
        }
    }
}