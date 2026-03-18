# DMClaw — Agent Instructions

> This is the universal agent instruction file for DMClaw. It works across all AI coding platforms (Claude Code, Cursor, Windsurf, Copilot, Cline, and others). For deeper context, read the `.ai-context/` and `.agent/` directories.

---

## Project Identity

**DMClaw** is a vertical AI operating system for digital marketing — forked from OpenClaw (open-source personal AI assistant OS, 320k+ stars, MIT licensed). DMClaw is not an app with features; it is an OS with an ecosystem.

- **Author:** Indranil "Neel" Banerjee
- **Status:** Pre-Implementation (March 2026) — Phase 0 starting
- **Ecosystem:** Part of NeelVerse
- **License:** Proprietary (DMClaw-specific code). MIT retained for forked OpenClaw components.

## Who It Serves

1. **Solo founders / small teams (1-5 people):** DMClaw IS the agency — replaces the 50-200 person organizational machinery with AI capabilities.
2. **Large agencies (20-500+ people):** DMClaw is the acceleration layer — 3-5x productivity, same headcount.

---

## Architecture Summary

### Core Concepts

- **Identity Cascade:** `Agency Soul -> Brand Soul -> Campaign Context` — YAML configs where lower levels override higher. This is the product's moat. Every AI capability receives the full cascade as context, producing contextually appropriate output for any client/industry/campaign automatically.
- **Compression Model:** Replaces org hierarchy (pods, departments, PMs, specialists) with intelligent orchestration that delivers equivalent outcomes.
- **Autonomy Dial:** 0-4 levels, configurable per-capability, per-client, per-task-type. Level 0 = assist only, Level 4 = full autopilot.
- **Capabilities, not departments:** ContentForge, SEO, Ads, Creative, Analytics, Reporting, Client Comms, Sales Support, Strategy, AEO. Each is a pluggable skill, not a fixed department.

### System Layers (top to bottom)

```
Channel Layer        — WhatsApp (Baileys), Slack (Bolt), Email (Gmail Pub/Sub), Telegram, Web UI
Gateway Core         — WebSocket control plane, sessions, auth, RBAC, event bus (forked from OpenClaw)
Operational Config   — YAML-configurable org structure, approval chains, autonomy levels, KPI hierarchies
Orchestration Engine — Task decomposition, capability routing, quality gates, priority queue (BUILT NEW)
Capability Layer     — Bundled skills + Community (DMClawHub) + Agency-private
Integration Layer    — MCP-compatible connectors (Google Workspace, ad platforms, SEO tools, CRMs)
Knowledge Infra      — Brand Vaults (per-brand docs -> embeddings -> RAG), Data Source Vaults
Memory System        — Campaign memory, decision logs, performance data, inter-capability context
Model Routing        — Multi-LLM selection per task, cost optimization, fallback chains
Foundation           — PostgreSQL + pgvector, Redis + BullMQ, file storage, logging
```

### Two Execution Paradigms
1. **Pipeline** (ContentForge-style): Sequential phases with quality gates. Research -> Fact Check -> Draft -> Validate -> Structure -> Optimize -> Review -> Output.
2. **Conversational** (chat agent): Interactive back-and-forth for strategy, brainstorming, Q&A. Uses OpenClaw's Pi agent runtime.

### Data Model
```
Agency
  +-- Users (roles: Admin, Pod Lead, Specialist, Viewer, Client)
  +-- Agency Soul (AGENCY_SOUL.yaml)
  +-- Brands[]
  |     +-- Brand Soul (BRAND_SOUL.yaml)
  |     +-- Brand Vault (docs, guidelines, past content)
  |     +-- Data Source Vault (trusted sources config)
  |     +-- Campaigns[]
  |     |     +-- Campaign Context (CAMPAIGN.yaml)
  |     |     +-- Tasks[] -> capability -> pipeline -> quality gates -> deliverables
  |     |     +-- Campaign Memory
  |     +-- Brand Memory
  +-- Capabilities (installed skills)
  +-- Integrations (configured connectors)
  +-- Agency Memory (cross-brand learning)
```

---

## Tech Stack

