class HelloWorld {
    public static void num(int n) {
        int sun = 1;
        for (int i = 1; i <= n; i++) {
            for (int a = 1; a <= n - i; a++) {
                System.out.print(sun);
                sun++;
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        num(10);
    }
}