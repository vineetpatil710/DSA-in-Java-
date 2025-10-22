class HelloWorld {
    // paramater
    public static int mul(int a, int b) {
        int sum = a * b;
        return sum;
    }

    public static void main(String[] args) {
        // diclare a=5 and b=10
        int a = 5;
        int b = 10;
        int sum = mul(a, b);
        System.out.println(sum);
        sum = mul(12, 32);
        System.out.println(sum);

    }
}