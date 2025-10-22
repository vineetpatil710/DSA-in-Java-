class HelloWorld {
    public static void countingSort(int arr[]) {
        int larges = Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++) {
            larges = Math.max(larges, arr[i]);
        }
        int count[] = new int[larges + 1];
        for (int i = 0; i < arr.length; i++) {
            count[arr[i]]++;
        }
        int j = 0;
        for (int i = 0; i < count.length; i++) {
            while (count[i] > 0) {
                arr[j] = i;
                j++;
                count[i]--;
            }
        }
    }

    public static void print(int arr[]) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }

    public static void main(String[] args) {
        int arr[] = { 9, 8, 7, 6, 5, 4, 3, 42, 3, 4, 6, 5, 7 };
        countingSort(arr);
        print(arr);
    }
}