class HelloWorld {
    public static void main(String[] args) {
        char a = 65;
        // System.out.print(a);

        for (int i = 1; i <= 10; i++) {
            for (int e = 1; e <= i; e++) {
                System.out.print(a);
                a++;
            }
            System.out.println();
        }
    }
}