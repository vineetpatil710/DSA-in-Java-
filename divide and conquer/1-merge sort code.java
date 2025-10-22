class HelloWorld {
    // Merge Sort function: Recursively divides the array into two halves and sorts them
    public static void mergeSort(int arr[], int si, int ei) {
        // Base case: If the starting index is greater than or equal to the ending index, the array has one or no elements
        // and is already sorted.
        if (si >= ei) {
            return;
        }
        
        // Calculate the middle index of the array segment
        int mid = si + (ei - si) / 2;
        
        // Recursively sort the left half of the array
        mergeSort(arr, si, mid);      // Left part
        
        // Recursively sort the right half of the array
        mergeSort(arr, mid + 1, ei);  // Right part
        
        // Merge the two sorted halves
        merge(arr, si, ei, mid);      // Merge sorted parts
    }

    // Merge function: Merges two sorted subarrays into a single sorted array
    public static void merge(int arr[], int si, int ei, int mid) {
        // Create a temporary array to hold the merged result
        int[] temp = new int[ei - si + 1];
        
        // Pointers for traversing the left and right subarrays
        int i = si;    // Starting index of the left subarray
        int j = mid + 1; // Starting index of the right subarray
        int k = 0;    // Starting index of the merged array
        
        // Merge the two subarrays into temp[]
        // Compare elements from the left and right subarrays and copy the smaller element into temp[]
        while (i <= mid && j <= ei) {
            if (arr[i] < arr[j]) {
                temp[k] = arr[i];
                i++;
            } else {
                temp[k] = arr[j];
                j++;
            }
            k++;
        }

        // Copy the remaining elements of the left subarray, if any
        // If there are any elements left in the left subarray, they are already in order
        while (i <= mid) {
            temp[k++] = arr[i++];
        }

        // Copy the remaining elements of the right subarray, if any
        // If there are any elements left in the right subarray, they are already in order
        while (j <= ei) {
            temp[k++] = arr[j++];
        }

        // Copy the merged elements from temp[] back into the original array arr[]
        for (k = 0, i = si; k < temp.length; k++, i++) {
            arr[i] = temp[k];
        }
    }

    // Main method to test the merge sort
    public static void main(String[] args) {
        // Initialize an array with some unsorted values
        int arr[] = {6, 3, 9, 5, 2, 8};
        
        // Call mergeSort to sort the array
        mergeSort(arr, 0, arr.length - 1);

        // Print the sorted array to verify the result
        for (int num : arr) {
            System.out.print(num + " ");
        }
    }
}