- **Runtime:** Node.js >= 22, TypeScript throughout
- **Package Manager:** pnpm (monorepo)
- **Gateway:** WebSocket (ws) + Express/Fastify for REST APIs
- **Database:** PostgreSQL with pgvector extension
- **ORM:** Drizzle ORM (SQL-like, first-class pgvector support, no codegen)
- **Cache/Queue:** Redis + BullMQ
- **Frontend:** Next.js 15 (agency workspace)
- **State Machine:** XState v5 (pipeline phase transitions, actor model, persistence)
- **LLM Abstraction:** Vercel AI SDK v6 (TypeScript-native, streaming, multi-provider)
- **LLM Providers:** Anthropic (Claude), OpenAI (GPT), Google (Gemini), self-hosted (LLaMA/Ollama)
- **Integrations:** MCP protocol (Model Context Protocol) as primary standard
- **Event Bus:** Typed EventEmitter (in-process) + Redis Pub/Sub (cross-service) + BullMQ QueueEvents (job lifecycle)
- **Testing:** Vitest (native ESM/TS, pnpm workspace support)
- **Observability:** Pino (logging) + OpenTelemetry (tracing) + Prometheus (metrics)
- **Deployment:** Docker (primary)

### Monorepo Package Naming
```
@dmclaw/core              — Shared types, utilities, constants
@dmclaw/gateway           — WebSocket server, sessions, auth, RBAC
@dmclaw/orchestrator      — Task decomposition, pipeline engine, quality gates
@dmclaw/identity-cascade  — Agency Soul / Brand Soul / Campaign Context loader & validator
@dmclaw/knowledge         — Brand Vaults, Data Source Vaults, RAG, document processing
@dmclaw/memory            — Cross-capability shared state, decision logs, learning
@dmclaw/model-router      — Multi-LLM selection, cost optimization, fallback chains
@dmclaw/capability-contentforge — Content production pipeline
@dmclaw/capability-seo    — SEO audits, keyword research, tracking
@dmclaw/capability-ads    — PPC campaign management
@dmclaw/integration-*     — Per-integration connector packages
@dmclaw/channel-*         — Per-channel adapter packages
@dmclaw/web               — Next.js 15 agency workspace UI
```

---

## Current Build Phase

**Phase 0 — Fork & Foundation (Weeks 1-3)**
- Fork OpenClaw at latest stable release
- Strip unused channels (IRC, Nostr, Twitch, Zalo, LINE, Matrix, Feishu, Tlon, Synology Chat, Mattermost, Nextcloud Talk, BlueBubbles)
- Strip Voice Wake / Talk Mode
- Rename and rebrand (OpenClaw -> DMClaw)
- Verify stripped Gateway boots with WhatsApp + Slack + WebChat
- Set up DMClaw repo, CI/CD, development environment

**Upcoming:** Phase 1 (Identity Cascade + Operational Layer + RBAC), Phase 2 (Orchestration Engine + ContentForge)

---

## Coding Standards

Read `.agent/rules/dmclaw-standards.md` for the full spec. Key rules:

- **TypeScript strict mode.** No `any` types except at system boundaries. Prefer `unknown` + type guards.
- **ES2022+ syntax.** `const`/`let` only. `async/await` for all async operations.
- **Small, pure functions.** A function does one thing. Side effects are explicit and isolated.
- **Structured logging.** Use Pino. Every log line includes `agencyId` + `brandId` (tenant-scoped). Never `console.log` in production code.
- **Error handling.** `try/catch` on all async. Return structured error objects, not thrown strings. Use Result pattern where appropriate.
- **No hardcoded secrets.** Environment variables only. Validate presence at startup with Zod.
- **No AI signatures.** Never include comments like "generated by AI" or AI-specific commit messages.

---

## Architectural Guardrails

These are engineering principles that must be followed throughout the build. They come from experience building similar multi-tenant AI systems.

### Design Principles
- **Interface contracts first.** Define `Capability`, `ChannelAdapter`, `Integration` TypeScript interfaces before any implementation. Everything builds against these contracts.
- **YAML validation at startup.** Use Zod schemas to validate every YAML config (Agency Soul, Brand Soul, Campaign Context). Fail loudly at boot, not silently at runtime.
- **Pipeline as state machine.** Use XState v5 for pipeline phase transitions. No ad-hoc if/else chains for phase management. Each pipeline run is an actor; phase transitions are events; quality gates are guard conditions.
- **Idempotent capability phases.** Every pipeline phase must be re-runnable without side effects. This enables quality gate feedback loops without data corruption.
- **Event naming convention:** `domain:entity:action` — e.g., `content:draft:completed`, `quality:gate:failed`, `brand:context:updated`.

