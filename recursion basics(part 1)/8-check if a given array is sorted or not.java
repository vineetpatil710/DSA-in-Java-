class HelloWorld {
    // This method checks if the array is sorted in ascending order
    public static boolean isSorted(int arr[], int n) {
        // Base case: if we've reached the end of the array, return true
        if (n == arr.length - 1) {
            return true;
        }
        // If the current element is greater than the next element, return false
        if (arr[n] > arr[n + 1]) {
            return false;
        }
        // Recursively check the rest of the array
        return isSorted(arr, n + 1);
    }

    public static void main(String[] args) {
        // Define an array of integers
        int arr[] = {1, 2, 3, 4, 5,6};
        // Call the isSorted method starting from the first element (index 0)
        // and print the result to the console
        System.out.println(isSorted(arr, 0));
    }
}
