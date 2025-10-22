class HelloWorld {
    public static void slop(int num) {
        for (int a = 1; a <= num; a++) {
            for (int b = 1; b <= num - a; b++) {
                System.out.print(" ");
            }
            for (int c = 1; c <= num; c++) {
                System.out.print("*");
            }
            System.out.println("");
        }
    }

    public static void main(String[] args) {
        slop(10);
    }
}