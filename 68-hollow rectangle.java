class HelloWorld {
    public static void HR(int totoRows, int totoCols) {
        for (int i = 1; i <= totoRows; i++) {
            for (int a = 1; a <= totoCols; a++) {
                if (i == 1 || i == totoRows || a == 1 || a == totoCols) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        HR(12, 12);
    }
}