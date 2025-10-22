class HelloWorld {
    public static boolean isPrime(int n) {
        // for loop up to square root of n
        for (int i = 2; i <= Math.sqrt(n); i++) {
            // caculating prime or not
            // it is not prime return false else go in
            if (n % i == 0) {
                return false;
            }
        }
        // return true;
        return true;
    }

    public static void primeInRange(int n) {
        // for loop to n
        for (int i = 2; i <= n; i++) {
            // i is send to isPrime if true go on or go to for loop
            if (isPrime(i)) {
                System.out.println(i);
            }
        }
    }

    public static void main(String[] args) {
        // sending num to primeInRange
        primeInRange(12);
    }
}