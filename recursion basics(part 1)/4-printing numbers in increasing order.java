class HelloWorld {
    // Method to print numbers from 1 to n in increasing order
    public static void printInc(int n) {
        // Base case: if n is 1, print 1 and return
        if (n == 1) {
            System.out.println(1);
            return;
        }
        // Recursive call: print numbers from 1 to n-1 first
        printInc(n - 1);
        // Print the current value of n after the recursive call
        System.out.println(n);
    }

    public static void main(String[] args) {
        // Initialize an integer variable n with the value 10
        int n = 10;
        // Call the printInc method with n to start the recursion
        printInc(n);
    }
}
