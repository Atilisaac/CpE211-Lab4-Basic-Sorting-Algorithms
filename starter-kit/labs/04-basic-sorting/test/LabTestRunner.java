import java.util.Arrays;

public class LabTestRunner {
    public static void main(String[] args) {
        requireAssertionsEnabled();

        int failures = 0;

        // Supplied test and the student-authored tests added in Phase 2.
        failures += runTest(
            "Supplied: bubbleSort [5, 3, 1]",
            LabTestRunner::testSuppliedBubbleSort
        );
        failures += runTest(
            "Student-authored: bubbleSort duplicate values",
            LabTestRunner::testBubbleSortDuplicates
        );
        failures += runTest(
            "Student-authored: bubbleSort reverse-sorted input",
            LabTestRunner::testBubbleSortReverseSorted
        );
        failures += runTest(
            "Boundary: bubbleSort empty input",
            LabTestRunner::testBubbleSortEmpty
        );
        failures += runTest(
            "Boundary: bubbleSort single item",
            LabTestRunner::testBubbleSortSingle
        );
        failures += runTest(
            "Boundary: bubbleSort already sorted",
            LabTestRunner::testBubbleSortAlreadySorted
        );

        // Acceptance matrix across all three algorithms.
        failures += runTest(
            "All sorts: empty input",
            LabTestRunner::testAllSortsEmpty
        );
        failures += runTest(
            "All sorts: single item",
            LabTestRunner::testAllSortsSingle
        );
        failures += runTest(
            "All sorts: two items",
            LabTestRunner::testAllSortsTwoItems
        );
        failures += runTest(
            "All sorts: already sorted",
            LabTestRunner::testAllSortsAlreadySorted
        );
        failures += runTest(
            "All sorts: reverse sorted",
            LabTestRunner::testAllSortsReverseSorted
        );
        failures += runTest(
            "All sorts: duplicate values",
            LabTestRunner::testAllSortsDuplicates
        );
        failures += runTest(
            "All sorts: all values equal",
            LabTestRunner::testAllSortsAllEqual
        );
        failures += runTest(
            "All sorts: negative and extreme values",
            LabTestRunner::testAllSortsExtremes
        );

        // Instrumentation.
        failures += runTest(
            "Counters: empty input has zero operations",
            LabTestRunner::testEmptyInputCounters
        );
        failures += runTest(
            "Counters: bubbleSort small input",
            LabTestRunner::testBubbleSortCounts
        );
        failures += runTest(
            "Counters: selectionSort small input",
            LabTestRunner::testSelectionSortCounts
        );
        failures += runTest(
            "Counters: insertionSort small input",
            LabTestRunner::testInsertionSortCounts
        );
        failures += runTest(
            "Counters: formula checks at n = 10",
            LabTestRunner::testFormulaCountsForSizeTen
        );
        failures += runTest(
            "Counters: formula checks at n = 100 and n = 1000",
            LabTestRunner::testFormulaCountsForLargerSizes
        );
        failures += runTest(
            "Counters: manual trace array [7, 3, 9, 2, 5]",
            LabTestRunner::testManualTraceCounts
        );
        failures += runTest(
            "Counters: SortStats reset",
            LabTestRunner::testSortStatsReset
        );

        // Additional correctness checks.
        failures += runTest(
            "Correctness: one-argument display methods sort",
            LabTestRunner::testOneArgumentDisplayMethods
        );
        failures += runTest(
            "Correctness: larger deterministic unsorted input",
            LabTestRunner::testLargerDeterministicInput
        );

        // Task 2: object-based sorting.
        failures += runTest(
            "Students: stable grade ties",
            LabTestRunner::testStableTiesByGrade
        );
        failures += runTest(
            "Students: alphabetical by name",
            LabTestRunner::testSortByName
        );
        failures += runTest(
            "Students: case-insensitive name tie is stable",
            LabTestRunner::testNameSortCaseTieStability
        );
        failures += runTest(
            "Students: information preserved by grade sort",
            LabTestRunner::testStudentInformationPreservedByGrade
        );
        failures += runTest(
            "Students: information preserved by name sort",
            LabTestRunner::testStudentInformationPreservedByName
        );
        failures += runTest(
            "Students: empty input",
            LabTestRunner::testStudentEmpty
        );
        failures += runTest(
            "Students: single input",
            LabTestRunner::testStudentSingle
        );

        // Invalid-operation contracts.
        failures += runTest(
            "Invalid: null int array rejected",
            LabTestRunner::testNullArrayRejected
        );
        failures += runTest(
            "Invalid: null instrumented inputs rejected",
            LabTestRunner::testNullInstrumentedInputsRejected
        );
        failures += runTest(
            "Invalid: null student array rejected",
            LabTestRunner::testNullStudentArrayRejected
        );
        failures += runTest(
            "Invalid: null student element rejected",
            LabTestRunner::testNullStudentElementRejected
        );
        failures += runTest(
            "Invalid: null student element in name sort rejected",
            LabTestRunner::testSortByNameNullElementRejected
        );
        failures += runTest(
            "Invalid: blank student name rejected",
            LabTestRunner::testInvalidStudentNameRejected
        );

        if (failures > 0) {
            System.out.println();
            System.out.println(failures + " test(s) failed.");
            System.exit(1);
        }

        System.out.println();
        System.out.println("Test passed.");
    }

