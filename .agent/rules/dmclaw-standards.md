# DMClaw Engineering Standards

You are working on DMClaw, a vertical AI operating system for digital marketing. Whenever you write, refactor, or suggest code, you must strictly adhere to the following rules.

## 1. Language & Runtime

- **TypeScript strict mode** throughout. Enable `strict: true`, `noUncheckedIndexedAccess: true`, `exactOptionalPropertyTypes: true` in tsconfig.
- **Node.js >= 22.** Use modern Node APIs. No polyfills for features available in Node 22+.
- **ES2022+ syntax.** `const` and `let` only. Never `var`. Top-level `await` where appropriate.
- **No `any` type** except at system boundaries (external API responses, untyped libraries). Prefer `unknown` + type guards. Document why if `any` is truly necessary.
- **Zod for runtime validation.** Define Zod schemas as the source of truth. Derive TypeScript types from them using `z.infer<>`. This applies to all YAML configs, API inputs, and external data.

## 2. Code Style & Structure

- **Small, focused functions.** A function does one thing well. If it has "and" in the description, split it.
- **Pure functions preferred.** Side effects (DB writes, API calls, file I/O) are isolated in clearly named functions (`saveToDatabase`, `fetchFromAPI`).
- **Descriptive names.** `calculateBrandQualityScore()` not `calcScore()`. No single-letter variables except standard loops (`i`, `j`).
- **Barrel exports.** Every package has an `index.ts` that re-exports the public API. Internal modules are not directly importable from outside the package.
- **Colocation.** Tests live next to their source files: `foo.ts` + `foo.test.ts`. Types live in `types/` within the package.

## 3. Async & Error Handling

- **`async/await` for all asynchronous operations.** No raw `.then().catch()` chains. No callbacks unless required by a legacy library.
- **`try/catch` on all async operations.** Never let a promise rejection go unhandled.
- **Structured error objects.** Never throw bare strings. Use typed error classes or a `Result<T, E>` pattern where appropriate.
- **Return standard HTTP status codes** and structured JSON error responses for API endpoints:
  ```json
  { "error": { "code": "BRAND_NOT_FOUND", "message": "...", "details": {} } }
  ```
- **Never swallow errors.** Always log with context. An empty `catch {}` block is a bug.

## 4. Logging

- **Pino** is the project logger. Never use `console.log`, `console.error`, or `console.warn` in production code. `console.*` is only acceptable in CLI scripts and one-off tools.
- **Tenant-scoped logging.** Every log line in a multi-tenant context MUST include:
  ```typescript
  logger.info({ agencyId, brandId, taskId }, 'Draft phase completed');
  ```
- **Structured, not string-concatenated.** Pass objects to the logger, not template strings.
- **Log levels matter.** `trace` for verbose debug, `debug` for development, `info` for normal operations, `warn` for recoverable issues, `error` for failures, `fatal` for unrecoverable crashes.

## 5. Security

- **No hardcoded secrets.** API keys, database credentials, and tokens come from environment variables only. Validate their presence at startup using Zod.
- **Validate and sanitize all external input.** User payloads, webhook data, API responses, YAML file contents — all pass through Zod validation before processing.
- **No `eval()`.** No dynamic code execution. No `new Function()` with user input.
- **Brand data isolation.** Never allow a query, cache read, or context assembly to access data from a brand the current session is not authorized for. This is a security requirement, not a nice-to-have.
- **Secrets in `.env` only.** Never in YAML configs, never in source code, never in logs.

## 6. Performance

- **No event loop blocking.** Heavy computation (document processing, embedding generation) goes to worker threads or external services.
- **Database queries must be indexed.** Every `WHERE` clause should hit an index. Use `EXPLAIN ANALYZE` during development.
- **Batch operations where possible.** Don't loop N database calls when one batch query works.
- **Token budgets.** LLM calls have token budgets per pipeline phase. Enforce them in the model router.

## 7. Multi-LLM Patterns

