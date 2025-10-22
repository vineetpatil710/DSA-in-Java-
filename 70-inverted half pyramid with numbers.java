class HelloWorld {
    public static void num(int n) {
        for (int i = 1; i <= n; i++) {
            for (int a = 1; a <= n - i; a++) {
                System.out.print(a);
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        num(50);
    }
}