### Multi-Tenancy Guardrails
- **Never cache assembled cascade context across brands.** Always assemble fresh per-task. Brand context pollution (leaking one client's data into another's processing) is the #1 operational risk.
- **Tenant-scoped everything.** Every log line, every DB query, every cache key includes `agencyId` + `brandId`.
- **Brand isolation is enforced at session, data, context, and output levels.** No shortcuts.

### Multi-LLM Guardrails
- **Log every model routing decision.** Task type, model chosen, input/output token count, cost, latency. This data is essential for optimization.
- **Version every prompt template.** When changing a prompt, keep the old version. Enables A/B testing and rollback.
- **Set token budgets per pipeline phase.** Research phase might need 8K output tokens; SEO optimization might need 2K. Prevent runaway costs.
- **Cost tracking from day one.** Log every LLM API call with token count and estimated cost. Build the cost dashboard before you need it.

### Testing Strategy
- **Mock LLM provider for unit tests.** Never call real LLMs in tests. Create a `MockModelProvider` that returns deterministic responses.
- **Reference test brand.** Create a "Acme Corp" brand context with known guidelines, voice, and compliance rules. Run the full pipeline against it for integration tests.
- **Snapshot testing for pipeline outputs.** When you change a prompt or pipeline phase, snapshot the output and compare. Catches regressions in content quality.

### Operations
- **`/health` endpoint** must verify DB, Redis, vector store, and at least one LLM provider are reachable.
- **Graceful degradation.** LLM provider down -> fallback to next provider. Vector store slow -> skip RAG, use cached brand profile.
- **Feature flags per capability.** Every capability has an `enabled` toggle. Don't ship half-built capabilities without a flag.

### Observability
- **Structured logging:** Pino with `agencyId`, `brandId`, `taskId`, `requestId` in every log line. JSON format in production.
- **Distributed tracing:** OpenTelemetry SDK. Trace every request from channel adapter -> gateway -> orchestrator -> capability -> integration. Propagate `traceId` across async BullMQ jobs.
- **Metrics:** Prometheus-compatible. Key metrics: LLM call latency/cost/tokens per model, pipeline phase duration, quality gate pass/fail rate, queue depth, active sessions per brand.
- **Error tracking:** Structured error objects with `code`, `message`, `context`, `stack`. Sentry or similar for production alerting.
- **Dashboards:** Internal ops dashboard from Phase 1. Track LLM spend, pipeline health, error rates, tenant activity.

### Rate Limiting & Cost Protection
- **API rate limiting:** Per-tenant rate limits on API endpoints. Use Redis sliding window counter. Defaults: 100 req/min for workspace, 1000 req/min for webhooks.
- **LLM cost protection:** Daily and monthly budget caps per agency (from `.env`). Per-brand soft limits configurable in Brand Soul. Budget exhaustion -> queue tasks, notify admin, don't silently fail.
- **Pipeline concurrency:** Limit concurrent pipeline runs per brand (default: 3) and per agency (default: 10). BullMQ concurrency settings.
- **Token budgets per phase:** Each pipeline phase has a max token budget. Research might need 8K output; SEO optimization might need 2K. Exceeding budget -> warning log + truncation, not failure.

### Backup & Recovery
- **Database:** PostgreSQL point-in-time recovery (WAL archiving). Daily logical backups (pg_dump). Test restore monthly.
- **Redis:** RDB snapshots + AOF persistence. Redis is cache-first — data must survive Redis restart but full loss is recoverable from PostgreSQL.
- **Brand Vaults:** Document originals stored in object storage (S3/MinIO). Embeddings are regenerable from source docs.
- **Pipeline state:** XState snapshots persisted to PostgreSQL. Interrupted pipelines resume from last completed phase, not from scratch.
- **Configuration:** All YAML configs (Agency Soul, Brand Soul, Campaign) are version-controlled in Git. Config changes are audited.

### Webhook Security
- **Signature verification:** Every incoming webhook must be verified against its platform's signing secret (Slack signing secret, GitHub webhook secret, Stripe webhook signature, etc.).
- **Replay protection:** Store processed webhook IDs in Redis (TTL: 24h). Reject duplicates.
- **Payload validation:** Zod-validate every webhook payload before processing. Reject malformed payloads with 400, not 500.
- **Rate limiting:** Separate rate limits for webhook endpoints. Higher than API (1000 req/min) but still capped.
- **Timeout handling:** Webhook handlers respond with 200 immediately, then process asynchronously via BullMQ. Never block on LLM calls in webhook handlers.

