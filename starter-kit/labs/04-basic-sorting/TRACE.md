# Manual Tracing — `[7, 3, 9, 2, 5]`

This trace follows the exact implementations in `src/BasicSorts.java`.

Counter rules:

- **Comparison:** one order decision between two array elements, or between a saved
  key and one array element. The final false comparison that ends a loop is counted.
  The `j >= 0` bounds check is not an element comparison.
- **Write:** one assignment into an array slot.
- **Swap:** one exchange of two array slots. A swap is 1 swap and 2 writes.
- Insertion Sort performs shifts, not swaps. Each shift and the final key placement
  are writes.

The measured totals below are also asserted by the test
`Counters: manual trace array [7, 3, 9, 2, 5]` in `test/LabTestRunner.java`.

---

## 1. Bubble Sort

Variant: ascending order, strict `>`, boolean early-exit flag, outer loop
`pass < arr.length - 1`.

Initial array: `[7, 3, 9, 2, 5]`

### Pass 1 (`pass = 0`)

| Step | Comparison | Result | Swap? | Array after |
|---:|---|---|---|---|
| 1 | `arr[0] = 7` vs `arr[1] = 3` | `7 > 3` is true | Swap `arr[0]` and `arr[1]` | `[3, 7, 9, 2, 5]` |
| 2 | `arr[1] = 7` vs `arr[2] = 9` | `7 > 9` is false | No | `[3, 7, 9, 2, 5]` |
| 3 | `arr[2] = 9` vs `arr[3] = 2` | `9 > 2` is true | Swap `arr[2]` and `arr[3]` | `[3, 7, 2, 9, 5]` |
| 4 | `arr[3] = 9` vs `arr[4] = 5` | `9 > 5` is true | Swap `arr[3]` and `arr[4]` | `[3, 7, 2, 5, 9]` |

`swapped = true`.

### Pass 2 (`pass = 1`)

| Step | Comparison | Result | Swap? | Array after |
|---:|---|---|---|---|
| 5 | `arr[0] = 3` vs `arr[1] = 7` | `3 > 7` is false | No | `[3, 7, 2, 5, 9]` |
| 6 | `arr[1] = 7` vs `arr[2] = 2` | `7 > 2` is true | Swap `arr[1]` and `arr[2]` | `[3, 2, 7, 5, 9]` |
| 7 | `arr[2] = 7` vs `arr[3] = 5` | `7 > 5` is true | Swap `arr[2]` and `arr[3]` | `[3, 2, 5, 7, 9]` |

`swapped = true`.

### Pass 3 (`pass = 2`)

| Step | Comparison | Result | Swap? | Array after |
|---:|---|---|---|---|
| 8 | `arr[0] = 3` vs `arr[1] = 2` | `3 > 2` is true | Swap `arr[0]` and `arr[1]` | `[2, 3, 5, 7, 9]` |
| 9 | `arr[1] = 3` vs `arr[2] = 5` | `3 > 5` is false | No | `[2, 3, 5, 7, 9]` |

`swapped = true`.

### Pass 4 (`pass = 3`)

| Step | Comparison | Result | Swap? | Array after |
|---:|---|---|---|---|
| 10 | `arr[0] = 2` vs `arr[1] = 3` | `2 > 3` is false | No | `[2, 3, 5, 7, 9]` |

No swaps occurred in this pass, so `swapped = false` and the loop breaks.

**Final array:** `[2, 3, 5, 7, 9]`

**Totals:** 10 comparisons, 6 swaps, 12 writes.

---

## 2. Selection Sort

Variant: ascending order, strict `<`, first minimum kept, self-swap skipped.

Initial array: `[7, 3, 9, 2, 5]`

### Outer pass `i = 0` (minimum starts at index 0, value 7)

| Step | Comparison | Result | `minIndex` after | Array after |
|---:|---|---|---:|---|
| 1 | `arr[1] = 3` vs `arr[0] = 7` | `3 < 7` is true | 1 | `[7, 3, 9, 2, 5]` |
| 2 | `arr[2] = 9` vs `arr[1] = 3` | `9 < 3` is false | 1 | `[7, 3, 9, 2, 5]` |
| 3 | `arr[3] = 2` vs `arr[1] = 3` | `2 < 3` is true | 3 | `[7, 3, 9, 2, 5]` |
| 4 | `arr[4] = 5` vs `arr[3] = 2` | `5 < 2` is false | 3 | `[7, 3, 9, 2, 5]` |

`minIndex = 3`, which is not `i = 0`, so swap `arr[0]` and `arr[3]`:
`[2, 3, 9, 7, 5]`. This is swap 1 (2 writes).

### Outer pass `i = 1` (minimum starts at index 1, value 3)

