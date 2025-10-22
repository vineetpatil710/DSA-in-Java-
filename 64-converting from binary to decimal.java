class HelloWorld {
    public static void dectobin(int bin) {
        int mynum = bin;
        int pow = 0;
        int dec = 0;
        // while (bin > 0) {
        // int lastdigit = bin % 10;
        // dec = dec + (lastdigit * (int) Math.pow(2, pow));
        // pow++;
        // bin = bin / 10;
        // }
        // System.out.println("Decimal of " + mynum + "=" + dec);

        for (; bin > 0; pow++) {
            int lastdigit = bin % 10;
            dec = dec + (lastdigit * (int) Math.pow(2, pow));
            bin = bin / 10;
        }
        System.out.println("Decimal of " + mynum + "=" + dec);

    }

    public static void main(String[] argss) {
        dectobin(111);
    }
}