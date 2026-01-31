public class BinarySearchExample {

    // Binary search method
    public static int binarySearch(int[] arr, int key) {
        int low = 0;
        int high = arr.length - 1;

        while (low <= high) {
            int mid = (low + high) / 2;

            if (arr[mid] == key) {
                return mid; // element found
            } else if (arr[mid] < key) {
                low = mid + 1; // search right half
            } else {
                high = mid - 1; // search left half
            }
        }
        return -1; // element not found
    }

    public static void main(String[] args) {
        int[] numbers = {5, 10, 15, 20, 25, 30, 35};
        int key = 25;

        int resu
