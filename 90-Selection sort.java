class HelloWorld {
    public static void selectionsort(int arr[]) {
        for (int i = 0; i < arr.length - 1; i++) {

            int minpos = i;
            for (int a = i + 1; a < arr.length; a++) {
                if (arr[minpos] > arr[a]) {
                    minpos = a;

                }
            }
            int temp = arr[minpos];
            arr[minpos] = arr[i];
            arr[i] = temp;
        }

    }

    public static void printarr(int arr[]) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + "  ");
        }
    }

    public static void main(String[] args) {
        int arr[] = { 9, 8, 7, 6, 5, 4, 3, 2, 1 };
        selectionsort(arr);
        printarr(arr);
    }
}