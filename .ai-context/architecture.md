# System Architecture

> Condensed from `DMClaw-Product-Architecture.md` (1400-line source of truth). This file is the actionable reference. For rationale and edge cases, read the full spec.

## System Layers

```
+-------------------------------------------------------------+
| Channel Layer (pluggable adapters)                           |
| WhatsApp - Slack - Email - Telegram - Web UI - Client Portal |
+-------------------------------------------------------------+
| Gateway Core (stable API contract)                           |
| Sessions - Routing - Auth - RBAC - WebSocket - Event Bus     |
+-------------------------------------------------------------+
| Operational Config (agency-customizable, YAML)               |
| Org structure - approval chains - autonomy levels - KPIs     |
+-------------------------------------------------------------+
| Orchestration Engine (THE BRAIN - built new)                 |
| Task decomposition - capability routing - quality gates      |
| Priority queue - context assembly - escalation logic         |
+-------------------------------------------------------------+
| Capability Layer (skills/plugins - extensible)               |
| Bundled: ContentForge, SEO, Ads, Creative, Analytics,        |
| Reporting, Client Comms, Sales Support, Strategy, AEO        |
| + Community (DMClawHub) + Agency-private                     |
+-------------------------------------------------------------+
| Integration Layer (MCP-compatible connectors)                |
| Google Workspace - Ad Platforms - SEO Tools - CRMs - PM      |
+-------------------------------------------------------------+
| Knowledge Infrastructure                                     |
| Brand Vaults - Data Source Vaults - RAG per brand            |
| Document processing - Embedding pipelines                    |
+-------------------------------------------------------------+
| Memory System                                                |
| Campaign history - Decision logs - Performance data          |
| Inter-capability context - Agency learning                   |
+-------------------------------------------------------------+
| Model Routing Layer                                          |
| Multi-LLM selection per task - Cost optimization - Fallbacks |
+-------------------------------------------------------------+
| Foundation                                                   |
| PostgreSQL + pgvector - Redis + BullMQ - File storage        |
| Cron - Logging (Pino) - Monitoring                           |
+-------------------------------------------------------------+
```

## Identity Cascade

Three levels, lower overrides higher:

1. **Agency Soul** (`AGENCY_SOUL.yaml`) — Vision, company-wide quality standards, default SOPs, legal jurisdiction, ethical guidelines. Configured once, inherited by everything.
2. **Brand Soul** (`brands/{slug}/BRAND_SOUL.yaml`) — Per-client: voice guidelines, compliance requirements (pharma/BFSI/real estate), content guardrails, stakeholder map, contract terms, engagement model.
3. **Campaign Context** (`brands/{slug}/campaigns/{slug}/CAMPAIGN.yaml`) — Time-bound: objectives, KPIs, budget, target audience, key messages, content calendar.

**Assembly:** For each task, the orchestrator merges all three levels + capability methodology + task instructions into a single context package. Capabilities receive this package and execute without knowing the cascade internals.

## Orchestration Engine (Built New)

The most critical component. Not forked from OpenClaw.

**Core functions:**

- **Task decomposition:** High-level request -> sequence of capability tasks with dependencies
- **Context assembly:** Merge identity cascade per-task
- **Quality gate enforcement:** Check output against brand-specific thresholds; fail -> feedback loop or human escalation
- **Priority queue:** Deadline urgency, client tier, task dependencies, rate limits, business impact
- **Progress tracking:** Real-time pipeline visibility
- **Escalation logic:** Configurable rules for failures and approaching deadlines

**Two execution paradigms:**

1. **Pipeline** — Sequential phases with quality gates (ContentForge model). Phase must pass gate before next begins.
2. **Conversational** — Chat agent for interactive tasks (strategy, brainstorming). Uses OpenClaw's agent runtime.

## Capability Interface

Every capability (bundled, community, or private) implements:

```typescript
interface Capability {
  id: string;
  name: string;
  version: string;
  category: string;
  executionPattern: "pipeline" | "conversational" | "scheduled" | "hybrid";

  register(orchestrator: Orchestrator): void;
  getInputSchema(): ZodSchema;
  getOutputSchema(): ZodSchema;
  getQualityGates(): QualityGate[];

  execute(task: Task, context: CascadedContext): AsyncIterableIterator<PhaseResult>;
  handleFeedback(feedback: QualityFeedback): AsyncIterableIterator<PhaseResult>;

  getConfigSchema(): ZodSchema;
}
```

## Bundled Capabilities

