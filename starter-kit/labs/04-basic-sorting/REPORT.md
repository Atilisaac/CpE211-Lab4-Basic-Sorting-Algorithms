# Lab Report — Lab 4: Basic Sorting Algorithms

| Field | Value |
|---|---|
| Course | CpE 211 — Data Structures and Algorithms |
| Lab code | DSA-WB-04 |
| Student name | Isaac Isaiah D. Atil |
| Section | BSCPE-2 |
| Date submitted | December 6, 2026 |
| Workspace | `starter-kit/labs/04-basic-sorting/` |

> **AI-assistance disclosure:** this lab was completed with AI assistance in an
> OpenCode session using the required PLAN → TEST → BUILD → AUDIT workflow. The
> student is responsible for reviewing and being able to explain every part before
> submitting. See `AGENT_LOG.md` for the phase-by-phase record and `REFLECTION.md`
> for the five reflection answers.

---

## 1. Objectives

1. Implement three basic comparison-based sorting algorithms in Java:
   **Bubble Sort**, **Selection Sort**, and **Insertion Sort**, in ascending order,
   without using any Java library sorting method.
2. Count and report **comparisons**, **writes**, and **swaps** for each algorithm.
3. Sort an array of `Student` objects by **grade** using a **stable** sort, and sort
   them **alphabetically by name**.
4. Manually trace the three algorithms on `[7, 3, 9, 2, 5]`.
5. Explain why comparison-based sorting is bounded below by **Ω(n log n)**.
6. Test empty, single, sorted, reverse, duplicate, and stable-tie cases.

---

## 2. Concepts

- **Comparison sort:** an algorithm that learns the order of elements only by
  comparing pairs. All three algorithms in this lab are comparison sorts.
- **In-place sort:** uses O(1) auxiliary space beyond the input array.
- **Stability:** equal elements keep their original relative order. Insertion Sort
  is stable; Selection Sort as implemented is not claimed stable; Bubble Sort with
  strict `>` is stable.
- **Best / average / worst case:** how the number of operations grows with input size
  `n` for different input shapes.
- **Instrumentation:** `SortStats` records counters so measured behavior can be
  compared with the predicted complexity.

### Counter definitions (pinned)

| Counter | Definition |
|---|---|
| Comparison | One order decision between two array elements, or between a saved key and one array element. The final comparison that ends a loop is counted. A bounds check such as `j >= 0` is not an element comparison. |
| Write | One assignment into an array slot. Assigning a local `temp` is not an array write. |
| Swap | One exchange of two array slots. A swap is **1 swap and 2 writes**. |

Insertion Sort performs **shifts**, not swaps, so its swap count is always 0; each
shift and the final key placement are counted as writes.

---

## 3. Implementation

### Files

| File | Role |
|---|---|
| `src/BasicSorts.java` | The three array sorts, display methods, and silent instrumented overloads. |
| `src/SortStats.java` | Encapsulated comparison/write/swap counters. |
| `src/Student.java` | Immutable `name` / `grade` model. |
| `src/StudentSorter.java` | Stable sort by grade and alphabetical sort by name. |
| `src/SortingDemo.java` | Demonstration and dataset comparison. |
| `test/LabTestRunner.java` | Acceptance suite (supplied + student-authored tests). |

### Pinned variants

- **Bubble Sort:** ascending, strict `>`, boolean early-exit flag, outer loop
  `pass < arr.length - 1`.
- **Selection Sort:** ascending, strict `<`, keep the first minimum found, skip the
  swap when `minIndex == i`.
- **Insertion Sort:** ascending, stable, strict `>`, shift instead of swap, count the
  final key placement as a write.

### Pseudocode

**Bubble Sort**

```text
for pass = 0 to n - 2:
    swapped = false
    for j = 0 to n - 2 - pass:
        compare arr[j] and arr[j+1]
        if arr[j] > arr[j+1]:
            swap them; swapped = true
    if not swapped: break
```

