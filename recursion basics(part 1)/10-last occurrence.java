class HelloWorld {
    // This method finds the first occurrence of a key in the array
    public static int lastOccurrence(int arr[], int key, int i) {
      if (i==arr.length) {
        return -1;
      }
      int isFound=lastOccurrence(arr, key, i+1);
      if (isFound ==-1 && arr[i]== key){
        return i;
      }
      return isFound;
    }

    public static void main(String[] args) {
        int arr[] = {1, 2, 3, 4, 5, 6, 4, 7}; // Define the array
        System.out.println(lastOccurrence(arr, 4, 0)); // Print the first occurrence of the key '4' starting from index 0
    }
}
