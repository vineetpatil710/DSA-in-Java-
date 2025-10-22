class HelloWorld {
    public static void printpairs(int num[]) {
        for (int i = 0; i < num.length; i++) {
            int curr = num[i];
            for (int a = i + 1; a < num.length; a++) {
                System.out.print("(" + curr + "," + num[a] + ")");
            }
            System.out.println("");
        }
    }

    public static void main(String[] args) {
        int num[] = { 1, 2, 3, 4 };
        printpairs(num);
    }
}