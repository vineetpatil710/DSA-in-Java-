class HelloWorld {
    
    // Method to print all elements of an array separated by spaces
    public static void printArr(int arr[]) {
        // Loop through each index of the array
        for (int z = 0; z <= arr.length - 1; z++) {
            // Print the element at index 'z' followed by a space
            System.out.print(arr[z] + " ");
        }
        // Move to the next line after printing all elements
        System.out.println();
    }
    
    // Method to perform QuickSort on a subarray from index 'si' to 'ei'
    public static void QuickSort(int arr[], int si, int ei) {
        // Base case: if the start index is not less than the end index, return (no need to sort)
        if (si >= ei) {
            return;
        }
        // Partition the array and get the index of the pivot element
        int pidx = partition(arr, si, ei);
        // Recursively apply QuickSort to the left subarray (elements before the pivot index)
        QuickSort(arr, si, pidx - 1);
        // Recursively apply QuickSort to the right subarray (elements after the pivot index)
        QuickSort(arr, pidx + 1, ei);
    }
    
    // Method to partition the array around a pivot element
    public static int partition(int arr[], int si, int ei) {
        // Choose the last element as the pivot
        int pivot = arr[ei];
        // Index of the smaller element (initially one less than the start index)
        int i = si - 1;
        
        // Loop through the array from 'si' to 'ei - 1'
        for (int j = si; j < ei; j++) {
            // If the current element is less than or equal to the pivot
            if (arr[j] <= pivot) {
                // Increment the index of the smaller element
                i++;
                // Swap the current element with the element at the index of the smaller element
                int temp = arr[j];
                arr[j] = arr[i];
                arr[i] = temp;
            }
        }
        // Place the pivot element in its correct position
        i++;
        int temp = pivot;
        arr[ei] = arr[i];
        arr[i] = temp;
        // Return the index of the pivot element
        return i;
    }
    
    // Main method to execute the program
    public static void main(String[] args) {
        // Initialize an array with unsorted integers
        int arr[] = {7, 2, -5, 4, 9, 8, 5, -6, 6, -4, 1, -6, -10};
        // Call QuickSort on the entire array from index 0 to the last index
        QuickSort(arr, 0, arr.length - 1);
        // Print the sorted array
        printArr(arr);
    }
}
