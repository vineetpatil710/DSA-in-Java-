class HelloWorld {
    public static void main(String[] args) {
        int sum = 0;
        for (int i = 1; i <= 10; i++) {
            for (int a = 1; a <= i; a++) {
                sum++;
                // printing sum and go on adding in this loop
                System.out.print(sum);
            }
            System.out.println();
        }
    }
}