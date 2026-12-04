# Challenge Question

## Why are comparison-based sorting algorithms limited to a minimum time complexity of O(n log n) for optimized algorithms like Merge Sort or Quick Sort?

A comparison-based sorting algorithm learns about the input only by asking questions of
the form:

> Is element A less than, equal to, or greater than element B?

Each comparison has a limited number of possible answers. For a simple less-than
comparison, the answer is effectively yes or no. The algorithm uses those answers to
choose what to do next, so its behavior can be drawn as a **decision tree**.

### The decision-tree argument

Suppose the input has `n` distinct values. There are

```text
n! = n × (n - 1) × (n - 2) × ... × 1
```

possible orders (permutations) of those values. A correct sorting algorithm must be
able to produce the right sorted order for every one of them. That means the decision
tree must have at least `n!` leaves, one leaf for each possible input order.

A binary tree with `L` leaves must have height at least:

```text
log2(L)
```

because each level can at most double the number of leaves. Therefore the worst-case
number of comparisons is at least:

```text
log2(n!)
```

Using Stirling's approximation, or the simpler fact that most of the factors in `n!`
are large, we get:

```text
log2(n!) = n log2(n) - O(n) = Θ(n log n)
```

So **any** comparison-based sorting algorithm must make Ω(n log n) comparisons in the
worst case. This is a lower bound on the problem, not just on one particular algorithm.

### Why Merge Sort and Quick Sort fit this bound

- **Merge Sort** divides the array in half, sorts each half, and merges them. Its
  recurrence is `T(n) = 2T(n/2) + O(n)`, which solves to `O(n log n)` in all cases.
- **Quick Sort** partitions around a pivot and recurses. With good pivots it also runs
  in `O(n log n)` on average. Its worst case can degrade to `O(n²)` if the pivot choices
  are consistently bad, which is why optimized versions use random or median pivots.
- Both algorithms are comparison-based, so they cannot beat the Ω(n log n) lower bound
  in the worst case. Merge Sort matches it; Quick Sort matches it on average.

### Student-friendly intuition

Imagine you have 10 cards in a random order and you can only ask yes/no questions about
pairs of cards. There are `10! = 3,628,800` possible orders. Each yes/no answer can at
most split the remaining possibilities in half, so you need about `log2(3,628,800) ≈ 22`
questions in the worst case. You cannot reliably identify the order with only a handful
of questions, no matter how cleverly you ask them. The same counting argument scales up
to `n` cards and gives `Θ(n log n)`.

### Important exception

Non-comparison sorts such as **Counting Sort** and **Radix Sort** can run in `O(n)` or
`O(n + k)` time, but only because they use extra information about the keys (for example,
small integer ranges) and do not rely only on pairwise comparisons. They do not violate
the comparison lower bound; they operate under different assumptions.

**Short answer:** comparison-based sorting must distinguish `n!` possible input orders
using binary comparison outcomes. A binary decision tree with `n!` leaves has height at
least `log2(n!) = Θ(n log n)`, so no comparison-based algorithm can guarantee better
than Ω(n log n) in the worst case. Merge Sort achieves `O(n log n)`; Quick Sort achieves
it on average with good pivots.
