# AGENT LOG — Lab 4: Basic Sorting

Environment note (recorded honestly): the official instructor starter-kit was not
present on this machine. With the student's approval, the workspace was reconstructed
at `starter-kit/labs/04-basic-sorting/` following the workbook's required structure
(`AGENTS.md`, `opencode.json`, `.opencode/agents/`, `run-tests.bat`/`run-tests.sh`
were created; `src/`, `test/`, this log, and `REFLECTION.md` were carried over from
the prior session's partial workspace unchanged). Toolchain: `javac/java` 21.0.11.
The entries below were written by that prior session and are preserved as-is.

## Task 1 — Array-Based Sorting

### Expected Behavior

The program should sort an array of integers in ascending order using three
comparison-based sorting on algorithms:

1. Bubble Sort
2. Selection Sort
3. Insertion Sort

Each sorting method should display the array before sorting and after sorting.
The program should also report the number of comparisons and writes or swaps
performed by the algorithm.

The sorting should be done without using library sorting methods.

### Boundary Case

An empty array:

[]

The program should handle an empty array without producing an error, and the
result should remain an empty array.

### Assertion That Should Fail Before Implementation

assert Arrays.equals(
    BasicSorts.bubbleSort(new int[]{5, 3, 1}),
    new int[]{1, 3, 5}
);

This assertion should fail before the sorting method is implemented because
the required sorting behavior has not yet been implemented.

### Pseudocode

#### Bubble Sort

procedure bubbleSort(array):
    for i = 0 to n - 2:
        for j = 0 to n - 2 - i:
            if array[j] > array[j + 1]:
                swap(array[j], array[j + 1])

#### Selection Sort

procedure selectionSort(array):
    for i = 0 to n - 2:
        minIndex = i
        for j = i + 1 to n - 1:
            if array[j] < array[minIndex]:
                minIndex = j
        swap(array[i], array[minIndex])

#### Insertion Sort

procedure insertionSort(array):
    for i = 1 to n - 1:
        key = array[i]
        j = i - 1

        while j >= 0 and array[j] > key:
            array[j + 1] = array[j]
            j--

        array[j + 1] = key

### Edge Cases to Test

- Empty array
- Single-item array
- Already sorted array
- Reverse-sorted array
- Array containing duplicate values

### Predicted Complexity

Bubble Sort:
Best: O(n) when optimized
Average: O(n²)
Worst: O(n²)

Selection Sort:
Best: O(n²)
Average: O(n²)
Worst: O(n²)

Insertion Sort:
Best: O(n)
Average: O(n²)
Worst: O(n²)

Auxiliary space:
O(1) for the in-place array algorithms.

### Plan Status

No implementation has been made yet.
The next step is to create a student-authored test and run it to
observe the initial failure before implementing the sorting algorithms.




## Task 1 — Test Checkpoint

### Student-Authored Test

Tested Bubble Sort using the input:

[5, 3, 1]

Expected result:

[1, 3, 5]

The test used an assertion to verify that the array was sorted correctly.

### Initial Test Result

The test compiled successfully but failed when executed with assertions enabled.

Observed failure:

Exception in thread "main" java.lang.AssertionError: BubbleSort failed
    at LabTestRunner.main(LabTestRunner.java:9)

### Interpretation

The failure was expected because bubbleSort() has not been implemented yet.
The test confirms that the current implementation does not sort the array.

---

## Phase 1 — Plan (current session, 2026-12-04)

### Workspace correction

The session originally started in an empty project folder. The only starter kit found
on the machine was in a separate `BasicSortingLab` location. With no source edits, that
starter kit was copied into the project folder as `starter-kit`, and the session root
was moved to the copied `starter-kit` folder. The lab is therefore at the required
path `starter-kit/labs/04-basic-sorting/`.

The copied `src/BasicSorts.java` and `test/LabTestRunner.java` were checked with
SHA-256 and are byte-identical to the originals. The original folder was left untouched.
No source code has been modified in this phase.

### Inspection results

Existing files in the lab:

- `src/BasicSorts.java` — only a `bubbleSort(int[] arr)` stub with
  `// TODO: Bubble Sort not implemented yet`.
- `test/LabTestRunner.java` — one supplied assertion:
  `[5, 3, 1]` must become `[1, 3, 5]` after `bubbleSort`.
- `AGENT_LOG.md` — a partial plan and a claimed failure from a prior session.
- `REFLECTION.md` — empty.
- `run-tests.bat` / `run-tests.sh` — compile `src/*.java` and `test/*.java` into
  `out/`, then run `java -ea -cp out LabTestRunner`.
- `AGENTS.md`, `opencode.json`, and `.opencode/agents/test-reviewer.md` and
  `.opencode/agents/complexity-auditor.md` — workspace rules and two read-only audit
  roles.

Missing or incomplete requirements found:

- `selectionSort` and `insertionSort` do not exist.
- The bubble-sort stub does not sort, display, or count anything.
- No `Student` model, no student grade/name sorting, no stability verification.
- No instrumentation counters or counter definitions.
- No dataset comparison for sorted, reverse-sorted, and duplicate-heavy inputs.
- No manual trace for `[7, 3, 9, 2, 5]`.
- No challenge-question answer.
- No acceptance tests for empty, single, sorted, reverse, duplicates, or stable ties.
- No assertion-enabled guard, so the supplied runner can silently pass if `-ea` is
  omitted.
- `REFLECTION.md` is empty and `AGENT_LOG.md` has no build, audit, or submission
  evidence.
- No report/evidence file and no submission checklist.

### Correction of prior AGENT_LOG entries (originals preserved)

The following prior entries are not valid evidence and are corrected here rather than
deleted:

- The prior snippet at lines 39–42 calls
  `Arrays.equals(BasicSorts.bubbleSort(new int[]{5, 3, 1}), new int[]{1, 3, 5})`.
  The current `bubbleSort` returns `void`, so that snippet cannot compile.
- The prior claim at lines 133–138 that this snippet “compiled successfully but failed
  when executed” is therefore not reproducible and is marked **incorrect/unverified**.
  Phase 2 will run the actual supplied test and record the real output.
- The `[5, 3, 1]` test labelled “Student-Authored” at lines 119–138 is the supplied
  test, not a new student-authored assertion. A genuinely new assertion will be added
  in Phase 2.
- The prior pseudocode has no early-exit in Bubble Sort and always swaps in Selection
  Sort. The corrected pseudocode for the exact variants to be implemented is below.

### Plan reviewer

No `plan` agent is configured in `.opencode/agents/`. A read-only `general` subagent was
therefore used as the Plan reviewer. It inspected the starter kit and challenged the
plan. Its findings and the student's decisions are recorded below.

| # | Reviewer finding (summary) | Decision | Reason |
|---|---|---|---|
| 1 | Session was not in the governed workspace | Accepted | Starter kit copied into the workspace and session root moved to `starter-kit`; source files verified unchanged. |
| 2 | Adding all tests at once would cause a compile failure, not the required assertion failure | Accepted | Phase 2 will first add only `bubbleSort` assertions that compile against the stub, run them, and record the runtime failure. Task 2 tests will be added when their classes exist. |
| 3 | Prior AGENT_LOG evidence is invalid | Accepted | Corrected above; prior text is preserved and explicitly marked unverified. |
| 4 | “Swap = 3 writes” conflicts with “write = array-slot assignment” | Accepted | A temp-based swap performs 2 array writes. The plan now uses **2 writes per swap** and defines writes consistently. |
| 5 | `SortStats` needs mutators | Accepted | Add `recordComparison()`, `recordWrite()`, `recordSwap()`, and `reset()`. |
| 6 | Insertion-sort swap count is undefined | Accepted | Shift-based insertion performs **0 swaps**; shifts and key placement are writes. |
| 7 | Workbook display requirement may apply to each required method | Accepted (safe reading) | The one-argument `bubbleSort`/`selectionSort`/`insertionSort` methods will print before/after and delegate to silent, instrumented overloads used by tests and the demo. |
| 8 | Report/screenshot deliverables are missing | Partially accepted | Add a `REPORT.md` and capture real console output in `evidence/`. Actual screenshots must be captured by the student from real runs; they will not be fabricated. |
| 9 | Agent-evidence table and one agent limitation are missing | Accepted | Add a six-row agent-contribution table and an independently verified agent-error note to `AGENT_LOG.md`. |
| 10 | Exact-count variant must be pinned | Accepted | The exact variant is pinned below. Small-array counts will be verified by running the code, not guessed. |
| 11 | Prefer formula-based counts for larger inputs | Accepted | Use identities such as selection comparisons `n(n-1)/2` and sorted bubble comparisons `n-1`; reserve hand counts for small arrays. |
| 12 | Null/invalid cases are missing | Partially accepted | Add a clear null-array contract and tests. Do not invent a grade range that the workbook does not specify. |
| 13 | Stability operators are underspecified | Accepted | Bubble/insertion use strict `>`; selection is not claimed stable; name sorting uses `compareToIgnoreCase` and is stable for case-insensitive ties. |
| 14 | Student API is not pinned | Accepted | Pin `Student(String, int)`, getters, `toString`, `equals`, `hashCode`; pin `StudentSorter.sortByGrade(Student[])` and `sortByName(Student[])`. |
| 15 | Logged pseudocode drifts from the plan | Accepted | Corrected pseudocode is recorded below. |
| 16 | Complexity evidence must be recorded | Accepted | Demo output will be captured in `evidence/` and summarized against predictions in this log. |
| 17 | Tests should name one behavior each | Accepted | The runner will use named test methods and continue after failures to report every failure. |
| 18 | Overload/package risks | Accepted | Stay in the default package; keep one-argument `void` methods; add only `(int[], SortStats)` overloads; delegate so tested and instrumented paths match. |
| 19 | Selection/insertion must be added, not “kept” | Accepted | `BasicSorts.java` currently contains only the bubble stub. |
| 20 | Determinism and evidence hygiene | Accepted | Use deterministic datasets, fresh `SortStats` per run, print before sorting, and exclude `out/`. |
| 21 | `StudentSorter` duplicates insertion logic | Accepted with note | The duplication is intentional because the element type and comparison differ; it will be documented. |
| 22 | `-ea` guard is not the student-authored assertion | Accepted | Add both the guard and a separate behavioral assertion. |
| 23 | Challenge answer must use the decision-tree argument | Accepted | `CHALLENGE.md` will use the `n!` permutations / `log2(n!)` argument. |

Reviewer count that will be independently checked: the reviewer stated that Insertion
Sort on `[7, 3, 9, 2, 5]` performs 7 comparisons. The manual trace below currently gives
**8** comparisons for the pinned variant (every `arr[j] > key` evaluation is counted,
including the final false comparison when `j >= 0`). This will be verified against the
actual code in Phase 4; the reviewer's number will not be copied into tests unless the
run confirms it.

### Implementation plan

Files to create or complete:

1. `src/BasicSorts.java`
   - `public static void bubbleSort(int[] arr)` — prints before/after, delegates.
   - `public static void bubbleSort(int[] arr, SortStats stats)` — silent, instrumented,
     early-exit optimized.
   - `public static void selectionSort(int[] arr)` — prints before/after, delegates.
   - `public static void selectionSort(int[] arr, SortStats stats)` — silent,
     instrumented, skips self-swaps.
   - `public static void insertionSort(int[] arr)` — prints before/after, delegates.
   - `public static void insertionSort(int[] arr, SortStats stats)` — silent,
     instrumented, stable shifting.
   - `public static void printArray(int[] arr)` — display helper.
2. `src/SortStats.java` — encapsulated counters and mutators/getters.
3. `src/Student.java` — immutable `name`/`grade` model with validation, getters,
   `toString`, `equals`, and `hashCode`.
4. `src/StudentSorter.java` — stable insertion sort by grade and insertion sort by name.
5. `src/SortingDemo.java` — before/after display, student stability demo, and the
   sorted/reverse/duplicate dataset comparison.
6. `test/LabTestRunner.java` — preserve the supplied assertion and add the full
   acceptance matrix plus instrumentation and stability tests.
7. `AGENT_LOG.md`, `REFLECTION.md`, `TRACE.md`, `CHALLENGE.md`, `REPORT.md`, and
   `evidence/` — documentation and real command output.
8. `.gitignore` — exclude `out/` and `*.class` from submission.

### Counter definitions (pinned)

- **Comparison**: one order decision between two array elements, or between a saved key
  and one array element. The failing comparison that ends a loop is counted. The
  `j >= 0` bounds check is not an element comparison and is not counted.
- **Write**: one assignment into an array slot. A temp-based swap performs **2 array
  writes**; the local `temp` assignment is not an array write.
- **Swap**: one exchange of two array slots. It increments `swaps` by 1 and `writes` by
  2.
- Insertion Sort performs **0 swaps**. Each shift is 1 write; the final
  `arr[j + 1] = key` placement is also 1 write, even when the key was already in place.
- Selection Sort skips the swap when `minIndex == i`, so it performs 0 swaps on an
  already-sorted array.
- Bubble Sort uses a boolean `swapped` flag for early exit, so an already-sorted array
  takes one pass (`n - 1` comparisons) and performs 0 swaps/writes.

### Algorithm variants (pinned)

- Bubble Sort: ascending, strict `>`, boolean early-exit.
- Selection Sort: ascending, strict `<`, first minimum kept, self-swap skipped.
- Insertion Sort: ascending, stable, strict `>` so equal elements are never shifted.
- Student grade sort: stable insertion sort, strict `>` on grade.
- Student name sort: insertion sort, `compareToIgnoreCase` ascending; case-only ties
  preserve input order.

### Corrected pseudocode

```text
procedure bubbleSort(array, stats):
    if array is null: throw IllegalArgumentException
    for pass = 0 to n - 2:
        swapped = false
        for j = 0 to n - 2 - pass:
            stats.comparisons++
            if array[j] > array[j + 1]:
                swap(array[j], array[j + 1])   // 1 swap, 2 writes
                swapped = true
        if not swapped: break

procedure selectionSort(array, stats):
    if array is null: throw IllegalArgumentException
    for i = 0 to n - 2:
        minIndex = i
        for j = i + 1 to n - 1:
            stats.comparisons++
            if array[j] < array[minIndex]:
                minIndex = j
        if minIndex != i:
            swap(array[i], array[minIndex])    // 1 swap, 2 writes

procedure insertionSort(array, stats):
    if array is null: throw IllegalArgumentException
    for i = 1 to n - 1:
        key = array[i]
        j = i - 1
        while j >= 0:
            stats.comparisons++
            if array[j] <= key:
                break
            array[j + 1] = array[j]            // 1 write
            j = j - 1
        array[j + 1] = key                     // 1 write
```

### Edge cases to test

- Empty array `[]`.
- Single item `[42]`.
- Two items in both orders.
- Already sorted ascending.
- Reverse sorted descending.
- Duplicate values.
- All values equal.
- Negative values.
- `Integer.MIN_VALUE` and `Integer.MAX_VALUE`.
- Stable ties: same grade, different names, original order must be preserved.
- Name sorting, including case differences.
- Student information must remain unchanged after sorting.
- Null array (documented `IllegalArgumentException` contract).
- Null student array and null student elements (documented contract).

### Predicted complexity

| Algorithm | Best Case | Average Case | Worst Case | Auxiliary Space |
|---|---|---|---|---|
| Bubble Sort | O(n) with early exit | O(n²) | O(n²) | O(1) |
| Selection Sort | O(n²) | O(n²) | O(n²) | O(1) |
| Insertion Sort | O(n) | O(n²) | O(n²) | O(1) |

Auxiliary-space assumption: the input array is not counted; only a constant number of
scalar variables (`temp`, `key`, loop indexes, `swapped`, `minIndex`) are used. The
`SortStats` object is instrumentation, not part of the algorithm's working storage.
The student sorts rearrange references in the existing array and use one `Student` key
reference, so their auxiliary space is also O(1).

### Test plan (Phase 2 → Phase 3)

1. Phase 2 starts by adding only assertions that compile against the current stub:
   the preserved supplied `[5, 3, 1]` assertion plus new `bubbleSort` empty and
   duplicate assertions.
2. Run the real command and record the exact failing output. The supplied test is
   expected to fail first; the runner will report each named failure.
3. After Phase 3 implements Task 1, add the selection/insertion acceptance cases and
   exact small-array counter tests.
4. After Phase 3 implements Task 2, add the student grade/name/stability/preservation
   tests.
5. Final suite: empty, single, already sorted, reverse sorted, duplicates, stable ties,
   name sorting, information preservation, counter checks, and null contracts.

### Build plan (Phase 3)

1. Implement `SortStats` and the three array sorts with the pinned variants.
2. Compile and run the Task 1 tests; record the real output.
3. Implement `Student`, `StudentSorter`, and the demo.
4. Compile and run the complete suite; inspect every source change.
5. Do not use `Arrays.sort`, `Collections.sort`, or any library sorting method.

### Audit plan (Phase 4)

1. Compile with `javac -d out src/*.java test/*.java`.
2. Run `java -ea -cp out LabTestRunner` and `run-tests.bat`.
3. Verify exact counters, stability, and the measured dataset table.
4. Invoke the configured `test-reviewer` and `complexity-auditor` roles read-only.
   If the custom roles are not exposed as callable subagents, use `general` subagents
   with the exact role instructions and record that limitation honestly.
5. Record every accepted/rejected recommendation and rerun the complete suite after
   any fix.
6. Capture real console output in `evidence/`; do not fabricate screenshots.

### Documentation plan

- `AGENT_LOG.md`: all phases, evidence, decisions, agent contributions, and checklist.
- `REFLECTION.md`: the five workbook reflection answers with actual evidence.
- `TRACE.md`: full manual traces for `[7, 3, 9, 2, 5]`.
- `CHALLENGE.md`: the Ω(n log n) decision-tree explanation.
- `REPORT.md`: objectives, concepts, pseudocode, trace summary, output, complexity
  table, challenge answer, and reflection, for the workbook's report format.
- `evidence/`: captured test and demo output from real runs.

### Plan status and approval checkpoint

No source code has been modified. The next phase is **Phase 2 — Test**, which will edit
`test/LabTestRunner.java` and run the real suite. The student must approve:

1. Working in the copied `starter-kit` root with the lab at
   `starter-kit/labs/04-basic-sorting/`.
2. The file/API plan and the pinned counter definitions.
3. Adding `REPORT.md` and `evidence/` in addition to the required `AGENT_LOG.md` and
   `REFLECTION.md`.

**Awaiting student approval before Phase 2.**

---

## Phase 2 — Test (current session, 2026-12-04)

The student approved proceeding to Phase 2. Only `test/LabTestRunner.java` was edited;
`src/BasicSorts.java` was not changed.

### Test runner changes

- Preserved the supplied `[5, 3, 1]` bubble-sort assertion and its
  `"BubbleSort failed"` message.
- Added a genuinely new student-authored duplicate-value assertion:
  `[3, 1, 3, 2, 1]` must become `[1, 1, 2, 3, 3]`.
- Added a student-authored reverse-sorted assertion:
  `[5, 4, 3, 2, 1]` must become `[1, 2, 3, 4, 5]`.
- Added boundary checks for empty, single-item, and already-sorted input.
- Added an assertion-enabled guard so the suite cannot silently pass without `-ea`.
- The runner reports every named test result and exits with code 1 if any test fails.

No selection-sort, insertion-sort, `SortStats`, or `Student` tests were added yet,
because those classes/methods do not exist and would turn this checkpoint into a
compile failure instead of the required runtime assertion failure.

### Exact command run

From `starter-kit/labs/04-basic-sorting/`:

```bat
cmd /c run-tests.bat
```

`run-tests.bat` expands to:

```bat
javac -d out src\*.java test\*.java
java -ea -cp out LabTestRunner
```

### Actual output (captured in `evidence/phase2-initial-failure.txt`)

```text
FAIL: Supplied: bubbleSort [5, 3, 1]
      BubbleSort failed
FAIL: Student-authored: bubbleSort duplicate values
      BubbleSort failed on duplicates: expected [1, 1, 2, 3, 3], got [3, 1, 3, 2, 1]
FAIL: Student-authored: bubbleSort reverse-sorted input
      BubbleSort failed on reverse-sorted input: expected [1, 2, 3, 4, 5], got [5, 4, 3, 2, 1]
PASS: Boundary: bubbleSort empty input
PASS: Boundary: bubbleSort single item
PASS: Boundary: bubbleSort already sorted

3 test(s) failed.
EXIT_CODE=1
```

### Assertion-enabled guard check

Command:

```powershell
java -cp out LabTestRunner
```

Actual output (captured in `evidence/phase2-no-ea-guard.txt`):

```text
Exception in thread "main" java.lang.IllegalStateException: Assertions are disabled. Run with: java -ea -cp out LabTestRunner
        at LabTestRunner.requireAssertionsEnabled(LabTestRunner.java:47)
        at LabTestRunner.main(LabTestRunner.java:5)
EXIT_CODE=1
```

This confirms that omitting `-ea` does not produce a false pass.

### Interpretation

- The supplied test fails exactly as expected because `bubbleSort` is still a stub.
- The new duplicate-value assertion also fails, proving it is a meaningful
  student-authored test rather than a copy of the supplied test.
- The empty, single-item, and already-sorted boundary checks pass against the stub
  because doing nothing happens to leave those particular arrays unchanged. They are
  still useful as regression checks, but they do not prove sorting behavior.
- The red state required before implementation is now recorded with real output.

### Phase 2 status

Complete. No implementation has been written yet. The next phase is **Phase 3 —
Build**, which may now edit `src/`.

---

## Phase 3 — Build (current session, 2026-12-05)

The student approved proceeding to Phase 3. Source edits were restricted to
`src/`, plus the test runner and a `.gitignore` at the lab root.

### Files created or completed

| File | Change |
|---|---|
| `src/SortStats.java` | New encapsulated counters for comparisons, writes, and swaps. |
| `src/BasicSorts.java` | Replaced the stub with Bubble, Selection, and Insertion Sort. Added silent instrumented overloads and before/after display methods. |
| `src/Student.java` | New immutable `name`/`grade` model with validation, getters, `toString`, `equals`, and `hashCode`. |
| `src/StudentSorter.java` | New stable Insertion Sort by grade and case-insensitive Insertion Sort by name. |
| `src/SortingDemo.java` | New demo for before/after output, stable student sorting, and the three dataset shapes at sizes 10, 100, and 1000. |
| `test/LabTestRunner.java` | Expanded to the full acceptance matrix, exact counter checks, stability checks, and invalid-input contracts. |
| `.gitignore` | Excludes `out/` and `*.class` from submission. |

No unrelated project files were changed. No supplied test was deleted or weakened;
the original `[5, 3, 1]` assertion is still present with its original
`"BubbleSort failed"` message.

### Implementation decisions

- The one-argument `bubbleSort`, `selectionSort`, and `insertionSort` methods print
  before/after and then delegate to silent `(int[], SortStats)` overloads.
- The silent overloads are the paths used by tests and the demo, so display output
  cannot change measured counts.
- Bubble Sort uses strict `>` and a boolean early-exit flag. The outer loop is
  `pass < arr.length - 1`, so no extra pass is run after the last required pass.
- Selection Sort uses strict `<`, keeps the first minimum found, and skips a swap
  when `minIndex == i`.
- Insertion Sort uses strict `>`, so equal elements are never shifted. Each shift is
  one write; the final key placement is also one write. It performs zero swaps.
- `SortStats.recordSwap()` increments swaps by 1 and writes by 2, matching a
  temp-based swap that performs two array-slot assignments.
- `Student` fields are `final`; sorting only moves references in the array.
- `StudentSorter.sortByGrade` uses stable Insertion Sort. `sortByName` uses
  `compareToIgnoreCase`, and case-only ties keep their original order.
- Null arrays, null `SortStats`, null student arrays, null student elements, and
  blank student names throw `IllegalArgumentException` with clear messages.

### Checkpoint 1 — Bubble Sort against the Phase 2 tests

Command:

```bat
cmd /c run-tests.bat
```

Result: all six Phase 2 tests passed, exit code 0. The real output included:

```text
Before: [5, 3, 1]
After:  [1, 3, 5]
Bubble Sort: comparisons=3, writes=6, swaps=3
PASS: Supplied: bubbleSort [5, 3, 1]
...
Test passed.
EXIT_CODE=0
```

Full output: `evidence/phase3-task1-tests.txt`.

**Measured correction:** the Plan reviewer’s table said Bubble Sort on `[5, 3, 1]`
would take 4 comparisons. The actual pinned variant takes **3** comparisons. This is
not a bug: with `pass < arr.length - 1`, a three-element array runs exactly two
passes, and the array is already sorted after the second pass. The reviewer’s 4
belongs to a variant that runs an additional no-swap check pass. The tests use the
measured 3, not the reviewer’s guess.

### Checkpoint 2 — Full suite and lint build

Commands:

```bat
cmd /c "javac -Xlint:all -d out src\*.java test\*.java"
cmd /c "java -ea -cp out LabTestRunner"
```

Lint compile result: exit code 0, no warnings. Evidence:
`evidence/phase3-lint-compile.txt`.

Full suite result: **29 checks passed**, exit code 0. Evidence:
`evidence/phase3-full-tests.txt` and `evidence/phase3-full-tests-after-lint.txt`.

> **Correction (recorded during Phase 4):** this section originally said “30 checks
> passed.” The actual Phase 3 output contains 29 `PASS:` lines, as verified by
> `(Select-String -Path evidence\phase3-full-tests.txt -Pattern '^PASS:').Count`.
> The number was corrected rather than silently overwritten. The Phase 4 audit later
> strengthened the suite to **37 checks**; that final count is recorded in the Phase 4
> section below.

Actual PASS lines from the full run:

```text
PASS: Supplied: bubbleSort [5, 3, 1]
PASS: Student-authored: bubbleSort duplicate values
PASS: Student-authored: bubbleSort reverse-sorted input
PASS: Boundary: bubbleSort empty input
PASS: Boundary: bubbleSort single item
PASS: Boundary: bubbleSort already sorted
PASS: All sorts: empty input
PASS: All sorts: single item
PASS: All sorts: two items
PASS: All sorts: already sorted
PASS: All sorts: reverse sorted
PASS: All sorts: duplicate values
PASS: All sorts: all values equal
PASS: All sorts: negative and extreme values
PASS: Counters: bubbleSort small input
PASS: Counters: selectionSort small input
PASS: Counters: insertionSort small input
PASS: Counters: formula checks at n = 10
PASS: Counters: manual trace array [7, 3, 9, 2, 5]
PASS: Counters: SortStats reset
PASS: Students: stable grade ties
PASS: Students: alphabetical by name
PASS: Students: case-insensitive name tie is stable
PASS: Students: information preserved
PASS: Students: empty and single input
PASS: Invalid: null int array rejected
PASS: Invalid: null student array rejected
PASS: Invalid: null student element rejected
PASS: Invalid: blank student name rejected

Test passed.
EXIT_CODE=0
```

### Exact counter checks now enforced by tests

| Case | Comparisons | Writes | Swaps |
|---|---:|---:|---:|
| Bubble `[5, 3, 1]` | 3 | 6 | 3 |
| Bubble sorted `[1..5]` | 4 | 0 | 0 |
| Bubble reverse `[5..1]` | 10 | 20 | 10 |
| Selection `[5, 3, 1]` | 3 | 2 | 1 |
| Selection sorted `[1..5]` | 10 | 0 | 0 |
| Selection reverse `[5..1]` | 10 | 4 | 2 |
| Insertion `[5, 3, 1]` | 3 | 5 | 0 |
| Insertion sorted `[1..5]` | 4 | 4 | 0 |
| Insertion reverse `[5..1]` | 10 | 14 | 0 |
| Insertion duplicates `[2, 1, 2, 1]` | 5 | 6 | 0 |
| Bubble `[7, 3, 9, 2, 5]` | 10 | 12 | 6 |
| Selection `[7, 3, 9, 2, 5]` | 10 | 4 | 2 |
| Insertion `[7, 3, 9, 2, 5]` | 8 | 10 | 0 |
| Bubble sorted `n=10` | 9 | 0 | 0 |
| Selection sorted `n=10` | 45 | 0 | 0 |
| Insertion sorted `n=10` | 9 | 9 | 0 |

The Insertion Sort count on `[7, 3, 9, 2, 5]` is **8** comparisons, confirming the
manual trace and rejecting the Plan reviewer’s stated 7. The count includes the
final false comparison in the pass where `j >= 0` but `arr[j] <= key`.

### Demo output and measured dataset comparison

Command:

```powershell
java -cp out SortingDemo
```

The demo sorted `[7, 3, 9, 2, 5]` to `[2, 3, 5, 7, 9]` with:

```text
Bubble Sort stats:  comparisons=10, writes=12, swaps=6
Selection Sort stats:  comparisons=10, writes=4, swaps=2
Insertion Sort stats:  comparisons=8, writes=10, swaps=0
```

Student stability output:

```text
Before grade sort: [Alice (90), Bob (85), Cara (90), Dan (85), Eve (90)]
After grade sort:  [Bob (85), Dan (85), Alice (90), Cara (90), Eve (90)]
Stable tie check:  Bob stays before Dan; Alice stays before Cara before Eve.

Before name sort: [Charlie (88), alice (91), Bob (75)]
After name sort:  [alice (91), Bob (75), Charlie (88)]
```

Measured dataset table (actual output, also in
`evidence/phase3-demo-output.txt`):

```text
Shape              Size Algorithm     Comparisons     Writes      Swaps
sorted               10 Bubble                  9          0          0
sorted               10 Selection              45          0          0
sorted               10 Insertion               9          9          0
sorted              100 Bubble                 99          0          0
sorted              100 Selection            4950          0          0
sorted              100 Insertion              99         99          0
sorted             1000 Bubble                999          0          0
sorted             1000 Selection          499500          0          0
sorted             1000 Insertion             999        999          0

reverse              10 Bubble                 45         90         45
reverse              10 Selection              45         10          5
reverse              10 Insertion             45         54          0
reverse             100 Bubble               4950       9900       4950
reverse             100 Selection            4950        100         50
reverse             100 Insertion            4950       5049          0
reverse            1000 Bubble             499500     999000     499500
reverse            1000 Selection          499500       1000        500
reverse            1000 Insertion          499500     500499          0

duplicate-heavy      10 Bubble                 35         20         10
duplicate-heavy      10 Selection              45         12          6
duplicate-heavy      10 Insertion             19         19          0
duplicate-heavy     100 Bubble               4697       3800       1900
duplicate-heavy     100 Selection            4950        156         78
duplicate-heavy     100 Insertion           1999       1999          0
duplicate-heavy    1000 Bubble             478997     398000     199000
duplicate-heavy    1000 Selection          499500       1598        799
duplicate-heavy    1000 Insertion         199999     199999          0
```

Interpretation:

- Sorted Bubble Sort is linear in comparisons (`n - 1`) because the early-exit flag
  stops after one pass. Sorted Selection Sort remains quadratic (4950 at n=100 and
  499500 at n=1000).
- Reverse input forces all three algorithms to their quadratic comparison count
  (4950 at n=100, 499500 at n=1000). Bubble Sort also performs the most swaps; Insertion
  Sort performs no swaps but many writes.
- Duplicate-heavy input reduces Bubble and Insertion comparisons because equal values
  are not swapped or shifted. Selection Sort comparisons stay quadratic because it
  always scans the remaining unsorted portion.
- These are operation counts, not timing measurements. They support the predicted
  complexity but do not by themselves prove asymptotic time complexity.

### Phase 3 status

Complete. The source compiles cleanly, the full suite passes with assertions enabled,
and the demo output is captured. The next phase is **Phase 4 — Audit**.

---

## Phase 4 — Audit (current session, 2026-12-05)

The student approved proceeding to Phase 4. Two read-only audit subagents were invoked:
`test-reviewer` and `complexity-auditor`. Both were instructed not to edit files or run
commands. Their findings were reviewed, and the accepted fixes were applied only to
`test/LabTestRunner.java` and `src/SortingDemo.java`. No supplied test was weakened.

### Final verification commands and results

```bat
cmd /c run-tests.bat
java -cp out SortingDemo
javac -Xlint:all -d out src\*.java test\*.java
```

| Command | Exit code | Evidence |
|---|---:|---|
| `cmd /c run-tests.bat` | 0 | `evidence/phase4-final-tests.txt` |
| `java -cp out SortingDemo` | 0 | `evidence/phase4-final-demo.txt` |
| `javac -Xlint:all ...` | 0 (no warnings) | `evidence/phase4-lint-compile.txt` |

The final suite reports **37 `PASS:` lines** and `Test passed.`, verified with:

```powershell
(Select-String -Path evidence\phase4-final-tests.txt -Pattern '^PASS:').Count
# 37
```

The assertions-disabled guard was re-verified: running without `-ea` throws
`IllegalStateException: Assertions are disabled...` and exits 1
(`evidence/phase2-no-ea-guard.txt`).

### Final 37-check list (actual PASS lines)

```text
PASS: Supplied: bubbleSort [5, 3, 1]
PASS: Student-authored: bubbleSort duplicate values
PASS: Student-authored: bubbleSort reverse-sorted input
PASS: Boundary: bubbleSort empty input
PASS: Boundary: bubbleSort single item
PASS: Boundary: bubbleSort already sorted
PASS: All sorts: empty input
PASS: All sorts: single item
PASS: All sorts: two items
PASS: All sorts: already sorted
PASS: All sorts: reverse sorted
PASS: All sorts: duplicate values
PASS: All sorts: all values equal
PASS: All sorts: negative and extreme values
PASS: Counters: empty input has zero operations
PASS: Counters: bubbleSort small input
PASS: Counters: selectionSort small input
PASS: Counters: insertionSort small input
PASS: Counters: formula checks at n = 10
PASS: Counters: formula checks at n = 100 and n = 1000
PASS: Counters: manual trace array [7, 3, 9, 2, 5]
PASS: Counters: SortStats reset
PASS: Correctness: one-argument display methods sort
PASS: Correctness: larger deterministic unsorted input
PASS: Students: stable grade ties
PASS: Students: alphabetical by name
PASS: Students: case-insensitive name tie is stable
PASS: Students: information preserved by grade sort
PASS: Students: information preserved by name sort
PASS: Students: empty input
PASS: Students: single input
PASS: Invalid: null int array rejected
PASS: Invalid: null instrumented inputs rejected
PASS: Invalid: null student array rejected
PASS: Invalid: null student element rejected
PASS: Invalid: null student element in name sort rejected
PASS: Invalid: blank student name rejected
```

### test-reviewer findings and decisions

The `test-reviewer` confirmed the supplied test was intact and that all six workbook
cases, all three algorithms, the counter checks, object sorting, stability, and invalid
contracts were covered. It also identified gaps that could let a wrong implementation
pass. Each recommendation was accepted and fixed, then the full suite was rerun.

| # | Recommendation (summary) | Decision | Reason / fix |
|---|---|---|---|
| T1 | Empty input was not checked for zero counters | Accepted | Added `Counters: empty input has zero operations` for all three sorts. |
| T2 | Case-insensitive name-tie test used only two names and could pass accidentally | Accepted | Replaced with a five-name case-tie case (`alice`, `Alice`, `ALICE`, `Bob`, `Zoe`) asserting exact order. |
| T3 | Two-argument overloads had no null-array / null-`SortStats` tests | Accepted | Added `Invalid: null instrumented inputs rejected` covering both arguments for all three sorts. |
| T4 | `sortByName` had no null-element test | Accepted | Added `Invalid: null student element in name sort rejected`. |
| T5 | Correctness rested on small fixed arrays only | Accepted | Added `Correctness: larger deterministic unsorted input` over a seeded 100-element array, checking sorted order and multiset preservation. |
| T6 | One-argument display methods were exercised only for Bubble Sort | Accepted | Added `Correctness: one-argument display methods sort` for Selection and Insertion. |
| T7 | Student empty and single cases were combined | Accepted | Split into `Students: empty input` and `Students: single input`. |
| T8 | Student information preservation was checked only for the grade sort | Accepted | Added `Students: information preserved by name sort`. |
| T9 | Exception tests checked only the type, not the message | Accepted | `assertThrowsIllegalArgument` now also checks a message fragment. |
| T10 | Duplicate counters were asserted only for Insertion Sort | Accepted | Added duplicate-count assertions for Bubble and Selection. |
| T11 | Formula checks stopped at n = 10 | Accepted | Added `Counters: formula checks at n = 100 and n = 1000` (including Selection at n = 1000 = 499500). |

No recommendation from the test reviewer was rejected. The supplied `[5, 3, 1]` test and
its `"BubbleSort failed"` message remain unchanged.

### complexity-auditor findings and decisions

The `complexity-auditor` confirmed that the Bubble Sort best-case O(n) claim is genuinely
due to the early-exit flag, that Selection Sort is Θ(n²) in all cases, that Insertion
Sort is order-sensitive, that auxiliary space is O(1) for all three, and that the pinned
Bubble variant's measured counts are internally consistent.

| # | Recommendation (summary) | Decision | Reason / fix |
|---|---|---|---|
| C1 | Sorted/reverse/duplicate shapes alone do not illustrate an ordinary unsorted average case | Accepted | Added a deterministic `shuffled` dataset (fixed seed, Fisher–Yates) to `SortingDemo`. |
| C2 | An all-equal dataset would make the stability/duplicate behavior unambiguous | Accepted | Added an `all-equal` dataset; Bubble and Insertion do n−1 comparisons, Selection stays quadratic. |
| C3 | Larger formula assertions would catch a wrong growth rate | Accepted | Added n = 100 and n = 1000 assertions in `Counters: formula checks at n = 100 and n = 1000`. |
| C4 | The write-count caveat and the Insertion Sort run-off should be stated explicitly | Accepted | Documented in `SortStats`, `TRACE.md`, and the complexity notes. |

No complexity recommendation was rejected. One minor observation was noted but not acted
on: the auditor said the evidence files were flagged as binary by its reader. This is a
tool-side encoding artifact; the files were regenerated as UTF-8 without BOM with
command/exit-code headers, and they read correctly in this workspace.

### Agent-contribution table

| # | Role | Contribution | Student action |
|---|---|---|---|
| 1 | Plan reviewer (`general` subagent, read-only) | Challenged the plan, workspace, counter definitions, and test strategy (23 findings). | Reviewed and approved the plan; later verified the reviewer's counts against real runs. |
| 2 | Implementer (main agent) | Wrote `SortStats`, `BasicSorts`, `Student`, `StudentSorter`, and `SortingDemo`. | Must review and be able to explain every method. |
| 3 | Test author (main agent) | Wrote the supplied-preserving acceptance suite and student-authored tests. | Must be able to explain why each test fails on a stub. |
| 4 | `test-reviewer` (read-only subagent) | Audited coverage, assertion strength, and test integrity; found 11 gaps. | Accepted all 11 fixes; reran the suite. |
| 5 | `complexity-auditor` (read-only subagent) | Audited complexity claims and instrumentation; confirmed the pinned variant and found 4 improvements. | Accepted all 4 improvements; regenerated evidence. |
| 6 | Documenter (main agent) | Wrote `TRACE.md`, `CHALLENGE.md`, `REFLECTION.md`, `REPORT.md`, and this log. | Must fill personal placeholders and defend the content. |

### Independently verified agent error

The Plan reviewer stated that Insertion Sort on `[7, 3, 9, 2, 5]` performs **7**
comparisons and that Bubble Sort on `[5, 3, 1]` performs **4**. Both were checked against
the actual pinned code, not accepted on authority:

- Insertion Sort measures **8** comparisons on `[7, 3, 9, 2, 5]` (the extra one is the
  final false comparison when `j >= 0` but `arr[j] <= key`). The step-by-step trace is in
  `TRACE.md`, and the value is asserted by `Counters: manual trace array [7, 3, 9, 2, 5]`.
- Bubble Sort measures **3** comparisons on `[5, 3, 1]` because `pass < arr.length - 1`
  runs exactly two passes and the array is already sorted after the second pass. The
  reviewer's 4 belongs to a variant with an extra no-swap pass.

The tests use the measured values, not the reviewer's numbers. This is the concrete
example of the student independently verifying an agent recommendation rather than
trusting it.

### Phase 4 status

Complete. The final suite passes 37 checks with assertions enabled, the lint build is
clean, the demo runs, and the audit recommendations are recorded with reasons. Remaining
work is student-owned: fill personal placeholders, capture any required screenshots,
review and defend the code, and remove `out/` before submission. See
`SUBMISSION_CHECKLIST.md`.