# Business Requirements Document

## Phase 0 — Fork & Foundation (Weeks 1-3)

### Objective

Clean fork of OpenClaw. Strip unnecessary components. Establish DMClaw repo and development environment. Verify the stripped gateway boots.

### Detailed Requirements

#### P0-REQ-01: Fork OpenClaw

- Fork OpenClaw at latest stable release into a private DMClaw repository
- Preserve Git history for forked components (for cherry-pick reference)
- Document the exact OpenClaw commit/tag used as the fork point

#### P0-REQ-02: Strip Unused Channels

- Remove channel adapters: IRC, Nostr, Twitch, Zalo, Zalo Personal, LINE, Matrix, Feishu, Tlon, Synology Chat, Mattermost, Nextcloud Talk, BlueBubbles
- Remove associated tests, configs, and documentation for stripped channels
- Retain: WhatsApp (Baileys), Slack (Bolt), Email (Gmail Pub/Sub), Telegram, WebChat

#### P0-REQ-03: Strip Non-Essential Features

- Remove Voice Wake / Talk Mode from core
- Remove Swabble and other experimental features
- Remove personal assistant framing from all documentation and prompts

#### P0-REQ-04: Rebrand

- Rename all "OpenClaw" references to "DMClaw" in source code, configs, documentation, and UI
- Update package names, Docker image names, CLI commands
- Replace branding assets (logos, icons) with DMClaw placeholders
- Update the SOUL/AGENTS templates (`.pi/` directory) — replace personal assistant identity with agency OS identity

#### P0-REQ-05: Verify Gateway Boot

- The stripped Gateway must start successfully with WebSocket server active
- WhatsApp channel adapter connects (or gracefully reports "no credentials configured")
- Slack channel adapter connects (or gracefully reports "no credentials configured")
- WebChat serves the web interface
- Health check endpoint responds at `/health`
- All existing tests for retained components pass

#### P0-REQ-06: Development Environment

- pnpm monorepo builds cleanly
- TypeScript compilation succeeds with strict mode
- Docker Compose starts the full stack (Gateway + PostgreSQL + Redis)
- Development hot-reload works
- CI pipeline runs linting + tests on every push

#### P0-REQ-07: Documentation

- Document what was kept, what was stripped, and why
- Update README.md for DMClaw
- Create initial CHANGELOG.md

### Acceptance Criteria

- [ ] DMClaw repository exists with clean fork
- [ ] `pnpm install && pnpm build` succeeds
- [ ] `docker compose up` starts Gateway + DB + Redis
- [ ] Gateway WebSocket accepts connections
- [ ] `/health` returns 200 OK
- [ ] WebChat loads in browser
- [ ] All retained tests pass
- [ ] No "OpenClaw" references remain in user-facing surfaces

---

## Phase 1 — Identity Cascade & Operational Layer (Weeks 4-8)

### Objective

Build the multi-tenancy model, identity cascade system, and operational configuration layer.

### Detailed Requirements

#### P1-REQ-01: Brand-Scoped Session Model

- Modify Gateway session model: every session belongs to an `agencyId` and optionally a `brandId`
- Session routing respects brand isolation — Brand A's data never leaks into Brand B's context
- Sessions can be created, listed, and destroyed per-brand

#### P1-REQ-02: Agency Soul Configuration

- Define `AGENCY_SOUL.yaml` schema using Zod
- Fields: agency name, vision, quality standards (min thresholds), default SOPs, legal jurisdiction, service offerings, ethical guidelines, default tool preferences
- Load and validate at startup. Fail loudly on invalid config.
- Provide a default/example `AGENCY_SOUL.yaml` template

#### P1-REQ-03: Brand Soul Configuration

- Define `BRAND_SOUL.yaml` schema using Zod
- Fields: brand name, industry vertical, voice guidelines, compliance requirements, content guardrails, stakeholder map, contract terms, engagement model, data source config
- Stored at `brands/{brand-slug}/BRAND_SOUL.yaml`
- Inherits from Agency Soul for unspecified fields

#### P1-REQ-04: Campaign Context Configuration

