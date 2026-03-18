# Master Test Scenarios

> This file grows as the project progresses. Each phase adds its test scenarios.

## Phase 0 — Fork & Foundation

### Gateway Boot

- [ ] TC-P0-01: Gateway starts and WebSocket server accepts connections
- [ ] TC-P0-02: Health check endpoint returns 200 OK with component status
- [ ] TC-P0-03: WhatsApp adapter initializes (reports "no credentials" gracefully if unconfigured)
- [ ] TC-P0-04: Slack adapter initializes (reports "no credentials" gracefully if unconfigured)
- [ ] TC-P0-05: WebChat serves the web interface on configured port
- [ ] TC-P0-06: Telegram adapter initializes (reports "no credentials" gracefully if unconfigured)

### Build & Deploy

- [ ] TC-P0-07: `pnpm install` resolves all dependencies without errors
- [ ] TC-P0-08: `pnpm build` compiles all TypeScript without errors (strict mode)
- [ ] TC-P0-09: `docker compose up` starts Gateway + PostgreSQL + Redis
- [ ] TC-P0-10: All retained tests from OpenClaw pass after stripping

### Rebranding

- [ ] TC-P0-11: No "OpenClaw" references in user-facing UI (WebChat, CLI output)
- [ ] TC-P0-12: No "OpenClaw" references in package.json names or Docker image names
- [ ] TC-P0-13: CLI responds to `dmclaw` command (not `openclaw`)

### Stripping Verification

- [ ] TC-P0-14: Stripped channel directories do not exist in codebase
- [ ] TC-P0-15: Voice Wake / Talk Mode code removed
- [ ] TC-P0-16: No imports referencing stripped channels in remaining code

---

## Phase 1 — Identity Cascade & Operational Layer

### Identity Cascade

- [ ] TC-P1-01: Agency Soul YAML loads and validates against Zod schema
- [ ] TC-P1-02: Invalid Agency Soul YAML fails validation with descriptive error
- [ ] TC-P1-03: Brand Soul YAML loads and inherits from Agency Soul defaults
- [ ] TC-P1-04: Brand Soul overrides Agency Soul for same-key fields
- [ ] TC-P1-05: Campaign Context loads and inherits from Brand Soul
- [ ] TC-P1-06: Campaign Context overrides Brand Soul for same-key fields
- [ ] TC-P1-07: Cascade assembly produces correct merged context for a 3-level cascade
- [ ] TC-P1-08: Cascade assembly is idempotent — same input produces same output
- [ ] TC-P1-09: Two different brands produce different assembled contexts from same Agency Soul

### Brand Isolation

- [ ] TC-P1-10: Brand A's session cannot access Brand B's data
- [ ] TC-P1-11: Database queries are always scoped by brandId
- [ ] TC-P1-12: Cascade assembly for Brand A never includes Brand B's Brand Soul
- [ ] TC-P1-13: API endpoints return 403 when accessing unauthorized brand data

### RBAC

- [ ] TC-P1-14: Agency Admin can access all brands
- [ ] TC-P1-15: Pod Lead can only access assigned brands
- [ ] TC-P1-16: Specialist can only access assigned brands
- [ ] TC-P1-17: Viewer can read but not modify brand data
- [ ] TC-P1-18: Client can only see their own brand
- [ ] TC-P1-19: Unauthenticated requests are rejected

### Operational Configuration

- [ ] TC-P1-20: Autonomy levels configurable per-capability, per-brand
- [ ] TC-P1-21: Approval chains load and validate per-brand
- [ ] TC-P1-22: KPI hierarchy loads with proper rollup (campaign -> brand -> pod -> company)
- [ ] TC-P1-23: Org structure (flat/hierarchical/matrix) loads from YAML

### Workspace UI

- [ ] TC-P1-24: Brand list displays all brands the logged-in user can access
- [ ] TC-P1-25: Brand configuration editor loads and saves YAML
- [ ] TC-P1-26: RBAC-restricted brands are not visible to unauthorized users