| Step | Comparison | Result | `minIndex` after | Array after |
|---:|---|---|---:|---|
| 5 | `arr[2] = 9` vs `arr[1] = 3` | `9 < 3` is false | 1 | `[2, 3, 9, 7, 5]` |
| 6 | `arr[3] = 7` vs `arr[1] = 3` | `7 < 3` is false | 1 | `[2, 3, 9, 7, 5]` |
| 7 | `arr[4] = 5` vs `arr[1] = 3` | `5 < 3` is false | 1 | `[2, 3, 9, 7, 5]` |

`minIndex = i = 1`, so no swap.

### Outer pass `i = 2` (minimum starts at index 2, value 9)

| Step | Comparison | Result | `minIndex` after | Array after |
|---:|---|---|---:|---|
| 8 | `arr[3] = 7` vs `arr[2] = 9` | `7 < 9` is true | 3 | `[2, 3, 9, 7, 5]` |
| 9 | `arr[4] = 5` vs `arr[3] = 7` | `5 < 7` is true | 4 | `[2, 3, 9, 7, 5]` |

`minIndex = 4`, which is not `i = 2`, so swap `arr[2]` and `arr[4]`:
`[2, 3, 5, 7, 9]`. This is swap 2 (2 writes).

### Outer pass `i = 3` (minimum starts at index 3, value 7)

| Step | Comparison | Result | `minIndex` after | Array after |
|---:|---|---|---:|---|
| 10 | `arr[4] = 9` vs `arr[3] = 7` | `9 < 7` is false | 3 | `[2, 3, 5, 7, 9]` |

`minIndex = i = 3`, so no swap. The outer loop ends because `i < n - 1` is no
longer true at `i = 4`.

**Final array:** `[2, 3, 5, 7, 9]`

**Totals:** 10 comparisons, 2 swaps, 4 writes.

---

## 3. Insertion Sort

Variant: ascending order, stable, strict `>`, shifts instead of swaps.

Initial array: `[7, 3, 9, 2, 5]`

### Outer pass `i = 1`, `key = 3`

| Step | Comparison | Result | Operation | Array after |
|---:|---|---|---|---|
| 1 | `arr[0] = 7 <= 3`? | No | Shift `arr[1] = 7` (write 1); `j = -1` | `[7, 7, 9, 2, 5]` |
| 2 | No element comparison; `j < 0` | Loop ends | Place `arr[0] = 3` (write 2) | `[3, 7, 9, 2, 5]` |

### Outer pass `i = 2`, `key = 9`

| Step | Comparison | Result | Operation | Array after |
|---:|---|---|---|---|
| 3 | `arr[1] = 7 <= 9`? | Yes | Break; place `arr[2] = 9` (write 3) | `[3, 7, 9, 2, 5]` |

### Outer pass `i = 3`, `key = 2`

| Step | Comparison | Result | Operation | Array after |
|---:|---|---|---|---|
| 4 | `arr[2] = 9 <= 2`? | No | Shift `arr[3] = 9` (write 4); `j = 1` | `[3, 7, 9, 9, 5]` |
| 5 | `arr[1] = 7 <= 2`? | No | Shift `arr[2] = 7` (write 5); `j = 0` | `[3, 7, 7, 9, 5]` |
| 6 | `arr[0] = 3 <= 2`? | No | Shift `arr[1] = 3` (write 6); `j = -1` | `[3, 3, 7, 9, 5]` |
| 7 | No element comparison; `j < 0` | Loop ends | Place `arr[0] = 2` (write 7) | `[2, 3, 7, 9, 5]` |

### Outer pass `i = 4`, `key = 5`

| Step | Comparison | Result | Operation | Array after |
|---:|---|---|---|---|
| 8 | `arr[3] = 9 <= 5`? | No | Shift `arr[4] = 9` (write 8); `j = 2` | `[2, 3, 7, 9, 9]` |
| 9 | `arr[2] = 7 <= 5`? | No | Shift `arr[3] = 7` (write 9); `j = 1` | `[2, 3, 7, 7, 9]` |
| 10 | `arr[1] = 3 <= 5`? | Yes | Break; place `arr[2] = 5` (write 10) | `[2, 3, 5, 7, 9]` |

**Final array:** `[2, 3, 5, 7, 9]`

**Totals:** 8 comparisons, 0 swaps, 10 writes.

### Why the comparison total is 8, not 7

When `j` reaches `-1`, the `while (j >= 0)` condition fails before another element
comparison is made. That happens in the `i = 1` and `i = 3` passes above. Every other
pass ends with one final element comparison that fails and breaks the loop. Counting
the final false comparison in the passes where `j >= 0` gives the measured total of 8.
This is the number asserted by the test suite.

---

## Summary

| Algorithm | Comparisons | Swaps | Writes | Final array |
|---|---:|---:|---:|---|
| Bubble Sort | 10 | 6 | 12 | `[2, 3, 5, 7, 9]` |
| Selection Sort | 10 | 2 | 4 | `[2, 3, 5, 7, 9]` |
| Insertion Sort | 8 | 0 | 10 | `[2, 3, 5, 7, 9]` |
