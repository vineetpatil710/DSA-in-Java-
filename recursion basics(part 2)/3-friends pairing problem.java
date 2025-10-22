class HelloWorld {

    // This method calculates the number of ways to pair friends, given the total number of friends `n`.
    public static int friendParing(int n) {
        // Base cases:
        // If there is only one friend, there is only one way to arrange them (no pairing).
        // If there are two friends, there are two ways: either pair them together or leave them unpaired.
        if (n == 1 || n == 2) {
            return n;
        }

        // Recursive calls:
        // Calculate the number of ways to pair `n-1` friends.
        int fnm1 = friendParing(n - 1);
        // Calculate the number of ways to pair `n-2` friends.
        int fnm2 = friendParing(n - 2);

        // Calculate the number of ways to pair the remaining friends.
        // The expression `(n-1)*fnm2` seems to be a mistake. It should instead be the combination of choosing one friend from `n-1` friends and pairing them with one of the `n-2` remaining friends.
        int pairWays = (n - 1) * fnm2;

        // Total ways to arrange `n` friends is:
        // - The number of ways to arrange `n-1` friends, and
        // - The number of ways to pair the remaining friends (`pairWays`).
        int totway = fnm1 + pairWays;

        // Return the total number of ways to arrange `n` friends.
        return totway;
    }

    // Main method to test the friendParing function
    public static void main(String[] args) {
        // Print the number of ways to pair 3 friends
        System.out.println(friendParing(3));
    }
}
