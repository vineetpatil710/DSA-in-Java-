class HelloWorld {
    // Method to compute the factorial of a number n
    public static int fact(int n) {
        // Base case: if n is 0, return 1 (since 0! = 1)
        if (n == 0) {
            return 1;
        }
        // Recursive call to compute (n-1)!
        int fnm1 = fact(n - 1);
        // Compute n! by multiplying n with (n-1)!
        int fn = n * fnm1;
        // Return the computed factorial
        return fn;
    }

    public static void main(String[] args) {
        // Initialize an integer variable n with the value 5
        int n = 5;
        // Print the factorial of n by calling the fact method
        System.out.println(fact(n));
    }
}
