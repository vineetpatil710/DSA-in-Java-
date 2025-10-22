class HelloWorld {
    // same sum and same varible give error
    public static int sum(int a, int b) {
        int sum = a + b;
        return sum;
    }

    public static int sum(int a, int b, int c) {
        int sum = a + b + c;
        return sum;
    }

    public static float sum(float a, float b) {
        float sum = a + b;
        return sum;
    }

    public static void main(String[] args) {
        System.out.println(sum(10, 30));
        System.out.println(sum(10, 10, 10));
        System.out.println(sum(10.10f, 1.90f));

    }
}