| Capability    | Purpose                                                   | Execution                 |
| ------------- | --------------------------------------------------------- | ------------------------- |
| ContentForge  | End-to-end content production (8-phase pipeline)          | Pipeline                  |
| SEO           | Technical audits, keyword research, ranking tracking      | Pipeline + scheduled      |
| Ads/PPC       | Campaign analysis, copy generation, performance reporting | Pipeline + scheduled      |
| Creative      | Design briefs, visual concepts, generative AI integration | Pipeline                  |
| Analytics     | Dashboards, trend detection, anomaly alerts, attribution  | Scheduled + on-demand     |
| Reporting     | Client reports, internal reports, KPI dashboards          | Scheduled + on-demand     |
| Client Comms  | Email drafts, status updates, meeting prep                | Conversational + pipeline |
| Sales Support | Proposals, pitch decks, lead research                     | Pipeline + conversational |
| Strategy      | Campaign planning, competitive analysis, advisory         | Conversational            |
| AEO           | AI Engine Optimization (visibility in AI answers)         | Pipeline + scheduled      |

## ContentForge Pipeline (Reference Implementation)

> Full spec: `.ai-context/contentforge-spec.md` (stub — to be expanded before Phase 2)

8 phases: Research -> Fact Check -> Draft -> Domain Validate -> Structure -> SEO Optimize -> Review -> Output

Each phase runs as an XState actor. Phase transitions are events. Quality gates are guard conditions.

Quality gates between each phase:

- Gate 1: Min 5 citable sources, competitor analysis complete
- Gate 2: Zero flagged items, all URLs verified
- Gate 3: Word count within 10%, brand voice >= 80%
- Gate 4: All industry compliance met
- Gate 5: Readability target met, heading hierarchy valid
- Gate 6: Primary keyword density in range, meta description complete
- Gate 7: Overall quality >= brand threshold (default 85/100)

Gate failure -> specific feedback -> route back to appropriate phase -> re-execute with feedback as context. Max 3 retries per gate. After max retries -> human escalation (respecting autonomy dial).

## Integration Layer

MCP (Model Context Protocol) is the primary standard. Every integration implements:

```typescript
interface Integration {
  id: string;
  name: string;
  category: string;
  authType: "oauth" | "api_key" | "webhook";

  connect(credentials: Credentials): Promise<void>;
  disconnect(): Promise<void>;
  listTools(): Tool[];
  invokeTool(name: string, params: object): Promise<ToolResult>;
  subscribe(event: string, handler: EventHandler): void;
}
```

## Multi-Tenancy

- **Agency** = top-level tenant. One installation = one agency.
- **Brands** = sub-tenants. Strict isolation at session, data, context, and output levels.
- **RBAC roles:** Agency Admin | Pod Lead | Specialist | Viewer | Client
- **Security:** AES-256 at rest, TLS 1.3 in transit, per-brand vault encryption, audit logging

## Autonomy Dial

| Level | Name            | AI Does                                       | Human Does                         |
| ----- | --------------- | --------------------------------------------- | ---------------------------------- |
| 0     | Assist Only     | Suggestions, research                         | All decisions and deliverables     |
| 1     | Draft & Review  | Complete drafts                               | Reviews everything                 |
| 2     | Smart Draft     | Drafts; auto-approve routine, queue high-risk | Reviews flagged items only         |
| 3     | Supervised Auto | Executes autonomously                         | Post-hoc monitoring                |
| 4     | Full Auto       | Complete autonomy                             | Sets strategy, checks periodically |

Configurable per-capability, per-client, per-task-type.

## OpenClaw Fork Strategy

**Keep:** Gateway WebSocket (`src/gateway/`), sessions (`src/sessions/`), WhatsApp/Slack/Email/Telegram channels (`src/channels/`), Web UI (`ui/src/`), skills platform (`skills/`), browser control, cron/webhooks, CLI (`src/cli/`), mobile apps (`apps/`), security, Docker
**Strip:** IRC, Nostr, Twitch, Zalo, LINE, Matrix, Feishu, Tlon, Synology Chat, Mattermost, Nextcloud Talk, BlueBubbles, Voice Wake
**Build new:** Orchestration Engine, Identity Cascade, Operational Config, Knowledge Infra, Memory System, Model Router, all bundled capabilities, DMClawHub, Agency Workspace UI, Client Portal

One-way fork. No merge compatibility with upstream.

---

## Locked Tech Decisions

| Component       | Choice                                 | Why                                                                                                                                                                          |
| --------------- | -------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| ORM             | **Drizzle ORM**                        | SQL-like DX, first-class pgvector support (distance functions in query builder), no codegen, ~12% overhead vs raw SQL                                                        |
| State Machine   | **XState v5**                          | Actor model maps to pipelines (each run = actor, phase = event, quality gate = guard). Built-in persistence via `getPersistedSnapshot()`. Visual debugger via Stately Studio |
| LLM Abstraction | **Vercel AI SDK v6**                   | TypeScript-native, streaming-first, unified Anthropic/OpenAI/Google/Ollama providers, OpenTelemetry built-in, token usage metadata                                           |
| Test Framework  | **Vitest**                             | Native ESM/TS (no ts-jest), 5-28x faster than Jest, pnpm workspace support, compatible `vi.mock()` API                                                                       |
| Event Bus       | **Typed EventEmitter + Redis Pub/Sub** | EventEmitter for in-process, Redis Pub/Sub for cross-service. BullMQ QueueEvents (Redis Streams) for job lifecycle with delivery guarantees                                  |
| Logging         | **Pino**                               | Structured JSON, fast, tenant-scoped fields                                                                                                                                  |
| Tracing         | **OpenTelemetry**                      | Vendor-neutral distributed tracing, traces across async BullMQ jobs                                                                                                          |
| Metrics         | **Prometheus**                         | Standard scrape-based format, Grafana-compatible dashboards                                                                                                                  |

