class HelloWorld {

    // This method performs a binary search on a rotated sorted array to find the index of the target element.
    public static int scarch(int arr[], int tar, int si, int ei) {
        // Base case: If the search range is invalid (start index is greater than end index), return -1.
        if (si > ei) {
            return -1;
        }
        
        // Calculate the middle index of the current search range.
        int mid = si + (ei - si) / 2;

        // Check if the middle element is the target element.
        if (arr[mid] == tar) {
            return mid; // Target found, return the index.
        }

        // Determine which part of the array is sorted.
        if (arr[si] <= arr[mid]) {
            // Left part is sorted.
            if (arr[si] <= tar && tar <= arr[mid]) {
                // Target is within the sorted left part. Recursively search in the left part.
                return scarch(arr, tar, si, mid - 1);
            } else {
                // Target is not in the sorted left part. Recursively search in the right part.
                return scarch(arr, tar, mid + 1, ei);
            }
        } else {
            // Right part is sorted.
            if (arr[mid] <= tar && tar <= arr[ei]) {
                // Target is within the sorted right part. Recursively search in the right part.
                return scarch(arr, tar, mid + 1, ei);
            } else {
                // Target is not in the sorted right part. Recursively search in the left part.
                return scarch(arr, tar, si, mid - 1);
            }
        }
    }

    public static void main(String[] args) {
        // Define a rotated sorted array.
        int arr[] = {4, 5, 6, 7, 0, 1, 2};
        // Define the target value to search for.
        int target = 0;
        // Call the scarch method to find the index of the target value in the array.
        int taridx = scarch(arr, target, 0, arr.length - 1);
        // Print the index of the target value.
        System.out.println(taridx);
    }
}
