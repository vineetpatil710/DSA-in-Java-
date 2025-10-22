class HelloWorld {
    public static int largest(int num[]) {
        int larg = Integer.MIN_VALUE;
        int smallest = Integer.MAX_VALUE;
        for (int i = 0; i < num.length; i++) {
            if (larg < num[i]) {
                larg = num[i];
            }
            if (smallest > num[i]) {
                smallest = num[i];
            }
        }
        System.out.println("smallest number is " + smallest);
        return larg;
    }

    public static void main(String[] args) {
        int num[] = { 7, 3, 324, 4344, 234, 2432344 };
        System.out.println("Largest num is :: " + largest(num));
    }
}