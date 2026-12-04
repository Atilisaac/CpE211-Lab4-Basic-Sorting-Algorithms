import java.util.Arrays;

/**
 * Demonstrates the Lab 4 sorting work:
 * - before/after array output and counters for the three algorithms;
 * - stable Student sorting by grade and alphabetical sorting by name;
 * - comparison/write/swap counts for sorted, reverse-sorted, and
 *   duplicate-heavy datasets at three sizes.
 */
public class SortingDemo {

    public static void main(String[] args) {
        demonstrateArraySorts();
        demonstrateStudentSorts();
        demonstrateDatasetComparison();
    }

    private static void demonstrateArraySorts() {
        System.out.println("=== Task 1: Array-Based Sorting ===");
        int[] original = {7, 3, 9, 2, 5};

        int[] bubble = Arrays.copyOf(original, original.length);
        System.out.println("Bubble Sort before: " + Arrays.toString(bubble));
        SortStats bubbleStats = new SortStats();
        BasicSorts.bubbleSort(bubble, bubbleStats);
        System.out.println("Bubble Sort after:  " + Arrays.toString(bubble));
        System.out.println("Bubble Sort stats:  " + bubbleStats);
        System.out.println();

        int[] selection = Arrays.copyOf(original, original.length);
        System.out.println("Selection Sort before: " + Arrays.toString(selection));
        SortStats selectionStats = new SortStats();
        BasicSorts.selectionSort(selection, selectionStats);
        System.out.println("Selection Sort after:  " + Arrays.toString(selection));
        System.out.println("Selection Sort stats:  " + selectionStats);
        System.out.println();

        int[] insertion = Arrays.copyOf(original, original.length);
        System.out.println("Insertion Sort before: " + Arrays.toString(insertion));
        SortStats insertionStats = new SortStats();
        BasicSorts.insertionSort(insertion, insertionStats);
        System.out.println("Insertion Sort after:  " + Arrays.toString(insertion));
        System.out.println("Insertion Sort stats:  " + insertionStats);
        System.out.println();
    }

    private static void demonstrateStudentSorts() {
        System.out.println("=== Task 2: Object-Based Sorting ===");

        Student[] byGrade = {
            new Student("Alice", 90),
            new Student("Bob", 85),
            new Student("Cara", 90),
            new Student("Dan", 85),
            new Student("Eve", 90)
        };

        System.out.println("Before grade sort: " + Arrays.toString(byGrade));
        StudentSorter.sortByGrade(byGrade);
        System.out.println("After grade sort:  " + Arrays.toString(byGrade));
        System.out.println("Stable tie check:  Bob stays before Dan; "
            + "Alice stays before Cara before Eve.");
        System.out.println();

        Student[] byName = {
            new Student("Charlie", 88),
            new Student("alice", 91),
            new Student("Bob", 75)
        };

        System.out.println("Before name sort: " + Arrays.toString(byName));
        StudentSorter.sortByName(byName);
        System.out.println("After name sort:  " + Arrays.toString(byName));
        System.out.println();
    }

    private static void demonstrateDatasetComparison() {
        System.out.println("=== Dataset Comparison ===");
        System.out.printf(
            "%-16s %6s %-12s %12s %10s %10s%n",
            "Shape", "Size", "Algorithm", "Comparisons", "Writes", "Swaps"
        );

        int[] sizes = {10, 100, 1000};
        // "shuffled" is a reproducible unsorted sample, not a statistical average.
        String[] shapes = {"sorted", "reverse", "duplicate-heavy", "shuffled", "all-equal"};

        for (String shape : shapes) {
            for (int size : sizes) {
                int[] base = buildDataset(shape, size);
                runBubble(shape, size, base);
                runSelection(shape, size, base);
                runInsertion(shape, size, base);
            }
            System.out.println();
        }
    }

    private static int[] buildDataset(String shape, int size) {
        int[] data = new int[size];

        for (int i = 0; i < size; i++) {
            if (shape.equals("sorted")) {
                data[i] = i;
            } else if (shape.equals("reverse")) {
                data[i] = size - i;
            } else if (shape.equals("all-equal")) {
                data[i] = 7;
            } else if (shape.equals("shuffled")) {
                data[i] = i;
            } else {
                // Duplicate-heavy but deterministic: 0, 1, 2, 3, 4, 0, 1, ...
                data[i] = i % 5;
            }
        }

        if (shape.equals("shuffled")) {
            shuffleDeterministically(data);
        }

        return data;
    }

    private static void shuffleDeterministically(int[] data) {
        long seed = 20261205L;

        for (int i = data.length - 1; i > 0; i--) {
            seed = (seed * 1103515245L + 12345L) & 0x7fffffffL;
            int j = (int) (seed % (i + 1));

            int temp = data[i];
            data[i] = data[j];
            data[j] = temp;
        }
    }

    private static void runBubble(String shape, int size, int[] base) {
        int[] data = Arrays.copyOf(base, base.length);
        SortStats stats = new SortStats();
        BasicSorts.bubbleSort(data, stats);
        printRow(shape, size, "Bubble", stats);
    }

    private static void runSelection(String shape, int size, int[] base) {
        int[] data = Arrays.copyOf(base, base.length);
        SortStats stats = new SortStats();
        BasicSorts.selectionSort(data, stats);
        printRow(shape, size, "Selection", stats);
    }

    private static void runInsertion(String shape, int size, int[] base) {
        int[] data = Arrays.copyOf(base, base.length);
        SortStats stats = new SortStats();
        BasicSorts.insertionSort(data, stats);
        printRow(shape, size, "Insertion", stats);
    }

    private static void printRow(String shape, int size, String algorithm, SortStats stats) {
        System.out.printf(
            "%-16s %6d %-12s %12d %10d %10d%n",
            shape,
            size,
            algorithm,
            stats.getComparisons(),
            stats.getWrites(),
            stats.getSwaps()
        );
    }
}