    private static void requireAssertionsEnabled() {
        boolean enabled = false;
        assert enabled = true;
        if (!enabled) {
            throw new IllegalStateException(
                "Assertions are disabled. Run with: java -ea -cp out LabTestRunner"
            );
        }
    }

    private static int runTest(String name, Runnable test) {
        try {
            test.run();
            System.out.println("PASS: " + name);
            return 0;
        } catch (AssertionError error) {
            System.out.println("FAIL: " + name);
            System.out.println("      " + error.getMessage());
            return 1;
        } catch (RuntimeException error) {
            System.out.println("ERROR: " + name);
            System.out.println("      " + error);
            return 1;
        }
    }

    private static void assertStats(
            long expectedComparisons,
            long expectedWrites,
            long expectedSwaps,
            SortStats stats,
            String caseName) {
        assert stats.getComparisons() == expectedComparisons
            : caseName + ": expected comparisons " + expectedComparisons
                + ", got " + stats.getComparisons();
        assert stats.getWrites() == expectedWrites
            : caseName + ": expected writes " + expectedWrites
                + ", got " + stats.getWrites();
        assert stats.getSwaps() == expectedSwaps
            : caseName + ": expected swaps " + expectedSwaps
                + ", got " + stats.getSwaps();
    }

    private static void assertAllSorts(int[] input, int[] expected, String caseName) {
        int[] bubble = Arrays.copyOf(input, input.length);
        BasicSorts.bubbleSort(bubble, new SortStats());
        assert Arrays.equals(bubble, expected)
            : caseName + " (bubble): expected " + Arrays.toString(expected)
                + ", got " + Arrays.toString(bubble);

        int[] selection = Arrays.copyOf(input, input.length);
        BasicSorts.selectionSort(selection, new SortStats());
        assert Arrays.equals(selection, expected)
            : caseName + " (selection): expected " + Arrays.toString(expected)
                + ", got " + Arrays.toString(selection);

        int[] insertion = Arrays.copyOf(input, input.length);
        BasicSorts.insertionSort(insertion, new SortStats());
        assert Arrays.equals(insertion, expected)
            : caseName + " (insertion): expected " + Arrays.toString(expected)
                + ", got " + Arrays.toString(insertion);
    }

    private static void assertSortedAndSameMultiset(
            int[] original,
            int[] sorted,
            String caseName) {
        assert sorted.length == original.length
            : caseName + ": length changed from " + original.length
                + " to " + sorted.length;

        for (int i = 1; i < sorted.length; i++) {
            assert sorted[i - 1] <= sorted[i]
                : caseName + ": not sorted at index " + i
                    + ": " + Arrays.toString(sorted);
        }

        int[] counts = new int[100];
        for (int value : original) {
            counts[value]++;
        }
        for (int value : sorted) {
            counts[value]--;
        }
        for (int value = 0; value < counts.length; value++) {
            assert counts[value] == 0
                : caseName + ": count changed for value " + value;
        }
    }

    private static void assertThrowsIllegalArgument(
            Runnable action,
            String description,
            String expectedMessagePart) {
        boolean threw = false;
        String actualMessage = null;

        try {
            action.run();
        } catch (IllegalArgumentException error) {
            threw = true;
            actualMessage = error.getMessage();
        }

        assert threw : description + " should throw IllegalArgumentException";
        assert actualMessage != null && actualMessage.contains(expectedMessagePart)
            : description + ": expected message containing \""
                + expectedMessagePart + "\", got " + actualMessage;
    }

