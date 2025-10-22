class HelloWorld {

    // This method solves the tiling problem using recursion
    public static int tilingProblem(int n) {
        // Base case: If n is 0 or 1, there's only one way to tile (by doing nothing or placing one tile)
        if (n == 0 || n == 1) {
            return 1;
        }

        // Recursive calls to find the number of ways to tile for n-1 and n-2
        int fnm1 = tilingProblem(n - 1); // Number of ways to tile for n-1
        int fnm2 = tilingProblem(n - 2); // Number of ways to tile for n-2

        // Total ways to tile for n is the sum of ways to tile for n-1 and n-2
        int totWays = fnm1 + fnm2;

        // Return the total number of ways to tile for n
        return totWays;
    }

    // Main method to test the tilingProblem function
    public static void main(String[] args) {
        // Call tilingProblem with n = 4 and print the result
        System.out.println(tilingProblem(4)); 
    }
}
