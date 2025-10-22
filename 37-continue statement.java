class HelloWorld {
    public static void main(String[] args) {
        for (int num = 0; num <= 100; num++) {
            // if statement consist of continue statement only alove to print odd num
            if (num % 2 == 0) {
                continue;
            }
            // printing the numbers which has been allowed
            System.out.println(num);

        }

    }
}