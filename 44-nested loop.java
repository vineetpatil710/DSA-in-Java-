class HelloWorld {
    public static void main(String[] args) {
        for (int i = 0; i <= 100; i++) {
            
            for (int a = 0; a <= 10; a++) {

                int sum = 0;

                if (a % 2 == 0) {

                    while (sum <= a) {
                        System.out.print("*");
                        sum++;
                    }
                } else if (a % 2 != 0) {

                    System.out.println("");

                }
            }
        }
    }
}