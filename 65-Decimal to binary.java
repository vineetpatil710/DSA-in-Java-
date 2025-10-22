class HelloWorld {
    public static void DecToBin(int dec) {
        int bin = 0;
        int pow = 0;
        while (dec > 0) {
            int rem = dec % 2;
            bin = bin + (rem * ((int) Math.pow(10, pow)));
            pow++;
            dec = dec / 2;
        }
        System.out.println(bin);
    }

    public static void main(String[] args) {
        DecToBin(10);
    }
}