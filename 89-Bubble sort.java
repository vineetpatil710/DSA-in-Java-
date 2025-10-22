//Bubble sort used for arranging in ascending or descending order
class HelloWorld {
    public static void bubbleSort(int arr[]) {
        for (int a = 0; a < arr.length - 1; a++) {
            for (int b = 0; b < arr.length - 1 - a; b++) {
                if (arr[b] > arr[b + 1]) {
                    int swap = arr[b];
                    arr[b] = arr[b + 1];
                    arr[b + 1] = swap;
                }
            }
        }
    }

    public static void printarr(int arr[]) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + "  ");
        }
    }

    public static void main(String[] args) {
        int arr[] = { 0, 9, 8, 7, 6, 5, 4, 3, 2, 1, 10 };
        bubbleSort(arr);
        printarr(arr);
    }
}