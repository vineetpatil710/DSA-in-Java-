class HelloWorld {
    public static void star(int n) {
        int time = n;
        for (int a = 1; a <= time; a++) {
            for (int b = 2; b <= time - a + 1; b++) {
                System.out.print(" ");
            }
            for (int b = 1; b <= a; b++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        star(5);

    }
}
