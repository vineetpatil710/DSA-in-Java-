class HelloWorld {
    // This method prints the numbers from n down to 1 in descending order
    public static void printdec(int n) {
        // Base case: if n is 1, print 1 and return from the function
        if (n == 1) {
            System.out.println(1);
            return;
        }
        // Print the current value of n
        System.out.println(n);
        // Recursive call: call printdec with n-1
        printdec(n - 1);
    }

    public static void main(String[] args) {
        // Initialize an integer variable n with the value 10
        int n = 10;
        // Call the printdec method with n to start the recursion
        printdec(n);
    }
}