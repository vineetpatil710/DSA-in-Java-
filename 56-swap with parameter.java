class HelloWorld {
    public static int swap(int a, int b) {
        int sw = a;
        a = b;
        b = sw;
        // call by value meaning it will copy the value form main
        System.out.println("call by value a in swap " + a);
        System.out.println("call by value b in swap " + b);

        return 10;

    }

    public static void main(String[] args) {
        int a = 99;
        int b = 5;
        swap(a, b);
        // call by reference
        System.out.println("call by value a " + a);
        System.out.println("call by value b  " + b);
    }
}