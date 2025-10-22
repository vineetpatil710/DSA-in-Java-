class HelloWorld {
    public static void tr(int n) {
        for (int a = 1; a <= n; a++) {
            for (int b = 1; b <= n - a; b++) {
                System.out.print(" ");
            }
            for (int c = 1; c <= n; c++) {
                if (a == 1 || a == n || c == 1 || c == n) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        tr(50);
    }
}