**Selection Sort**

```text
for i = 0 to n - 2:
    minIndex = i
    for j = i + 1 to n - 1:
        compare arr[j] and arr[minIndex]
        if arr[j] < arr[minIndex]: minIndex = j
    if minIndex != i: swap arr[i] and arr[minIndex]
```

**Insertion Sort**

```text
for i = 1 to n - 1:
    key = arr[i]; j = i - 1
    while j >= 0 and arr[j] > key:
        compare; shift arr[j] into arr[j+1]; j--
    place key at arr[j+1]
```

**Stable student sort by grade** uses the same Insertion Sort shape with
`students[j].getGrade() > key.getGrade()`, so equal grades are never shifted.

---

## 4. Manual Trace Summary

The complete step-by-step traces for `[7, 3, 9, 2, 5]` are in `TRACE.md`. Measured
totals, which the test suite asserts:

| Algorithm | Comparisons | Swaps | Writes | Final array |
|---|---:|---:|---:|---|
| Bubble Sort | 10 | 6 | 12 | `[2, 3, 5, 7, 9]` |
| Selection Sort | 10 | 2 | 4 | `[2, 3, 5, 7, 9]` |
| Insertion Sort | 8 | 0 | 10 | `[2, 3, 5, 7, 9]` |

Note: Insertion Sort records **8** comparisons on this array, not 7. The extra
comparison is the final false comparison in a pass where `j >= 0` but
`arr[j] <= key`; passes where `j` reaches `-1` make no further element comparison.

---

## 5. Test Evidence

Final command (assertions mandatory):

```bat
javac -d out src/*.java test/*.java
java -ea -cp out LabTestRunner
```

Result: **37 checks pass**, exit code 0. Full output is in
`evidence/phase4-final-tests.txt`. The suite covers:

- Supplied `[5, 3, 1]` bubble test (unchanged).
- Student-authored duplicate and reverse-sorted tests.
- Empty, single-item, two-item, already-sorted, reverse, duplicate, all-equal, and
  extreme-value cases for all three algorithms.
- Exact counter checks, including the manual trace array and formula checks at
  n = 10, 100, and 1000.
- Stable grade ties, alphabetical name sort, case-insensitive name ties, and
  information preservation.
- Invalid-input contracts (null arrays, null elements, blank names) with message
  checks.

A build with all compiler warnings enabled also succeeds with no warnings:

```bat
javac -Xlint:all -d out src/*.java test/*.java
```

Evidence: `evidence/phase4-lint-compile.txt`. A scan confirms no library sorting
calls in `src/` (`evidence/no-library-sort-scan.txt`).

Console screenshots of the passing run are in
`evidence/screenshots/01a-test-suite-pass-top.png` (start of the suite) and
`evidence/screenshots/01b-test-suite-pass-bottom.png` (`Test passed.` and exit code).

---

## 6. Output

From `evidence/phase4-final-demo.txt`:

```text
Bubble Sort before: [7, 3, 9, 2, 5]
Bubble Sort after:  [2, 3, 5, 7, 9]
Bubble Sort stats:  comparisons=10, writes=12, swaps=6

Selection Sort before: [7, 3, 9, 2, 5]
Selection Sort after:  [2, 3, 5, 7, 9]
Selection Sort stats:  comparisons=10, writes=4, swaps=2

Insertion Sort before: [7, 3, 9, 2, 5]
Insertion Sort after:  [2, 3, 5, 7, 9]
Insertion Sort stats:  comparisons=8, writes=10, swaps=0

Before grade sort: [Alice (90), Bob (85), Cara (90), Dan (85), Eve (90)]
After grade sort:  [Bob (85), Dan (85), Alice (90), Cara (90), Eve (90)]
Stable tie check:  Bob stays before Dan; Alice stays before Cara before Eve.

Before name sort: [Charlie (88), alice (91), Bob (75)]
After name sort:  [alice (91), Bob (75), Charlie (88)]
```