    // Supplied test from the starter kit. Preserved exactly.
    private static void testSuppliedBubbleSort() {
        int [] numbers = {5, 3, 1};

        BasicSorts.bubbleSort(numbers);

        assert Arrays.equals(numbers, new int[]{1, 3, 5}) 
        : "BubbleSort failed";  
    }

    // Student-authored test: duplicate values must be sorted and preserved.
    private static void testBubbleSortDuplicates() {
        int[] numbers = {3, 1, 3, 2, 1};

        BasicSorts.bubbleSort(numbers);

        assert Arrays.equals(numbers, new int[]{1, 1, 2, 3, 3})
            : "BubbleSort failed on duplicates: expected [1, 1, 2, 3, 3], got "
                + Arrays.toString(numbers);
    }

    // Student-authored test: reverse-sorted input must become ascending.
    private static void testBubbleSortReverseSorted() {
        int[] numbers = {5, 4, 3, 2, 1};

        BasicSorts.bubbleSort(numbers);

        assert Arrays.equals(numbers, new int[]{1, 2, 3, 4, 5})
            : "BubbleSort failed on reverse-sorted input: expected [1, 2, 3, 4, 5], got "
                + Arrays.toString(numbers);
    }

    private static void testBubbleSortEmpty() {
        int[] numbers = {};

        BasicSorts.bubbleSort(numbers);

        assert numbers.length == 0
            : "BubbleSort should leave an empty array empty, got length " + numbers.length;
    }

    private static void testBubbleSortSingle() {
        int[] numbers = {42};

        BasicSorts.bubbleSort(numbers);

        assert Arrays.equals(numbers, new int[]{42})
            : "BubbleSort should not change a single-item array, got "
                + Arrays.toString(numbers);
    }

    private static void testBubbleSortAlreadySorted() {
        int[] numbers = {1, 2, 3, 4, 5};

        BasicSorts.bubbleSort(numbers);

        assert Arrays.equals(numbers, new int[]{1, 2, 3, 4, 5})
            : "BubbleSort should leave an already-sorted array unchanged, got "
                + Arrays.toString(numbers);
    }

    private static void testAllSortsEmpty() {
        assertAllSorts(new int[]{}, new int[]{}, "empty input");
    }

    private static void testAllSortsSingle() {
        assertAllSorts(new int[]{42}, new int[]{42}, "single item");
    }

    private static void testAllSortsTwoItems() {
        assertAllSorts(new int[]{2, 1}, new int[]{1, 2}, "two items");
    }

    private static void testAllSortsAlreadySorted() {
        assertAllSorts(
            new int[]{1, 2, 3, 4, 5},
            new int[]{1, 2, 3, 4, 5},
            "already sorted"
        );
    }

    private static void testAllSortsReverseSorted() {
        assertAllSorts(
            new int[]{5, 4, 3, 2, 1},
            new int[]{1, 2, 3, 4, 5},
            "reverse sorted"
        );
    }

    private static void testAllSortsDuplicates() {
        assertAllSorts(
            new int[]{3, 1, 3, 2, 1},
            new int[]{1, 1, 2, 3, 3},
            "duplicate values"
        );
    }

    private static void testAllSortsAllEqual() {
        assertAllSorts(
            new int[]{7, 7, 7, 7},
            new int[]{7, 7, 7, 7},
            "all values equal"
        );
    }

    private static void testAllSortsExtremes() {
        assertAllSorts(
            new int[]{Integer.MAX_VALUE, Integer.MIN_VALUE, 0, -1, 1},
            new int[]{Integer.MIN_VALUE, -1, 0, 1, Integer.MAX_VALUE},
            "negative and extreme values"
        );
    }

    private static void testEmptyInputCounters() {
        int[] empty = {};

        SortStats bubbleStats = new SortStats();
        BasicSorts.bubbleSort(empty, bubbleStats);
        assertStats(0, 0, 0, bubbleStats, "bubbleSort empty input");

        SortStats selectionStats = new SortStats();
        BasicSorts.selectionSort(empty, selectionStats);
        assertStats(0, 0, 0, selectionStats, "selectionSort empty input");

        SortStats insertionStats = new SortStats();
        BasicSorts.insertionSort(empty, insertionStats);
        assertStats(0, 0, 0, insertionStats, "insertionSort empty input");
    }

