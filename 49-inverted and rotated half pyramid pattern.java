class HelloWorld {
    public static void main(String[] args) {
        int time = 10;
        // 1 for loop print star and space
        for (int line = 1; line <= time; line++) {
            // 2 for loop print space
            for (int space = 1; space <= line; space++) {
                System.out.print(" ");
            } // 3 for loop print star
            for (int star = 1; star <= time - line + 1; star++) {
                System.out.print("*");
            } // Ofter 2 for loop and 2 loop print space
            System.out.println("");
        }

    }
}