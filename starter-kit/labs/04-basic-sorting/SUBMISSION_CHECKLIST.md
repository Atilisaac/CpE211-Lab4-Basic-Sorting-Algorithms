# Submission Checklist — Lab 4: Basic Sorting Algorithms

Lab folder: `starter-kit/labs/04-basic-sorting/`
Student: Isaac Isaiah D. Atil — Section BSCPE-2 — Date December 6, 2026

This checklist is honest about what has been verified and what the **student must
still do**. Items marked `[x]` were verified in this workspace; items marked `[ ]`
are outstanding and must not be claimed as done until the student completes them.

## Code and tests

- [x] `src/BasicSorts.java` implements Bubble, Selection, and Insertion Sort in
      ascending order.
- [x] No Java library sorting method (`Arrays.sort`, `Collections.sort`, etc.) is
      used; scan evidence in `evidence/no-library-sort-scan.txt`.
- [x] `SortStats` counts comparisons, writes, and swaps with documented definitions.
- [x] `Student` and `StudentSorter` implement stable grade sorting and alphabetical
      name sorting.
- [x] Supplied `[5, 3, 1]` test is preserved, not deleted or weakened.
- [x] Student-authored tests fail against the stub in Phase 2
      (`evidence/phase2-initial-failure.txt`).
- [x] Final suite passes: **37 checks**, exit code 0, with `-ea`
      (`evidence/phase4-final-tests.txt`).
- [x] `javac -Xlint:all` build is clean, no warnings
      (`evidence/phase4-lint-compile.txt`).
- [x] Assertions-disabled run is rejected, proving the `-ea` guard works
      (`evidence/phase2-no-ea-guard.txt`).
- [x] `out/` and `*.class` are excluded by `.gitignore` and removed before submission.

## Documentation

- [x] `AGENT_LOG.md` records PLAN → TEST → BUILD → AUDIT with real evidence.
- [x] `TRACE.md` contains full manual traces for `[7, 3, 9, 2, 5]`.
- [x] `CHALLENGE.md` answers the Ω(n log n) question.
- [x] `REFLECTION.md` contains the five reflection answers.
- [x] `REPORT.md` contains objectives, concepts, pseudocode, trace summary, output,
      complexity table, challenge summary, and reflection summary.
- [ ] Student has read and understood every document and can defend the code.

## Evidence

- [x] Real test output captured in `evidence/phase4-final-tests.txt`.
- [x] Real demo output captured in `evidence/phase4-final-demo.txt`.
- [x] Baseline source hashes recorded in `evidence/baseline-hashes.txt`.
- [x] Four genuine console screenshots captured from real runs:
      `evidence/screenshots/01a-test-suite-pass-top.png`,
      `evidence/screenshots/01b-test-suite-pass-bottom.png`,
      `evidence/screenshots/02-demo-array-student.png`, and
      `evidence/screenshots/03-demo-dataset-continued.png`.

## Personal and submission hygiene

- [x] Student name, section, and date filled in on `REPORT.md`, `REFLECTION.md`, and
      this checklist.
- [ ] Student signature added to `REPORT.md` (left blank for handwritten signing).
- [x] No credentials, passwords, tokens, or sensitive personal data in any submitted
      file.
- [x] No public session links or chat transcripts included.
- [x] `out/`, `*.class`, and temporary files removed from the submission.
- [x] Submission package contains only the lab folder contents (no unrelated
      projects).
- [ ] Student has reviewed the AI-assisted work and accepts responsibility for it.

## Verification commands (run from `labs/04-basic-sorting/`)

```bat
cmd /c run-tests.bat
java -cp out SortingDemo
```

Expected: `Test passed.` with exit code 0, and the demo tables printed without error.

> **Note on academic honesty:** AI assistance was used and is disclosed. The student
> must not submit work they cannot explain. Fill in the outstanding items above and
> review `AGENT_LOG.md` before submitting.