    private static void testBubbleSortCounts() {
        int[] numbers = {5, 3, 1};
        SortStats stats = new SortStats();
        BasicSorts.bubbleSort(numbers, stats);
        assert Arrays.equals(numbers, new int[]{1, 3, 5})
            : "bubbleSort counts: array not sorted";
        assertStats(3, 6, 3, stats, "bubbleSort [5, 3, 1]");

        int[] sorted = {1, 2, 3, 4, 5};
        SortStats sortedStats = new SortStats();
        BasicSorts.bubbleSort(sorted, sortedStats);
        assertStats(4, 0, 0, sortedStats, "bubbleSort sorted input");

        int[] reverse = {5, 4, 3, 2, 1};
        SortStats reverseStats = new SortStats();
        BasicSorts.bubbleSort(reverse, reverseStats);
        assertStats(10, 20, 10, reverseStats, "bubbleSort reverse input");

        int[] duplicates = {3, 1, 3, 2, 1};
        SortStats duplicateStats = new SortStats();
        BasicSorts.bubbleSort(duplicates, duplicateStats);
        assert Arrays.equals(duplicates, new int[]{1, 1, 2, 3, 3})
            : "bubbleSort duplicate counts: array not sorted";
        assertStats(10, 12, 6, duplicateStats, "bubbleSort duplicates");
    }

    private static void testSelectionSortCounts() {
        int[] numbers = {5, 3, 1};
        SortStats stats = new SortStats();
        BasicSorts.selectionSort(numbers, stats);
        assert Arrays.equals(numbers, new int[]{1, 3, 5})
            : "selectionSort counts: array not sorted";
        assertStats(3, 2, 1, stats, "selectionSort [5, 3, 1]");

        int[] sorted = {1, 2, 3, 4, 5};
        SortStats sortedStats = new SortStats();
        BasicSorts.selectionSort(sorted, sortedStats);
        assertStats(10, 0, 0, sortedStats, "selectionSort sorted input");

        int[] reverse = {5, 4, 3, 2, 1};
        SortStats reverseStats = new SortStats();
        BasicSorts.selectionSort(reverse, reverseStats);
        assertStats(10, 4, 2, reverseStats, "selectionSort reverse input");

        int[] duplicates = {3, 1, 3, 2, 1};
        SortStats duplicateStats = new SortStats();
        BasicSorts.selectionSort(duplicates, duplicateStats);
        assert Arrays.equals(duplicates, new int[]{1, 1, 2, 3, 3})
            : "selectionSort duplicate counts: array not sorted";
        assertStats(10, 6, 3, duplicateStats, "selectionSort duplicates");
    }

    private static void testInsertionSortCounts() {
        int[] numbers = {5, 3, 1};
        SortStats stats = new SortStats();
        BasicSorts.insertionSort(numbers, stats);
        assert Arrays.equals(numbers, new int[]{1, 3, 5})
            : "insertionSort counts: array not sorted";
        assertStats(3, 5, 0, stats, "insertionSort [5, 3, 1]");

        int[] sorted = {1, 2, 3, 4, 5};
        SortStats sortedStats = new SortStats();
        BasicSorts.insertionSort(sorted, sortedStats);
        assertStats(4, 4, 0, sortedStats, "insertionSort sorted input");

        int[] reverse = {5, 4, 3, 2, 1};
        SortStats reverseStats = new SortStats();
        BasicSorts.insertionSort(reverse, reverseStats);
        assertStats(10, 14, 0, reverseStats, "insertionSort reverse input");

        int[] duplicates = {2, 1, 2, 1};
        SortStats duplicateStats = new SortStats();
        BasicSorts.insertionSort(duplicates, duplicateStats);
        assert Arrays.equals(duplicates, new int[]{1, 1, 2, 2})
            : "insertionSort duplicates: array not sorted";
        assertStats(5, 6, 0, duplicateStats, "insertionSort duplicates");
    }

    private static void testFormulaCountsForSizeTen() {
        int[] sorted = new int[10];
        for (int i = 0; i < sorted.length; i++) {
            sorted[i] = i;
        }

        SortStats bubbleStats = new SortStats();
        BasicSorts.bubbleSort(Arrays.copyOf(sorted, sorted.length), bubbleStats);
        assertStats(9, 0, 0, bubbleStats, "bubbleSort sorted n=10");

        SortStats selectionStats = new SortStats();
        BasicSorts.selectionSort(Arrays.copyOf(sorted, sorted.length), selectionStats);
        assertStats(45, 0, 0, selectionStats, "selectionSort sorted n=10");

        SortStats insertionStats = new SortStats();
        BasicSorts.insertionSort(Arrays.copyOf(sorted, sorted.length), insertionStats);
        assertStats(9, 9, 0, insertionStats, "insertionSort sorted n=10");
    }

