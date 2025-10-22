class HelloWorld {
    // Method to compute the sum of numbers from 1 to n
    public static int calcSum(int n) {
        // Base case: if n is 1, return 1
        if (n == 1) {
            return 1;
        }
        // Recursive call to compute the sum of numbers from 1 to (n-1)
        int sum1 = calcSum(n - 1);
        // Compute the sum of numbers from 1 to n by adding n to the sum of numbers from 1 to (n-1)
        int sn = n + sum1;
        // Return the computed sum
        return sn;
    }

    public static void main(String[] args) {
        // Initialize an integer variable n with the value 5
        int n = 5;
        // Print the sum of numbers from 1 to n by calling the calcSum method
        System.out.println(calcSum(n));
    }
}
