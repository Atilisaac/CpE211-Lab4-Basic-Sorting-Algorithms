# AGENTS.md — DSA Lab Workspace Rules

> **Reconstruction note (recorded honestly):** the instructor-provided starter-kit was
> NOT present on this machine. `AGENTS.md`, `opencode.json`, `.opencode/agents/`, and
> the lab scaffold under `labs/04-basic-sorting/` were reconstructed with the
> student's approval for **DSA Lab 4 — Basic Sorting Algorithms (DSA-WB-04)**, following
> the workbook's required structure and commands. They are not the original
> instructor-provided files. Toolchain: `javac/java` 21.0.11, Windows PowerShell.

## Project layout

- `labs/04-basic-sorting/` — the ONLY directory where Lab 4 work happens
  - `src/BasicSorts.java` — implementation target (currently a stub with an explicit TODO)
  - `test/LabTestRunner.java` — acceptance runner; never delete or weaken a supplied test
  - `AGENT_LOG.md` — plan, test evidence, and audit decisions; record only what actually happened
  - `REFLECTION.md` — final reflection (to be completed at submission time)
  - `run-tests.bat` / `run-tests.sh` — the workbook's test commands

## Required workflow — Plan → Test → Build → Audit

1. **Plan** — before any code is written, record in `AGENT_LOG.md`: expected behavior,
   pseudocode, edge cases, and predicted complexity. Ask the Plan agent to challenge
   assumptions; no file edits are permitted during plan review.
2. **Test** — inspect the supplied runner, add at least one meaningful student-authored
   assertion that fails against the stub, run the suite, and record the exact failure
   observed. Do not fabricate results.
3. **Build** — edits to `src/` are allowed ONLY after the plan and failing-test evidence
   are recorded. Restrict implementation changes to `src/`. Inspect every diff.
4. **Audit** — compile and run the complete suite with assertions enabled, then invoke
   `@test-reviewer` and `@complexity-auditor` (read-only agents) and record every
   accepted/rejected recommendation with a written reason in `AGENT_LOG.md`.

## Test commands (workbook)

```bat
javac -d out src/*.java test/*.java
java -ea -cp out LabTestRunner
```

Windows: `run-tests.bat`. macOS/Linux: `run-tests.sh`. Assertions are mandatory (`-ea`).

## Hard rules

- Never delete or weaken a supplied test to make the suite pass.
- Record only real command output in `AGENT_LOG.md`. Do not fabricate results.
- Work only inside `labs/04-basic-sorting/`. Do not modify unrelated projects.
- Submit without `out/`, credentials, or personal data.
