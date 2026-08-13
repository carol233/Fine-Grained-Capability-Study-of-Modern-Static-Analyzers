# Fine-Grained Capability Study of Modern Static Analyzers

This repository accompanies our empirical study of modern static analyzers. It
contains the refined benchmark used in the study and the complete experimental
data released for reviewer inspection.

The study evaluates analyzers at the level of individual analysis capabilities,
rather than reporting only a single aggregate result. Positive and negative test
cases are composed into capability pairs so that an analyzer must detect the
intended flow while suppressing the corresponding spurious flow.

## Repository Structure

```text
.
|-- xAST-testing-benchmark/   # Benchmark refined according to the new metrics
|-- artifact/                 # Complete experimental results for review
`-- README.md
```

## Refined Benchmark

[`xAST-testing-benchmark/`](xAST-testing-benchmark/) contains the benchmark after
refinement based on the new evaluation metrics introduced in our study. The SAST
test suites cover Java, Go, JavaScript, Python 2, and Python 3, and organize cases
by fine-grained capability dimensions such as:

- context sensitivity;
- field sensitivity;
- flow sensitivity;
- object sensitivity;
- path sensitivity;
- single-application tracing; and
- dynamic-language features and dynamic tracing.

Test-case names generally end in `_T` or `_F`. A `_T` case contains the flow or
behavior that should be detected, whereas the corresponding `_F` case should not
be reported. The refined evaluation composes these cases into expressions such as
`T && !F`, requiring both sides to be handled correctly for the capability pair to
pass.

The benchmark directory also retains its original documentation, build files,
supporting tools, and license. See
[`xAST-testing-benchmark/README_en.md`](xAST-testing-benchmark/README_en.md) for
background on the xAST benchmark and its evaluation-system design.

## Experimental Artifact

[`artifact/`](artifact/) provides the complete result data used in our
experiments. The data are included to support transparent inspection of both the
aggregate measurements and the individual decisions behind them.

```text
artifact/
`-- compose_metrics_v2/
    |-- tool_metrics.csv          # Compact per-configuration summary
    |-- tool_metrics.json         # Summary with raw counts and rates
    `-- instance_results/         # Per-instance results for every configuration
```

The artifact contains results for 22 tool-language configurations, including the
evaluated analyzers and ablation configurations. Each CSV file under
[`instance_results/`](artifact/compose_metrics_v2/instance_results/) records the
benchmark item, composed expression, source file, expected label, per-instance
correctness, and the outcome of the complete capability pair.

### Summary Metrics

For each tool-language configuration, `N` is the number of composed capability
pairs. The reported rates are:

| Field | Meaning |
| --- | --- |
| `PPR` | Pair-Pass Rate: the fraction of pairs for which both the positive and negative expectations are satisfied. |
| `TDR` | True Detection Rate: the fraction of pairs whose positive (`T`) case is handled correctly. |
| `FSR` | False Suppression Rate: the fraction of pairs whose negative (`F`) case is handled correctly. |
| `FN_only` | Fraction of pairs that fail only because the positive case is missed. |
| `FP_only` | Fraction of pairs that fail only because the negative case is reported. |
| `Both_Wrong` | Fraction of pairs for which both expectations are violated. |

The JSON summary exposes the raw counts used to calculate these rates. For every
configuration:

```text
PPR        = pair_pass  / pairs
TDR        = t_correct  / pairs
FSR        = f_correct  / pairs
FN_only    = fn_only    / pairs
FP_only    = fp_only    / pairs
Both_Wrong = both_wrong / pairs
```

### Instance-Level Columns

| Column | Description |
| --- | --- |
| `tool` | Tool-language or ablation configuration. |
| `sheet` | Source result sheet/configuration identifier. |
| `pair_row` | Row identifier of the composed capability pair. |
| `pair_name` | Fine-grained capability represented by the pair. |
| `compose_expression` | Logical expression used to combine the test cases. |
| `file_name` | Benchmark source file evaluated in this row. |
| `expected_label` | Expected positive (`T`) or negative (`F`) label. |
| `is_correct` | Whether the analyzer handled this instance correctly (`1` or `0`). |
| `pair_passed` | Whether the full composed expression passed (`1` or `0`). |

Some taxonomy labels are retained in their original language to preserve an
exact correspondence with the source evaluation sheets. All result files are
UTF-8 encoded and can be inspected with standard spreadsheet, JSON, or data-frame
tools.

## Quick Inspection

The aggregate results are available in both CSV and JSON formats:

```bash
column -s, -t artifact/compose_metrics_v2/tool_metrics.csv | less -S
python3 -m json.tool artifact/compose_metrics_v2/tool_metrics.json | less
```

To inspect a particular analyzer at instance level, open the corresponding file,
for example:

```bash
less artifact/compose_metrics_v2/instance_results/CodeQLJava.csv
```

## Notes for Reviewers

- Use `tool_metrics.csv` for a compact comparison across configurations.
- Use `tool_metrics.json` to verify the aggregate rates from the raw counts.
- Use `instance_results/*.csv` to trace an aggregate value back to individual
  benchmark files and composed capability pairs.
- Treat each tool-language entry as a separate configuration; results should not
  be compared as if all tools supported the same languages.
