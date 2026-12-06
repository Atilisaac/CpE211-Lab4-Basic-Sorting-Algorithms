# Reflection — Lab 4: Basic Sorting Algorithms

| Field | Value |
|---|---|
| Student name | Isaac Isaiah D. Atil |
| Section | BSCPE-2 |
| Date submitted | December 6, 2026 |

## 1. Which invariant or edge case caused the most difficult failure? Cite the failing test.

The first red state was easy to see: the supplied test failed with
`BubbleSort failed`, and the new student-authored duplicate test failed with
`BubbleSort failed on duplicates: expected [1, 1, 2, 3, 3], got [3, 1, 3, 2, 1]`.
Both are recorded in `evidence/phase2-initial-failure.txt`.

The invariant that required the most care was **stability of equal grades**. Sorting
students by grade alone does not prove stability: an unstable sort can produce the
correct grades while silently reversing students who have the same grade. I added the
test `Students: stable grade ties`, which starts with:

```text
Alice (90), Bob (85), Cara (90), Dan (85), Eve (90)
```

and requires:

```text
Bob (85), Dan (85), Alice (90), Cara (90), Eve (90)
```

Bob must stay before Dan, and Alice must stay before Cara before Eve. If the insertion
sort used `>=` instead of `>`, the equal-grade students would be shifted and the test
would fail. The test passes in `evidence/phase4-final-tests.txt`, and the demo output
shows the same order in `evidence/phase4-final-demo.txt`.

## 2. How did measured operations compare with your complexity prediction?

The measured counts match the predicted classes:

| Input shape | Bubble comparisons | Selection comparisons | Insertion comparisons |
|---|---:|---:|---:|
| Sorted, n = 10 / 100 / 1000 | 9 / 99 / 999 | 45 / 4950 / 499500 | 9 / 99 / 999 |
| Reverse, n = 10 / 100 / 1000 | 45 / 4950 / 499500 | 45 / 4950 / 499500 | 45 / 4950 / 499500 |
| Duplicate-heavy, n = 10 / 100 / 1000 | 35 / 4697 / 478997 | 45 / 4950 / 499500 | 19 / 1999 / 199999 |

- Bubble Sort is linear on sorted input because the early-exit flag stops after one
  pass. Reverse input forces the full quadratic number of comparisons and swaps.
- Selection Sort stays at `n(n-1)/2` comparisons in every shape, exactly as predicted.
- Insertion Sort is linear on sorted input, quadratic on reverse input, and lower than
  reverse on duplicate-heavy input because equal elements are not shifted.
- The all-equal dataset makes the duplicate extreme clear: Bubble and Insertion do
  `n-1` comparisons, while Selection still does `n(n-1)/2`.

These are **operation counts**, not timing measurements. They support the predicted
complexity, but they do not by themselves prove asymptotic time complexity. The full
table is in `evidence/phase4-final-demo.txt`.

## 3. Which agent recommendation did you verify independently, and what evidence determined your decision?

The Plan reviewer claimed that Insertion Sort on `[7, 3, 9, 2, 5]` performs 7
comparisons. I traced the pinned implementation by hand and measured it with the test
`Counters: manual trace array [7, 3, 9, 2, 5]`. The actual result is **8** comparisons.

The extra comparison is the final false comparison in a pass where `j >= 0` but
`arr[j] <= key`; the loop records that comparison before breaking. The passes where
`j` reaches `-1` do not make another element comparison. The full trace is in
`TRACE.md`, and the passing assertion is in `evidence/phase4-final-tests.txt`.

I therefore **rejected** the reviewer’s value of 7 and used the measured value of 8.
A similar correction happened with Bubble Sort on `[5, 3, 1]`: the reviewer’s table said
4 comparisons, but the pinned `pass < arr.length - 1` variant measures **3**. The tests
use the measured values, not the reviewer’s guesses.

## 4. What implementation choice would you change for a much larger dataset?

For a much larger dataset I would not use Bubble, Selection, or Insertion Sort as the
main algorithm. Their O(n²) comparison counts grow too quickly: Selection Sort already
needs 499,500 comparisons at only n = 1000, and that number grows quadratically.

I would use an O(n log n) algorithm such as **Merge Sort** for the general case, or a
well-implemented Quick Sort with a random/median pivot. I would keep Insertion Sort only
for small partitions or nearly sorted data, where its low overhead and O(n) best case
are useful. I would also stop printing whole arrays for large inputs and rely on the
counter table, and I would keep the counters as `long` so they do not overflow.

## 5. Identify one limitation that remains in your submitted solution.

The main limitation is that **average-case performance is theoretical, not statistically
measured**. The demo includes a deterministic “shuffled” dataset, but it is one
reproducible sample, not an average over many random inputs or seeds. The suite also
uses fixed and deterministic cases, so it cannot prove average-case behavior across all
input distributions. A stronger study would run many random permutations per size and
report mean comparisons/writes with variation.
