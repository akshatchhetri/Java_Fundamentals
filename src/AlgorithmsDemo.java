/**
 * AlgorithmsDemo.java
 *
 * Classic algorithm implementations: binary search and quicksort,
 * written from scratch to demonstrate understanding of time complexity
 * and in-place array manipulation.
 */
public class AlgorithmsDemo {

    // Binary search: O(log n), array must be sorted
    static int binarySearch(int[] arr, int target) {
        int low = 0, high = arr.length - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (arr[mid] == target) return mid;
            if (arr[mid] < target) low = mid + 1;
            else high = mid - 1;
        }
        return -1; // not found
    }

    // Quicksort: average O(n log n), in-place partitioning
    static void quicksort(int[] arr, int low, int high) {
        if (low < high) {
            int pivotIndex = partition(arr, low, high);
            quicksort(arr, low, pivotIndex - 1);
            quicksort(arr, pivotIndex + 1, high);
        }
    }

    private static int partition(int[] arr, int low, int high) {
        int pivot = arr[high];
        int i = low - 1;
        for (int j = low; j < high; j++) {
            if (arr[j] < pivot) {
                i++;
                swap(arr, i, j);
            }
        }
        swap(arr, i + 1, high);
        return i + 1;
    }

    private static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    public static void main(String[] args) {
        int[] data = {9, 3, 7, 1, 8, 2, 5};

        System.out.println("Before sort: " + java.util.Arrays.toString(data));
        quicksort(data, 0, data.length - 1);
        System.out.println("After sort:  " + java.util.Arrays.toString(data));

        int target = 7;
        int index = binarySearch(data, target);
        System.out.println("Binary search for " + target + " found at index: " + index);
    }
}
