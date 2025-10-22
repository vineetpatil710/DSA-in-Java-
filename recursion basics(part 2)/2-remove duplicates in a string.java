class HelloWorld {

    // This method removes duplicates from a given string and prints the result
    public static void removeDublicates(String str, int idx, StringBuilder newStr, boolean map[]) {
        // Base case: if the index is equal to the length of the string, print the result and return
        if (idx == str.length()) {
            System.out.println(newStr);
            return;
        }

        // Get the current character at the index
        char currChar = str.charAt(idx);

        // Check if the character has already been encountered
        if (map[currChar - 'a'] == true) {
            // If yes, skip adding this character and move to the next index
            removeDublicates(str, idx + 1, newStr, map);
        } else {
            // If no, mark this character as encountered
            map[currChar - 'a'] = true;
            // Append the current character to the new string and proceed to the next index
            removeDublicates(str, idx + 1, newStr.append(currChar), map);
        }
    }

    // Main method to test the removeDublicates function
    public static void main(String[] args) {
        // Initialize a string with duplicates
        String str = "abgcfdaebdcgfg";
        // Call the removeDublicates method with initial parameters
        removeDublicates(str, 0, new StringBuilder(""), new boolean[26]);
    }
}