### Measured comparison counts

| Input shape | Size | Bubble | Selection | Insertion |
|---|---:|---:|---:|---:|
| Sorted | 10 | 9 | 45 | 9 |
| Sorted | 100 | 99 | 4950 | 99 |
| Sorted | 1000 | 999 | 499500 | 999 |
| Reverse | 10 | 45 | 45 | 45 |
| Reverse | 100 | 4950 | 4950 | 4950 |
| Reverse | 1000 | 499500 | 499500 | 499500 |
| Duplicate-heavy | 10 | 35 | 45 | 19 |
| Duplicate-heavy | 100 | 4697 | 4950 | 1999 |
| Duplicate-heavy | 1000 | 478997 | 499500 | 199999 |

The demo also includes `shuffled` and `all-equal` shapes in
`evidence/phase4-final-demo.txt`.

Console screenshots of the demo are in
`evidence/screenshots/02-demo-array-student.png` (array and student sorts, plus the
start of the dataset table) and `evidence/screenshots/03-demo-dataset-continued.png`
(rest of the dataset table).

---

## 7. Complexity Analysis

| Algorithm | Best time | Average time | Worst time | Auxiliary space | Stable |
|---|---|---|---|---|---|
| Bubble Sort (early exit) | O(n) | O(n²) | O(n²) | O(1) | Yes |
| Selection Sort | O(n²) | O(n²) | O(n²) | O(1) | No (as implemented) |
| Insertion Sort | O(n) | O(n²) | O(n²) | O(1) | Yes |

Notes:

- Bubble Sort's O(n) best case depends on the early-exit flag; without it, sorted
  input would still take n(n−1)/2 comparisons.
- Selection Sort always performs n(n−1)/2 comparisons, even on sorted input.
- Insertion Sort is O(n) on sorted input and O(n²) on reverse input; equal elements
  are not shifted, which is what makes it stable.
- These are time complexities; auxiliary space is stated separately and is O(1) for
  all three in-place array algorithms.
- The measured operation counts support these classes, but counts alone do not prove
  asymptotic complexity.

---

## 8. Challenge Answer Summary

Comparison-based sorting must distinguish `n!` possible input orders using binary
comparison outcomes. A binary decision tree with `n!` leaves has height at least
`log2(n!) = Θ(n log n)`, so any comparison-based algorithm needs Ω(n log n)
comparisons in the worst case. Merge Sort achieves O(n log n); Quick Sort achieves it
on average with good pivots but can degrade to O(n²) in the worst case. Non-comparison
sorts (Counting, Radix) can beat this bound only by using extra key information. The
full answer is in `CHALLENGE.md`.

---

## 9. Reflection Summary

The full five answers are in `REFLECTION.md`. In brief:

1. **Hardest invariant:** stability of equal grades; an unstable sort can produce
   correct grades while silently reversing tied students.
2. **Measured vs. predicted:** measured counts match the predicted classes; Bubble and
   Insertion are linear on sorted input, while Selection stays quadratic.
3. **Independently verified agent recommendation:** rejected the reviewer's 7
   comparisons for Insertion Sort on `[7, 3, 9, 2, 5]`; the pinned implementation
   measures 8.
4. **Larger datasets:** use an O(n log n) algorithm such as Merge Sort, keeping
   Insertion Sort only for small or nearly sorted partitions.
5. **Remaining limitation:** average-case behavior is theoretical; the demo uses one
   deterministic shuffled sample, not a statistical average over many random inputs.

---

## 10. Student Sign-off

> I have read and understood this report and the accompanying code. I can explain the
> three algorithms, the counter definitions, the stability argument, the manual trace,
> and the Ω(n log n) answer. The screenshots in `evidence/screenshots/` were captured
> from real runs of this project.

Student signature: ______________________________ (handwritten)

Date: December 6, 2026
