class HelloWorld {
    public static void main(String[] args) {
        int time = 50;
        for (int i = 1; i <= time; i++) {
            for (int a = 1; a <= i; a++) {
                System.out.print("*");
            }
            for (int c = 1; c <= time - i; c++) {
                System.out.print(" ");
            }
            for (int d = 1; d <= time - i; d++) {
                System.out.print(" ");
            }
            for (int z = 1; z <= i; z++) {
                System.out.print("*");
            }

            System.out.println();

        }

        for (int i = 1; i <= time; i++) {
            for (int c = 1; c <= time - i; c++) {
                System.out.print("*");
            }
            for (int a = 1; a <= i; a++) {
                System.out.print(" ");
            }

            for (int z = 1; z <= i; z++) {
                System.out.print(" ");
            }

            for (int d = 1; d <= time - i; d++) {
                System.out.print("*");
            }

            System.out.println();

        }

    }
}