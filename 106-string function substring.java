class HelloWorld {
    public static String print(String text, int si, int ei) {
        String a = "";
        for (int i = si; i < ei; i++) {
            a += text.charAt(i);
        }
        return a;
    }
    public static void main(String[] args) {
        String text = "vineet.p.patil";
        System.out.println(print(text, 3, 7));
        // inbuilt substring function
        System.out.println("inbuilt substring function");
        System.out.println(text.substring(2, 6));

    }
}