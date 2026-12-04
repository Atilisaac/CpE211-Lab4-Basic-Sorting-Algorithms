/**
 * Basic comparison-based sorting algorithms for integer arrays.
 *
 * The one-argument methods print the array before and after sorting, as the
 * workbook requires. The two-argument overloads are silent and record operation
 * counters in a SortStats object.
 *
 * All three algorithms sort in ascending order and use O(1) auxiliary space.
 * No Java library sorting method is used.
 */
public class BasicSorts {

    /**
     * Bubble Sort with an early-exit flag.
     * Best case: O(n) for already-sorted input. Average/worst: O(n^2).
     */
    public static void bubbleSort(int[] arr) {
        requireArray(arr);
        System.out.print("Before: ");
        printArray(arr);

        SortStats stats = new SortStats();
        bubbleSort(arr, stats);

        System.out.print("After:  ");
        printArray(arr);
        System.out.println("Bubble Sort: " + stats);
    }

    /**
     * Silent, instrumented Bubble Sort used by tests and the demo.
     */
    public static void bubbleSort(int[] arr, SortStats stats) {
        requireArray(arr);
        requireStats(stats);

        for (int pass = 0; pass < arr.length - 1; pass++) {
            boolean swapped = false;

            for (int j = 0; j < arr.length - 1 - pass; j++) {
                stats.recordComparison();

                if (arr[j] > arr[j + 1]) {
                    swap(arr, j, j + 1, stats);
                    swapped = true;
                }
            }

            if (!swapped) {
                break;
            }
        }
    }

    /**
     * Selection Sort. Comparisons are O(n^2) in every case; swaps are skipped
     * when the minimum is already in place.
     */
    public static void selectionSort(int[] arr) {
        requireArray(arr);
        System.out.print("Before: ");
        printArray(arr);

        SortStats stats = new SortStats();
        selectionSort(arr, stats);

        System.out.print("After:  ");
        printArray(arr);
        System.out.println("Selection Sort: " + stats);
    }

    /**
     * Silent, instrumented Selection Sort used by tests and the demo.
     */
    public static void selectionSort(int[] arr, SortStats stats) {
        requireArray(arr);
        requireStats(stats);

        for (int i = 0; i < arr.length - 1; i++) {
            int minIndex = i;

            for (int j = i + 1; j < arr.length; j++) {
                stats.recordComparison();

                if (arr[j] < arr[minIndex]) {
                    minIndex = j;
                }
            }

            if (minIndex != i) {
                swap(arr, i, minIndex, stats);
            }
        }
    }

    /**
     * Stable Insertion Sort. Equal elements are never shifted, so their
     * original relative order is preserved.
     */
    public static void insertionSort(int[] arr) {
        requireArray(arr);
        System.out.print("Before: ");
        printArray(arr);

        SortStats stats = new SortStats();
        insertionSort(arr, stats);

        System.out.print("After:  ");
        printArray(arr);
        System.out.println("Insertion Sort: " + stats);
    }

    /**
     * Silent, instrumented Insertion Sort used by tests and the demo.
     *
     * Each shift is one array write. The final key placement is also one write.
     * Insertion Sort performs no swaps.
     */
    public static void insertionSort(int[] arr, SortStats stats) {
        requireArray(arr);
        requireStats(stats);

        for (int i = 1; i < arr.length; i++) {
            int key = arr[i];
            int j = i - 1;

            while (j >= 0) {
                stats.recordComparison();

                if (arr[j] <= key) {
                    break;
                }

                arr[j + 1] = arr[j];
                stats.recordWrite();
                j--;
            }

            arr[j + 1] = key;
            stats.recordWrite();
        }
    }

    /**
     * Prints an integer array in [a, b, c] form.
     */
    public static void printArray(int[] arr) {
        if (arr == null) {
            System.out.println("null");
            return;
        }

        System.out.print("[");
        for (int i = 0; i < arr.length; i++) {
            if (i > 0) {
                System.out.print(", ");
            }
            System.out.print(arr[i]);
        }
        System.out.println("]");
    }

    private static void swap(int[] arr, int i, int j, SortStats stats) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
        stats.recordSwap();
    }

    private static void requireArray(int[] arr) {
        if (arr == null) {
            throw new IllegalArgumentException("Array must not be null");
        }
    }

    private static void requireStats(SortStats stats) {
        if (stats == null) {
            throw new IllegalArgumentException("SortStats must not be null");
        }
    }
}