### API & Schema Versioning
- **API versioning:** URL-prefix versioning (`/api/v1/`, `/api/v2/`). No breaking changes within a version. Deprecation notices 2 versions ahead.
- **Schema evolution:** Drizzle migrations for database schema changes. Every migration is reversible (up + down). Never delete columns in production — deprecate first, remove after confirming no reads.
- **Prompt versioning:** Every prompt template has a version number. Store in `packages/model-router/src/prompts/`. Old versions retained for A/B testing and rollback.
- **Event schema versioning:** Event payloads include a `version` field. Consumers handle version differences gracefully. Zod schemas per event version in `packages/events/`.

### Git & Dev Workflow
- **Conventional commits:** `feat:`, `fix:`, `chore:`, `refactor:`, `docs:`, `test:` prefixes.
- **Branch naming:** `feat/identity-cascade`, `fix/brand-isolation-leak`, `chore/strip-irc-channel`.
- **PR-based workflow.** No direct commits to `main`. Feature branches -> PR -> review -> squash merge.
- **No force pushes to main/develop.**

---

## File Structure

```
DMClaw/
+-- .agent/                        # Control plane — agent behavior rules
|   +-- rules/
|   |   +-- dmclaw-standards.md    # Coding standards
|   |   +-- .agentignore           # Files agents should skip
|   |   +-- auto-log.md            # Session logging requirement
|   +-- workflows/
|       +-- code-review.md         # Code review template
|       +-- generate-tests.md      # Test generation template
+-- .ai-context/                   # Knowledge base — project memory
|   +-- project_context.md         # What DMClaw is, who it's for
|   +-- architecture.md            # System design summary
|   +-- BRD.md                     # Business requirements
|   +-- test_cases.md              # Master test scenarios
|   +-- reference_repos.md         # Annotated reference repos
|   +-- prompts.md                 # Reusable prompt templates
|   +-- prompt_history.md          # Auto-generated session log (do not edit manually)
+-- src/                           # Application source code (monorepo packages)
+-- tests/                         # Test suites
+-- docs/                          # Project documentation
+-- tools/                         # Deterministic Python/shell scripts (WAT framework)
+-- workflows/                     # Markdown SOPs (WAT framework)
+-- .tmp/                          # Temporary/intermediate files (disposable)
+-- AGENTS.md                      # This file — universal agent instructions
+-- CLAUDE.md                      # Claude Code specific instructions
+-- .cursorrules                   # Cursor pointer -> AGENTS.md
+-- .clinerules                    # Cline pointer -> AGENTS.md
+-- .github/copilot-instructions.md  # Copilot pointer -> AGENTS.md
```

---

## WAT Framework

This project uses the **WAT framework** (Workflows, Agents, Tools):

- **Workflows** (`workflows/`): Markdown SOPs defining objectives, inputs, tools to use, expected outputs, edge cases.
- **Agents** (you): Intelligent coordination. Read the workflow, run tools in sequence, handle failures, ask clarifying questions.
- **Tools** (`tools/`): Deterministic Python scripts for execution — API calls, data transformations, file operations.

**Key rules:**
1. Look for existing tools first before building new ones.
2. When errors occur: read the full trace, fix the script, retest, document what you learned in the workflow.
3. Don't create or overwrite workflows without asking.
4. Deliverables go to cloud services (Google Sheets, Slides, etc.), not local files.
5. Everything in `.tmp/` is disposable and regenerable.

---

## Key Reference Documents

- `DMClaw-Product-Architecture.md` — Full 1400-line architecture specification (source of truth)
- `AI First - Folder Breakdown.md` — AI-first folder structure conventions
- `reference_knowledge.md` — List of reference repos
- `.ai-context/architecture.md` — Condensed, actionable architecture summary
- `.ai-context/BRD.md` — Business requirements and user stories

---

## Critical Reminders

1. **Read before you write.** Always read existing code before suggesting modifications.
2. **Brand isolation is sacred.** Never let Brand A's context touch Brand B's processing.
3. **The identity cascade shapes everything.** When building any capability, always consider how Agency Soul / Brand Soul / Campaign Context will affect the output.
4. **OpenClaw is reference, not religion.** We fork the architecture patterns we need. We don't preserve compatibility.
5. **Start simple.** Phase 0 is just "can the stripped Gateway boot with 3 channels?" Don't over-engineer.
