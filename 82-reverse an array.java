class HelloWorld {
    public static void reverse(int number[]) {

        int first = 0, last = number.length - 1;

        while (first < last) {
            int temp = number[last];
            number[last] = number[first];
            number[first] = temp;
            first++;
            last--;
        }
    }

    public static void main(String[] args) {
        // arrays in number
        int number[] = { 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13 };
        // for loop to print arrays
        for (int i = 0; i < number.length; i++) {
            System.out.print(number[i] + " ");
        }
        System.out.println("");
        System.out.println("//////////////////////");
        // sending arrays to void reverse
        reverse(number);
        // printing the changed arrays by reverse
        for (int i = 0; i < number.length; i++) {
            System.out.print(number[i] + " ");
        }
    }
}