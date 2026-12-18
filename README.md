# MACA-Generated Java 21 / Spring Boot 3 / Gradle 9 Tasks REST API

An unmodified Java 21 + Spring Boot 3 + Spring Data JPA + H2 + Jakarta Bean Validation + Gradle 9 REST API generated end-to-end **100% locally** by [MACA (Multi-Agent Coding Assistant)](https://github.com/GSSwain/multi-agent-coding-assistant) on Gemma 4 (`gemma4:12b-it-q4_K_M`) via Ollama with zero cloud API calls.

## Prompt

```text
Build a Java 21 Spring Boot 3 Gradle REST API for managing projects and tasks backed by Spring Data JPA and an H2 in-memory database, with Jakarta Bean Validation, a global @RestControllerAdvice error handler, CRUD endpoints for /api/projects and /api/tasks, GET /api/projects/{id}/summary for per-project task status counts (TODO, IN_PROGRESS, DONE), PATCH /api/tasks/{id}/status?status=..., and JUnit 5 unit and MockMvc integration tests.
```

## MACA Configuration

- **MACA Version:** `1.0.0a0` (`maca-ai`), base commit `c88c991` (PR #91 default `temperature=0.1`, PR #92 QA feedback & modular `tech_skills`) + PR #94 / Issue #96 (`8784692`, `d1624ed` — DAG `T8A` IDs, Spring Boot major-version matching, environment-aware & manifest-grounded `ResearcherAgent`)
- **Model:** `--model gemma` → `gemma4:12b-it-q4_K_M` (`http://127.0.0.1:11434`, `temperature=0.1`, `num_ctx=32768`, `kv_cache=q8_0`, `flash_attention=1`)
- **Active Tech Skills:** `jvm` + `spring_boot` (`src/maca/tech_skills/jvm_skill.py`)
- **Host:** Apple M3 Pro (18 GB unified memory, macOS `arm64`), OpenJDK `21.0.9` (Zulu), Gradle `9.0.0`
- See [MACA_GENERATION.md](MACA_GENERATION.md) for full environment metadata.

## Execution Time & Per-Agent Breakdown

Metrics extracted from [.maca/build-a-java-21-spring-ce6e2d/task.json](.maca/build-a-java-21-spring-ce6e2d/task.json):

- **Overall Recorded Model Time:** **134.1 min** (`8,043.6s` across **35** LLM calls)
  - Clarification → Planning → Spec (shared GPU during initial overlap): **53.1 min** (`3,187.9s`, 8 calls)
  - 14-Subtask DAG Coding (`T1`–`T14`, dedicated GPU): **26.8 min** (`1,608.7s`, 15 calls)
  - Post-Issue-#96 Resume Fix + QA Gate + Reviewer (dedicated GPU): **54.1 min** (`3,246.9s`, 12 calls)
- **Evaluated Complexity:** `COMPLEX` (14-subtask DAG `T1`–`T14`, 30 promoted files)
- **Iterations:** `verify_completion`: 5 | `qa_gate`: 2 | `review`: 1 (**APPROVED** on Attempt 1)
- **Verification:** `gradle clean test` → **21/21 tests passed** in `5s` across 6 test suites (0 failures, 0 errors, 0 skipped)

| Agent | Calls / Iterations | Total Time | Avg / Call | Thinking Levels |
| :--- | ---: | ---: | ---: | :--- |
| **SpecCoder** | 19 (14 DAG + 5 fixes) | 71.5 min (`4,288.0s`) | `225.7s` | `false`: 15, `low`: 1, `medium`: 1, `high`: 2 |
| **SpecWriter** | 2 (spec + simplify) | 27.1 min (`1,626.8s`) | `813.4s` | `medium`: 2 |
| **Researcher** | 9 | 21.1 min (`1,265.8s`) | `140.6s` | `false`: 9 |
| **Planner** | 1 | 6.4 min (`382.9s`) | `382.9s` | `medium`: 1 |
| **Reviewer** | 1 (approved on #1) | 4.8 min (`285.5s`) | `285.5s` | `medium`: 1 |
| **Clarifier** | 1 | 1.5 min (`89.5s`) | `89.5s` | `false`: 1 |
| **CodeCompletionVerifier** | 1 | 1.0 min (`57.6s`) | `57.6s` | `false`: 1 |
| **QAEngineer** | 1 (2 gate attempts) | 0.8 min (`47.4s`) | `47.4s` | `false`: 1 |
| **Total** | **35** | **134.1 min (`8,043.6s`)** | **`229.8s`** | `false`: 27, `low`: 1, `medium`: 5, `high`: 2 |

## Where to Find MACA Artifacts

All pipeline artifacts are committed under [`.maca/build-a-java-21-spring-ce6e2d/`](.maca/build-a-java-21-spring-ce6e2d/):

- **Plan & Spec:** [plan.md](.maca/build-a-java-21-spring-ce6e2d/plan.md) · [spec.md](.maca/build-a-java-21-spring-ce6e2d/spec.md)
- **Progress & Test Report:** [progress.md](.maca/build-a-java-21-spring-ce6e2d/progress.md) · [test_report.md](.maca/build-a-java-21-spring-ce6e2d/test_report.md)
- **Full Execution Telemetry & Research Traces:** [task.json](.maca/build-a-java-21-spring-ce6e2d/task.json) · [research_trace.json](.maca/build-a-java-21-spring-ce6e2d/research_trace.json)
- **Per-Agent Checklists:** [clarifier.todo](.maca/build-a-java-21-spring-ce6e2d/clarifier.todo) · [planner.todo](.maca/build-a-java-21-spring-ce6e2d/planner.todo) · [spec.todo](.maca/build-a-java-21-spring-ce6e2d/spec.todo) · [coder.todo](.maca/build-a-java-21-spring-ce6e2d/coder.todo) · [code_completion_verifier.todo](.maca/build-a-java-21-spring-ce6e2d/code_completion_verifier.todo) · [qa.todo](.maca/build-a-java-21-spring-ce6e2d/qa.todo) · [reviewer.todo](.maca/build-a-java-21-spring-ce6e2d/reviewer.todo)
- **Session & Trace Databases:** [`.maca/tasks.json`](.maca/tasks.json) · [`.maca/traces.db`](.maca/traces.db) · [`.maca/adk_sessions.db`](.maca/adk_sessions.db)

## Running & Testing Locally

```sh
# Requires Java 21 and Gradle 9+
gradle clean test
gradle bootRun
```