**Key implementation notes:**

- **Drizzle + pnpm:** Pin version in `pnpm-workspace.yaml` catalogs. One `packages/database` package owns all schema + migrations.
- **Drizzle + pgvector:** Manually add `CREATE EXTENSION IF NOT EXISTS vector;` in first migration.
- **XState persistence:** Build PostgreSQL storage layer for `pipeline_states` table. XState provides serialization via `getPersistedSnapshot()`, not storage.
- **Vercel AI SDK cost:** Returns raw token counts, not dollars. Maintain pricing table per model for cost dashboard.
- **Redis Pub/Sub is fire-and-forget.** For must-not-lose events (billing, audit), use BullMQ queues or Redis Streams.
- **Ollama via AI SDK:** Use `@ai-sdk/openai` pointed at Ollama-compatible endpoint, or community Ollama provider.

---

## Observability Stack

### Logging

- **Library:** Pino (structured JSON)
- **Required fields on every log line:** `agencyId`, `brandId`, `taskId`, `requestId`, `timestamp`, `level`
- **Levels:** trace | debug | info | warn | error | fatal (via `LOG_LEVEL` env var)
- **Rules:** No `console.log` in production. Log every model routing decision. Log every quality gate result.

### Distributed Tracing

- **Library:** OpenTelemetry SDK (`@opentelemetry/sdk-node`)
- **Scope:** Trace from channel adapter -> gateway -> orchestrator -> capability -> integration
- **Async jobs:** Propagate `traceId` into BullMQ job data so traces span across queue boundaries
- **Export:** OTLP exporter to Jaeger, Grafana Tempo, or similar

### Metrics (Prometheus-compatible)

- `dmclaw_llm_call_duration_seconds` — histogram, labels: provider, model, task_type
- `dmclaw_llm_tokens_total` — counter, labels: provider, model, direction=input|output
- `dmclaw_llm_cost_usd` — counter, labels: provider, model
- `dmclaw_pipeline_phase_duration_seconds` — histogram, labels: capability, phase
- `dmclaw_quality_gate_result` — counter, labels: capability, gate, result=pass|fail
- `dmclaw_queue_depth` — gauge, labels: queue_name
- `dmclaw_active_sessions` — gauge, labels: brand_id
- Scrape endpoint: `/metrics`

### Error Tracking

- Structured errors: `{ code, message, context, stack, agencyId, brandId, taskId }`
- Production alerting via Sentry or equivalent
- Alert threshold: error rate > 1% over 5-minute window

---

## Rate Limiting & Cost Protection

- **API rate limiting:** Redis sliding window counter. Per-tenant. Defaults: 100 req/min (workspace API), 1000 req/min (webhooks).
- **LLM budget caps:** Daily (`LLM_DAILY_BUDGET_USD`) and monthly (`LLM_MONTHLY_BUDGET_USD`) from `.env`. Per-brand soft limits in Brand Soul. Budget exhaustion -> queue tasks + notify admin.
- **Pipeline concurrency:** Max per brand (default: 3), per agency (default: 10). BullMQ concurrency settings.
- **Token budgets per phase:** Configured per capability. Exceeding -> warning log + graceful truncation, not hard failure.

---

## Backup & Recovery

- **PostgreSQL:** WAL archiving for PITR. Daily `pg_dump`. Monthly restore verification.
- **Redis:** RDB + AOF. Cache-first — full loss recoverable from PostgreSQL.
- **Brand Vaults:** Source documents in object storage (S3/MinIO). Embeddings regenerable from originals.
- **Pipeline state:** XState snapshots in PostgreSQL. Interrupted pipelines resume from last completed phase.
- **Configuration:** YAML configs version-controlled in Git. Changes audited.

---

## Webhook Security

- **Signature verification:** Verify against platform signing secrets (Slack, GitHub, Stripe, etc.)
- **Replay protection:** Processed webhook IDs in Redis (TTL: 24h). Reject duplicates.
- **Payload validation:** Zod-validate every payload. Malformed -> 400, not 500.
- **Async processing:** Respond 200 immediately, process via BullMQ. Never block on LLM calls in webhook handlers.

---

## API & Schema Versioning

- **API:** URL-prefix (`/api/v1/`). No breaking changes within a version. Deprecation 2 versions ahead.
- **Database:** Drizzle migrations. Every migration reversible (up + down). Deprecate columns before removing.
- **Prompts:** Versioned templates in `packages/model-router/src/prompts/`. Old versions retained for A/B testing.
- **Events:** Payloads include `version` field. Zod schemas per event version in `packages/events/`.
