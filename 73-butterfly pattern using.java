class HelloWorld {
    public static void num(int n) {
        for (int a = 1; a <= n; a++) {
            for (int b = 1; b <= a; b++) {
                System.out.print("*");
            }
            for (int b = 1; b <= n - a; b++) {
                System.out.print("  ");
            }

            for (int b = 1; b <= a; b++) {
                System.out.print("*");
            }

            System.out.println();
        }
        for (int a = 2; a <= n; a++) {
            for (int b = 1; b <= n - a; b++) {
                System.out.print("*");
            }
            for (int b = 1; b <= a; b++) {
                System.out.print("  ");
            }

            for (int b = 1; b <= n - a; b++) {
                System.out.print("*");
            }

            System.out.println();
        }

    }

    public static void main(String[] args) {
        num(40);
    }
}