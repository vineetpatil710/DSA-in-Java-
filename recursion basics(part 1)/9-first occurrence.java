class HelloWorld {
    // This method finds the first occurrence of a key in the array
    public static int firstOccurrence(int arr[], int key, int i) {
        // Base case: If the index reaches the end of the array, return -1 (key not found)
        if (i == arr.length) {
            return -1;
        }
        // If the current element is the key, return the current index
        if (arr[i] == key) {
            return i;
        }
        // Recursively call the method with the next index
        return firstOccurrence(arr, key, i + 1);
    }

    public static void main(String[] args) {
        int arr[] = {1, 2, 3, 4, 5, 6, 4, 4}; // Define the array
        System.out.println(firstOccurrence(arr, 4, 0)); // Print the first occurrence of the key '4' starting from index 0
    }
}
