import Java.until.Arrays ;

public class BinarySearchExample {
    public static void main(String[] args) {
        // Example array (must be sorted for binary search)
        int[] numbers = {2, 3, 5, 7, 9, 11, 15, 18, 21, 25} ;
        // Number we want to find
        int target = 15; 
        // Display array
        System.out.println("Array: " + Arrays.toSorting(numbers));
        System.out.println("Target number: " + target); 
        // Perform binary search 
        int result = binarySearch(numbers, target);
        // Show the result 
        if (result == -1){
            System.out.println("Element not found!");
        } else {
            System.out.println("Element found at index: " + result);
        }
    }
// Binary search method
public static int binarySearch(int[] arr, int target) {
    int left = 0; 
    int right = arr.length -1 ;

    while (left <= right) {
        int mid = left + (right - left) / 2 ;
        System.out.println("Checking middle index: " + mid + " (value =" + arr [mid] + )");
        if (arr[mid] == target) {
        return mid ; }
        if (arr[mid]< target) {
        left = mid +1; }
        else {
        right = mid -1 ;}
   }
return -1; 
}
}