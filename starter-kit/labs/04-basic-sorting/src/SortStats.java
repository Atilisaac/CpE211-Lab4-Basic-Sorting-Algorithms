/**
 * Counts the operations performed by the sorting algorithms.
 *
 * Definitions used throughout this lab:
 * - comparisons: one order decision between two array elements, or between a
 *   saved key and one array element. The final comparison that ends a loop is
 *   counted. A bounds check such as j >= 0 is not an element comparison.
 * - writes: one assignment into an array slot. A temp-based swap performs two
 *   array writes; assigning the local temp variable is not an array write.
 * - swaps: one exchange of two array slots. A swap also adds two writes.
 */
public class SortStats {
    private long comparisons;
    private long writes;
    private long swaps;

    public void recordComparison() {
        comparisons++;
    }

    public void recordWrite() {
        writes++;
    }

    public void recordSwap() {
        swaps++;
        writes += 2;
    }

    public long getComparisons() {
        return comparisons;
    }

    public long getWrites() {
        return writes;
    }

    public long getSwaps() {
        return swaps;
    }

    public void reset() {
        comparisons = 0;
        writes = 0;
        swaps = 0;
    }

    @Override
    public String toString() {
        return "comparisons=" + comparisons
            + ", writes=" + writes
            + ", swaps=" + swaps;
    }
}
