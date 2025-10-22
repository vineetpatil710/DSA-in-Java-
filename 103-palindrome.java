class HelloWorld {
    public static boolean ispalindrome(String name) {
        for (int i = 0; i < name.length() / 2; i++) {
            int n = name.length();
            if (name.charAt(i) != name.charAt(n - 1 - i)) {
                // not a palandrome
                return false;

            }
        }
        return true;
    }

    public static void main(String[] args) {
        String name = "qwertyuuytre5wq";
        if (ispalindrome(name)) {
            System.out.println(name + " is palindrome");
        } else {
            System.out.println(name + " is not a palindrome");
        }

    }
}