# Kanonik Core – demo

A fictitious Camunda 8 project (credit application with DMN, workers in Java and Go) that shows the
[Kanonik Core](https://github.com/der-weisse-schwan/kanonik-core) GitHub Action at work.

- On `main` model and code agree – the check is green.
- The open pull request **“Rename job type in the model”** changes one job type in the BPMN file. The code still
  uses the old name, so instances would get stuck at “Kunden benachrichtigen”. The action reports it as an annotation
  right on the changed line, the full report is in the job summary.

The workflow is all it takes:

```yaml
- uses: actions/checkout@v5
- uses: der-weisse-schwan/kanonik-core@v0.4.1
```

| File | What |
|---|---|
| `src/main/resources/kreditantrag.bpmn` | the process |
| `src/main/resources/risiko.dmn` | decisions: risk, amount class, conditions |
| `src/main/java/…/KreditWorker.java` | Spring workers (`@JobWorker`) |
| `src/main/java/…/AntragController.java` | REST endpoint that starts the process |
| `benachrichtigung/archiv-worker.go` | a worker in Go |

All names, data and code are invented. License: Apache-2.0.