    private static void testFormulaCountsForLargerSizes() {
        int[] sorted100 = new int[100];
        for (int i = 0; i < sorted100.length; i++) {
            sorted100[i] = i;
        }

        SortStats bubbleSorted100 = new SortStats();
        BasicSorts.bubbleSort(Arrays.copyOf(sorted100, sorted100.length), bubbleSorted100);
        assertStats(99, 0, 0, bubbleSorted100, "bubbleSort sorted n=100");

        SortStats selectionSorted100 = new SortStats();
        BasicSorts.selectionSort(
            Arrays.copyOf(sorted100, sorted100.length),
            selectionSorted100
        );
        assertStats(4950, 0, 0, selectionSorted100, "selectionSort sorted n=100");

        SortStats insertionSorted100 = new SortStats();
        BasicSorts.insertionSort(
            Arrays.copyOf(sorted100, sorted100.length),
            insertionSorted100
        );
        assertStats(99, 99, 0, insertionSorted100, "insertionSort sorted n=100");

        int[] reverse100 = new int[100];
        for (int i = 0; i < reverse100.length; i++) {
            reverse100[i] = reverse100.length - i;
        }

        SortStats bubbleReverse100 = new SortStats();
        BasicSorts.bubbleSort(Arrays.copyOf(reverse100, reverse100.length), bubbleReverse100);
        assertStats(4950, 9900, 4950, bubbleReverse100, "bubbleSort reverse n=100");

        SortStats selectionReverse100 = new SortStats();
        BasicSorts.selectionSort(
            Arrays.copyOf(reverse100, reverse100.length),
            selectionReverse100
        );
        assertStats(4950, 100, 50, selectionReverse100, "selectionSort reverse n=100");

        SortStats insertionReverse100 = new SortStats();
        BasicSorts.insertionSort(
            Arrays.copyOf(reverse100, reverse100.length),
            insertionReverse100
        );
        assertStats(4950, 5049, 0, insertionReverse100, "insertionSort reverse n=100");

        int[] sorted1000 = new int[1000];
        for (int i = 0; i < sorted1000.length; i++) {
            sorted1000[i] = i;
        }

        SortStats selectionSorted1000 = new SortStats();
        BasicSorts.selectionSort(
            Arrays.copyOf(sorted1000, sorted1000.length),
            selectionSorted1000
        );
        assertStats(499500, 0, 0, selectionSorted1000, "selectionSort sorted n=1000");
    }

    private static void testManualTraceCounts() {
        int[] bubble = {7, 3, 9, 2, 5};
        SortStats bubbleStats = new SortStats();
        BasicSorts.bubbleSort(bubble, bubbleStats);
        assert Arrays.equals(bubble, new int[]{2, 3, 5, 7, 9})
            : "manual trace bubble: array not sorted";
        assertStats(10, 12, 6, bubbleStats, "manual trace bubbleSort");

        int[] selection = {7, 3, 9, 2, 5};
        SortStats selectionStats = new SortStats();
        BasicSorts.selectionSort(selection, selectionStats);
        assert Arrays.equals(selection, new int[]{2, 3, 5, 7, 9})
            : "manual trace selection: array not sorted";
        assertStats(10, 4, 2, selectionStats, "manual trace selectionSort");

        int[] insertion = {7, 3, 9, 2, 5};
        SortStats insertionStats = new SortStats();
        BasicSorts.insertionSort(insertion, insertionStats);
        assert Arrays.equals(insertion, new int[]{2, 3, 5, 7, 9})
            : "manual trace insertion: array not sorted";
        assertStats(8, 10, 0, insertionStats, "manual trace insertionSort");
    }

