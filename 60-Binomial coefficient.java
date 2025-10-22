class HelloWorld {
    public static int fac(int n) {
        // f=1
        int f = 1;
        // for loop used to caculate factorial
        for (int i = 1; i <= n; i++) {
            f = f * i;
        }
        // return factorial
        return f;
    }

    public static int b(int n, int r) {
        int fn = fac(n);
        int fr = fac(r);
        int rmf = fac(n - r);
        int bio = fn / (fr * rmf);
        return bio;
    }

    public static void main(String[] args) {
        System.out.println(b(3, 23));

    }
}