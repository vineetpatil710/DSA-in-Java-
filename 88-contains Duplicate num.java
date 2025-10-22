class HelloWorld {

    public static boolean containsDuplicate(int num[]) {
        for (int i = 0; i < num.length - 1; i++) {
            for (int a = i + 1; a < num.length; a++) {
                if (num[i] == num[a]) {
                    return true;
                }
            }
        }
        return false;
    }

    public static void main(String[] args) {
        int num[] = { 1, 2, 7, 4, 5, 5};
        System.out.println(containsDuplicate(num));

    }
}