    private static void testSortStatsReset() {
        SortStats stats = new SortStats();
        stats.recordComparison();
        stats.recordWrite();
        stats.recordSwap();

        assert stats.getComparisons() == 1
            : "SortStats comparisons should be 1, got " + stats.getComparisons();
        assert stats.getWrites() == 3
            : "SortStats writes should be 3, got " + stats.getWrites();
        assert stats.getSwaps() == 1
            : "SortStats swaps should be 1, got " + stats.getSwaps();

        stats.reset();

        assert stats.getComparisons() == 0
            : "SortStats reset comparisons should be 0, got " + stats.getComparisons();
        assert stats.getWrites() == 0
            : "SortStats reset writes should be 0, got " + stats.getWrites();
        assert stats.getSwaps() == 0
            : "SortStats reset swaps should be 0, got " + stats.getSwaps();
    }

    private static void testOneArgumentDisplayMethods() {
        int[] selection = {3, 1, 2};
        BasicSorts.selectionSort(selection);
        assert Arrays.equals(selection, new int[]{1, 2, 3})
            : "one-argument selectionSort did not sort, got "
                + Arrays.toString(selection);

        int[] insertion = {3, 1, 2};
        BasicSorts.insertionSort(insertion);
        assert Arrays.equals(insertion, new int[]{1, 2, 3})
            : "one-argument insertionSort did not sort, got "
                + Arrays.toString(insertion);
    }

    private static void testLargerDeterministicInput() {
        int[] original = new int[100];
        long seed = 20261205L;

        for (int i = 0; i < original.length; i++) {
            seed = (seed * 1103515245L + 12345L) & 0x7fffffffL;
            original[i] = (int) (seed % 100);
        }

        int[] bubble = Arrays.copyOf(original, original.length);
        BasicSorts.bubbleSort(bubble, new SortStats());
        assertSortedAndSameMultiset(original, bubble, "larger bubble");

        int[] selection = Arrays.copyOf(original, original.length);
        BasicSorts.selectionSort(selection, new SortStats());
        assertSortedAndSameMultiset(original, selection, "larger selection");

        int[] insertion = Arrays.copyOf(original, original.length);
        BasicSorts.insertionSort(insertion, new SortStats());
        assertSortedAndSameMultiset(original, insertion, "larger insertion");
    }

    private static void testStableTiesByGrade() {
        Student[] students = {
            new Student("Alice", 90),
            new Student("Bob", 85),
            new Student("Cara", 90),
            new Student("Dan", 85),
            new Student("Eve", 90)
        };

        StudentSorter.sortByGrade(students);

        Student[] expected = {
            new Student("Bob", 85),
            new Student("Dan", 85),
            new Student("Alice", 90),
            new Student("Cara", 90),
            new Student("Eve", 90)
        };

        assert Arrays.equals(students, expected)
            : "Stable grade sort failed: expected " + Arrays.toString(expected)
                + ", got " + Arrays.toString(students);
    }

    private static void testSortByName() {
        Student[] students = {
            new Student("Charlie", 88),
            new Student("alice", 91),
            new Student("Bob", 75)
        };

        StudentSorter.sortByName(students);

        Student[] expected = {
            new Student("alice", 91),
            new Student("Bob", 75),
            new Student("Charlie", 88)
        };

        assert Arrays.equals(students, expected)
            : "Name sort failed: expected " + Arrays.toString(expected)
                + ", got " + Arrays.toString(students);
    }

    private static void testNameSortCaseTieStability() {
        Student[] students = {
            new Student("Zoe", 75),
            new Student("alice", 80),
            new Student("Bob", 85),
            new Student("Alice", 90),
            new Student("ALICE", 70)
        };

        StudentSorter.sortByName(students);

        Student[] expected = {
            new Student("alice", 80),
            new Student("Alice", 90),
            new Student("ALICE", 70),
            new Student("Bob", 85),
            new Student("Zoe", 75)
        };

        assert Arrays.equals(students, expected)
            : "Case-insensitive name tie order failed: expected "
                + Arrays.toString(expected) + ", got " + Arrays.toString(students);
    }

    private static void testStudentInformationPreservedByGrade() {
        Student[] students = {
            new Student("Alice", 90),
            new Student("Bob", 85),
            new Student("Cara", 90)
        };
        Student[] original = Arrays.copyOf(students, students.length);

        StudentSorter.sortByGrade(students);

        assertStudentsPreserved(original, students, "grade sort");
        assert students[0].getGrade() <= students[1].getGrade()
                && students[1].getGrade() <= students[2].getGrade()
            : "Students are not sorted by grade: " + Arrays.toString(students);
    }