- **All LLM calls go through the Model Router** (`@dmclaw/model-router`), which uses **Vercel AI SDK v6** under the hood. No direct API calls to Claude/GPT/Gemini from capabilities.
- **Vercel AI SDK providers:** `@ai-sdk/anthropic`, `@ai-sdk/openai`, `@ai-sdk/google` for cloud. `@ai-sdk/openai` pointed at Ollama endpoint for local models.
- **Log every model routing decision:** task type, model chosen, input tokens, output tokens, latency, cost. AI SDK returns token counts; maintain your own pricing table per model.
- **Prompt templates are versioned files**, not inline strings. Store in `packages/model-router/src/prompts/{capability}/{version}/`.
- **Mock LLM responses in tests.** The `MockModelProvider` returns deterministic responses. Never call real LLMs in test suites.

## 8. Configuration (Identity Cascade)

- **YAML configs validate at startup.** If `AGENCY_SOUL.yaml` or any `BRAND_SOUL.yaml` is malformed, the system refuses to start with a clear error message.
- **Cascade assembly is always fresh.** Never cache a fully-assembled cascade context across requests. Always merge `Agency Soul + Brand Soul + Campaign Context` per-task.
- **Lower overrides higher.** Brand Soul overrides Agency Soul for the same key. Campaign Context overrides Brand Soul.

## 9. Git & Commits

- **Conventional commits:** `feat:`, `fix:`, `chore:`, `refactor:`, `docs:`, `test:` prefixes.
- **No AI signatures.** Never include comments, annotations, or commit messages indicating code was AI-generated.
- **No AI config files outside `.agent/`.** Don't create `.cursorrules`, `.copilotignore`, or similar files in locations other than where they belong.
- **Branch naming:** `feat/short-description`, `fix/short-description`, `chore/short-description`.

## 10. Testing

- **Vitest** is the test runner. Tests use `describe`/`it`/`expect`. Mock functions use `vi.fn()`, `vi.mock()`, `vi.spyOn()`.
- **Arrange-Act-Assert pattern.** Every test has clear setup, execution, and verification phases.
- **Mock external dependencies.** Database calls, API requests, file system operations, LLM calls — all mocked in unit tests.
- **Reference test brand "Acme Corp"** with known guidelines for integration tests.
- **Coverage target:** 80%+ for core packages (`@dmclaw/core`, `@dmclaw/orchestrator`, `@dmclaw/identity-cascade`).

## 11. Database (Drizzle ORM)

- **Drizzle ORM** is the ORM. Schema definitions live in `packages/database/src/schema/`.
- **One package owns the schema.** `packages/database` is the single source of truth for all table definitions and migrations. Other packages import types, never define tables.
- **Migrations:** Generated via `drizzle-kit generate`. Every migration must be reversible (up + down). Run with `drizzle-kit migrate`.
- **pgvector:** Use Drizzle's built-in vector column types and distance functions (`cosineDistance`, `l2Distance`, etc.) for similarity search. First migration must include `CREATE EXTENSION IF NOT EXISTS vector;`.
- **Query patterns:** Use Drizzle's query builder for typed queries. Raw SQL only for queries Drizzle cannot express.

## 12. State Machines (XState v5)

- **XState v5** manages all pipeline phase transitions. Each pipeline run is an XState actor.
- **Phase transitions are events** (e.g., `RESEARCH_COMPLETE`, `QUALITY_GATE_PASSED`, `QUALITY_GATE_FAILED`).
- **Quality gates are guard conditions** on transitions. A phase cannot advance until its gate passes.
- **Persistence:** Use `getPersistedSnapshot()` to serialize pipeline state to PostgreSQL (`pipeline_states` table). Restore with `snapshot` option when resuming interrupted pipelines.
- **Machine definitions** live in `packages/orchestrator/src/machines/`.

## 13. Events

- **In-process events:** Typed EventEmitter wrapper with TypeScript generics. For events that stay within a single service.
- **Cross-service events:** Redis Pub/Sub for events that need to reach other processes/services.
- **Job lifecycle events:** BullMQ `QueueEvents` (Redis Streams) for pipeline job events. These have delivery guarantees.
- **Event naming:** `domain:entity:action` pattern — e.g., `content:draft:completed`, `quality:gate:failed`.
- **Event schemas:** Zod schemas for every event payload, centralized in `packages/events/src/schemas/`. Both EventEmitter and Redis publishers validate against these.
- **Fire-and-forget vs guaranteed:** Use Redis Pub/Sub for notifications. Use BullMQ or Redis Streams for events that must not be lost (billing, audit).
