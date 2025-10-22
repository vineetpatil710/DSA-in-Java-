class HelloWorld {
    // Recursively generates and prints all binary strings of length `n` without consecutive '1's.
    // Parameters:
    // n - the length of the binary string to be generated
    // lastPlace - indicates if the last character added was '0' or '1'
    // str - the current binary string being built
    
    public static void printBinaryString(int n, int lastPlace, String str) {
        // Base case: when `n` is 0, print the complete binary string `str`
        if (n == 0) {
            System.out.println(str);
            return;
        }
        // Recursive case: add '0' to the current string and continue
        printBinaryString(n - 1, 0, str + "0");
        
        // Recursive case: add '1' to the current string only if the last character was not '1'
        if (lastPlace == 0) {
            printBinaryString(n - 1,1, str + "1");
        }
    }

    // Main method to initiate the binary string generation
    public static void main(String[] args) {
        // Generate and print all binary strings of length 3 with no consecutive '1's
        printBinaryString(3, 0, "");
    }
}
//Summary:
// printBinaryString Method: Generates binary strings of length n where no two consecutive '1's are allowed. It uses recursion to build the string and prints it when the length reaches zero.
// Base Case: Prints the string when the length n is zero.
// Recursive Case: Adds '0' and '1' to the string based on constraints (no consecutive '1's), and continues to generate further strings.
// main Method: Calls printBinaryString to start generating binary strings of length 3.