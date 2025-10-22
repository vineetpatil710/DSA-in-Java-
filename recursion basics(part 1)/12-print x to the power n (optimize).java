class HelloWorld {
    // This method calculates the power of a number x raised to n (x^n)
    // using an optimized approach to reduce the number of multiplications
    public static int poweroptimize(int x, int n) {
        // Base case: any number raised to the power of 0 is 1
        if (n == 0) {
            return 1;
        }
        // Calculate x^(n/2) recursively and store it in halfPower
        int halfPower = poweroptimize(x, n / 2);
        // Square the result of halfPower to get (x^(n/2))^2
        int halfPowerSq = halfPower * halfPower;
        
        // If n is odd, multiply the result by x one more time
        if (n % 2 != 0) {
            halfPowerSq = x * halfPowerSq;
        }
        // Return the calculated power
        return halfPowerSq;
    }
  
    // Main method to test the power function
    public static void main(String[] args) {
        // Print the result of 2 raised to the power of 10
        System.out.println(poweroptimize(2, 10));
    }
}
