class HelloWorld {
    public static void trangle(int row) {
        for (int a = 1; a <= row; a++) {
            for (int b = 1; b <= a; b++) {
                if ((a + b) % 2 == 0) {
                    System.out.print(1);
                } else if ((a + b) % 2 != 0) {
                    System.out.print(0);
                }
            }
            System.out.println();
        }

    }

    public static void main(String[] args) {
        trangle(5);

    }
}