    private static void testStudentInformationPreservedByName() {
        Student[] students = {
            new Student("Charlie", 88),
            new Student("alice", 91),
            new Student("Bob", 75)
        };
        Student[] original = Arrays.copyOf(students, students.length);

        StudentSorter.sortByName(students);

        assertStudentsPreserved(original, students, "name sort");
        assert students[0].getName().equals("alice")
            : "Students are not sorted by name: " + Arrays.toString(students);
    }

    private static void assertStudentsPreserved(
            Student[] original,
            Student[] sorted,
            String caseName) {
        assert sorted.length == original.length
            : caseName + ": student count changed";

        for (Student originalStudent : original) {
            boolean found = false;

            for (Student sortedStudent : sorted) {
                if (sortedStudent == originalStudent) {
                    found = true;
                    break;
                }
            }

            assert found : caseName + ": student lost during sorting: " + originalStudent;
        }
    }

    private static void testStudentEmpty() {
        Student[] empty = {};
        StudentSorter.sortByGrade(empty);
        StudentSorter.sortByName(empty);
        assert empty.length == 0 : "Empty student array should remain empty";
    }

    private static void testStudentSingle() {
        Student[] single = {new Student("Alice", 90)};
        StudentSorter.sortByGrade(single);
        StudentSorter.sortByName(single);
        assert single.length == 1 && single[0].getGrade() == 90
            : "Single student should remain unchanged, got " + Arrays.toString(single);
    }

    private static void testNullArrayRejected() {
        assertThrowsIllegalArgument(
            () -> BasicSorts.bubbleSort((int[]) null),
            "bubbleSort(null)",
            "Array must not be null"
        );
        assertThrowsIllegalArgument(
            () -> BasicSorts.selectionSort((int[]) null),
            "selectionSort(null)",
            "Array must not be null"
        );
        assertThrowsIllegalArgument(
            () -> BasicSorts.insertionSort((int[]) null),
            "insertionSort(null)",
            "Array must not be null"
        );
    }

    private static void testNullInstrumentedInputsRejected() {
        assertThrowsIllegalArgument(
            () -> BasicSorts.bubbleSort((int[]) null, new SortStats()),
            "bubbleSort(null, stats)",
            "Array must not be null"
        );
        assertThrowsIllegalArgument(
            () -> BasicSorts.bubbleSort(new int[]{1}, null),
            "bubbleSort(array, null stats)",
            "SortStats must not be null"
        );
        assertThrowsIllegalArgument(
            () -> BasicSorts.selectionSort((int[]) null, new SortStats()),
            "selectionSort(null, stats)",
            "Array must not be null"
        );
        assertThrowsIllegalArgument(
            () -> BasicSorts.selectionSort(new int[]{1}, null),
            "selectionSort(array, null stats)",
            "SortStats must not be null"
        );
        assertThrowsIllegalArgument(
            () -> BasicSorts.insertionSort((int[]) null, new SortStats()),
            "insertionSort(null, stats)",
            "Array must not be null"
        );
        assertThrowsIllegalArgument(
            () -> BasicSorts.insertionSort(new int[]{1}, null),
            "insertionSort(array, null stats)",
            "SortStats must not be null"
        );
    }

    private static void testNullStudentArrayRejected() {
        assertThrowsIllegalArgument(
            () -> StudentSorter.sortByGrade(null),
            "sortByGrade(null)",
            "Student array must not be null"
        );
        assertThrowsIllegalArgument(
            () -> StudentSorter.sortByName(null),
            "sortByName(null)",
            "Student array must not be null"
        );
    }

    private static void testNullStudentElementRejected() {
        Student[] students = {
            new Student("Alice", 90),
            null
        };

        assertThrowsIllegalArgument(
            () -> StudentSorter.sortByGrade(students),
            "sortByGrade with a null element",
            "Student array must not contain null elements"
        );
    }

    private static void testSortByNameNullElementRejected() {
        Student[] students = {
            new Student("Alice", 90),
            null
        };

        assertThrowsIllegalArgument(
            () -> StudentSorter.sortByName(students),
            "sortByName with a null element",
            "Student array must not contain null elements"
        );
    }

    private static void testInvalidStudentNameRejected() {
        assertThrowsIllegalArgument(
            () -> {
                new Student(null, 90);
            },
            "new Student(null, 90)",
            "Student name must not be null or blank"
        );
        assertThrowsIllegalArgument(
            () -> {
                new Student("   ", 90);
            },
            "new Student(blank, 90)",
            "Student name must not be null or blank"
        );
    }
}
