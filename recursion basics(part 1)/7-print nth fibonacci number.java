class HelloWorld {
    // Method to compute the nth Fibonacci number
    public static int fib(int n) {
        // Base cases: if n is 0 or 1, return n
        if (n == 0 || n == 1) {
            return n;
        }
        // Recursive calls: compute the (n-1)th and (n-2)th Fibonacci numbers
        int f1 = fib(n - 1);
        int f2 = fib(n - 2);
        // Sum the results of the recursive calls to get the nth Fibonacci number
        int fn = f1 + f2;
        // Return the nth Fibonacci number
        return fn;
    }

    public static void main(String[] args) {
        // Compute and print the 10th Fibonacci number
        System.out.println(fib(10));
    }
}
