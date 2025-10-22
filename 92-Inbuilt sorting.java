import java.util.Arrays;
import java.util.Collections;

class HelloWorld {
    public static void printarr(int arr[]) {
        for (int a = 0; a < arr.length; a++) {
            System.out.print(arr[a] + "  ");
        }
    }

    public static void main(String[] args) {
        int arr[] = { 9, 8, 7, 6, 5, 4, 3, 2, 1 };
        // Arrays.sort used for arranging in increasing order
        Arrays.sort(arr);
        printarr(arr);
        System.out.println();
        // Arrays.sort(arr, 0, 6); used for arranging in increasing order from index 0
        // to index 6
        int arr1[] = { 9, 8, 7, 6, 5, 4, 3, 2, 1 };
        Arrays.sort(arr1, 0, 6);
        printarr(arr1);
        /// used for arranging in decreasing order from index 0 to index 6
        // but its giving error
        Integer arr3[] = { 9, 8, 7, 6, 5, 4, 3, 2, 1 };
        Arrays.sort(arr3, 0, 6, Collections.reverseOrder());
        for (Integer a = 0; a < arr3.length; a++) {
            System.out.print(arr3[a] + "  ");
        }

    }
}