- Define `CAMPAIGN.yaml` schema using Zod
- Fields: campaign name, objectives, timeline, KPIs, budget allocation, target audience, key messages, content calendar, campaign-specific guardrails
- Stored at `brands/{brand-slug}/campaigns/{campaign-slug}/CAMPAIGN.yaml`
- Inherits from Brand Soul for unspecified fields

#### P1-REQ-05: Context Assembly (Cascade Loader)

- Build the cascade loader that merges Agency Soul + Brand Soul + Campaign Context
- Lower levels override higher levels for the same key
- The assembled context is a single object passed to capabilities
- Assembly is always fresh per-task (never cached across requests)
- Unit tests with multiple brands verifying isolation

#### P1-REQ-06: Operational Configuration Layer

- Org structure definition (flat / hierarchical / matrix) via YAML
- Approval chain definitions per-brand, per-content-type
- Autonomy level settings per-capability, per-brand (levels 0-4)
- KPI hierarchy definitions (company -> pod -> brand -> campaign)
- All validated with Zod at startup

#### P1-REQ-07: RBAC

- Implement role-based access control on the Gateway
- Roles: Agency Admin, Pod Lead, Specialist, Viewer, Client
- Permissions scoped by brand — a Specialist for Brand A cannot access Brand B
- Agency Admin has access to all brands
- Client role sees only their own brand's data

#### P1-REQ-08: Basic Agency Workspace UI

- Next.js 15 app with brand list view
- YAML configuration editors (Agency Soul, Brand Soul, Campaign Context)
- Basic dashboard showing configured brands and their status
- RBAC-aware: users see only brands they have access to

### Acceptance Criteria

- [ ] Multiple brands configurable with different contexts
- [ ] Cascade loader correctly merges Agency + Brand + Campaign
- [ ] Brand isolation verified: Brand A context never appears in Brand B's session
- [ ] RBAC enforced: unauthorized users cannot access restricted brands
- [ ] Workspace UI loads, shows brands, allows YAML config editing
- [ ] Autonomy levels configurable per-brand, per-capability
- [ ] Approval chains configurable per-brand, per-content-type

---

## Phase 2-6 — High-Level Requirements

### Phase 2: Orchestration Engine + ContentForge (Weeks 9-16)

- Build orchestration engine: task decomposition, pipeline execution with quality gates, priority queue, progress tracking, escalation logic
- Port ContentForge as first capability: 8-phase pipeline (Research -> Fact Check -> Draft -> Domain Validate -> Structure -> SEO Optimize -> Review -> Output)
- End-to-end test: message triggers content creation with full brand context, quality gates, and deliverable output
- Pipeline monitoring UI in workspace

### Phase 3: Knowledge Infrastructure & Memory (Weeks 17-22)

- Brand Vault system: document upload, processing, chunking, embedding
- Data Source Vault: trusted source registry per-brand
- Per-brand RAG: vector indexing, retrieval, context injection
- Memory system: campaign memory, decision logs, performance data, inter-capability context
- Model routing layer: multi-LLM selection per task, cost optimization

### Phase 4: Additional Capabilities (Weeks 23-32)

- SEO capability (audit pipeline, keyword research, technical monitoring)
- Ads/PPC capability (campaign analysis, copy generation, performance reporting)
- Analytics capability (dashboard generation, trend detection, automated insights)
- Reporting capability (client reports, internal reports, KPI dashboards)
- Client Comms, Sales Support, Strategy, AEO capabilities

### Phase 5: Mobile, Client Portal & Ecosystem (Weeks 33-40)

- iOS and Android mobile experience (dashboards, quick approvals, notifications)
- Client portal (white-label, per-brand, approval workflows, progress views)
- DMClawHub (skill registry, community publishing, discovery, installation)
- Skill development SDK and documentation

### Phase 6: Enterprise & Scale (Weeks 41+)

- SSO integration (SAML, OIDC)
- Advanced RBAC (custom roles, attribute-based access)
- On-premise deployment toolkit
- Multi-region data residency
- SLA monitoring and alerting
- White-label customization
