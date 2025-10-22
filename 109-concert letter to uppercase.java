class HelloWorld {
    // Method to capitalize the first letter of each word in a given text
    public static String captil(String text) {
        // StringBuffer is used for creating a mutable sequence of characters
        StringBuffer sb = new StringBuffer("");
        // Convert the first character of the text to uppercase and append to sb
        char ch = Character.toUpperCase(text.charAt(0));
        sb.append(ch);
        // Loop through the rest of the characters in the text
        for (int i = 1; i < text.length(); i++) {
            // If a space is found and it's not the last character
            if (text.charAt(i) == ' ' && i < text.length() - 1) {
                // Append the space to sb
                sb.append(text.charAt(i));
                // Move to the next character and convert it to uppercase
                i++;
                sb.append(Character.toUpperCase(text.charAt(i)));
            } else {
                // If it's not a space, just append the current character
                sb.append(text.charAt(i));
            }
        }
        // Return the modified string
        return sb.toString();
    }

    // Main method to test the captil method
    public static void main(String[] args) {
        // Example input string
        String text = "this is me vineet form mumbai";
        // Print the result of the captil method
        System.out.println(captil(text));
    }
}
