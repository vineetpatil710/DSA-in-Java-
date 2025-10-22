class HelloWorld {
    public static void update(int marks[]) {
        // for loop add 1 num to all num
        for (int i = 0; i < marks.length; i++) {
            marks[i] += +6;
        }
    }
    public static void main(String[] args) {
        // marks num send to update
        int marks[] = { 564, 44, 34 };
        update(marks);
        for (int i = 0; i < marks.length; i++) {
            System.out.print(marks[i] + " ");
        }
        System.out.println("");
    }
}