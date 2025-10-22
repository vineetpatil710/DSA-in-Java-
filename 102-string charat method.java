class HelloWorld {
    public static void printletters(String text) {
        for (int i = 0; i < text.length(); i++) {
            System.out.print(text.charAt(i) + " ");
        }                                
    }

    public static void main(String[] args) {
        String text = "vineet patil";
        printletters(text);

    }
}