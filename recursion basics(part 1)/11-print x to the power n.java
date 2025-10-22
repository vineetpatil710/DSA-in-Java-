class HelloWorld {
  // This method calculates the power of a number x raised to n (x^n)
  public static int power(int x, int n) {
      // Base case: any number raised to the power of 0 is 1
      if (n == 0) {
          return 1;
      }
      // Recursive case: power(x, n-1) calculates x^(n-1)
      int xnm1 = power(x, n - 1);
      // Multiply x by the result of power(x, n-1) to get x^n
      int xn = x * xnm1;
      // Return the calculated power
      return xn;
      // Alternatively, the line above can be simplified to:
      // return x * power(x, n - 1);
  }

  // Main method to test the power function
  public static void main(String[] args) {
      // Print the result of 2 raised to the power of 10
      System.out.println(power(2, 10));
  }
}
