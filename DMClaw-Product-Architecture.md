# DMClaw — Product Architecture Specification

**Version:** 1.0
**Date:** March 17, 2026
**Author:** Indranil "Neel" Banerjee
**Status:** Foundational architecture — pre-implementation
**Classification:** Public design document in an MIT-licensed repository

> This document describes proposed architecture. Except where the repository explicitly says otherwise, the marketing-specific layers are not implemented as a production-ready system. See [FORK_NOTES.md](FORK_NOTES.md) for the inherited-versus-build-new boundary.

---

## Table of Contents

1. Executive Summary
2. Product Vision & Philosophy
3. The Compression Model
4. Agency Reality Model — How Agencies Actually Work
5. Deployment Spectrum — Solo Founders to Enterprise Agencies
6. Identity Cascade Architecture
7. System Architecture Overview
8. Layer-by-Layer Architecture
9. Capability Model — Skills & Plugins
10. The Autonomy Dial
11. Extensibility Architecture
12. Integration Architecture
13. Knowledge Infrastructure
14. Memory System
15. Mobile Architecture
16. Multi-Tenancy & Security
17. OpenClaw Fork Strategy
18. Data Model
19. Build Phases & Roadmap
20. Business Model
21. Technical Decisions & Stack
22. Success Metrics
23. Risks & Mitigations
24. Appendix: ContentForge as Reference Capability

---

## 1. Executive Summary

DMClaw is a **vertical AI operating system for digital marketing** — forked from OpenClaw's proven open-source infrastructure, specialized for agency operations, and extensible at every layer.

OpenClaw is the general-purpose personal AI assistant OS (310k+ stars, MIT licensed, 18,000+ commits). DMClaw is what OpenClaw is for personal AI, but purpose-built for running a digital marketing agency or accelerating an existing one.

DMClaw serves two markets simultaneously:

- **Small teams / solo founders (1-5 people):** DMClaw IS the agency. It replaces the entire organizational machinery — pods, departments, coordination overhead, HR, project management — with intelligent AI capabilities that produce the same output as a 50-200 person agency.

- **Large existing agencies (20-500+ people):** DMClaw is the acceleration layer. The existing human teams, hierarchy, and processes remain intact. DMClaw makes every layer faster — automating the 80% grunt work so humans focus on the 20% that requires judgment, creativity, and relationships. The agency becomes 3-5x more productive with the same headcount, or maintains output with significantly fewer people.

The core architectural principle: DMClaw deeply understands how agencies work — the matrix organization, the pod-department intersections, cascading KPIs, multi-stakeholder approval chains, client-side complexity, sales pipelines, cross-functional dependencies — but instead of mimicking this organizational structure with AI equivalents, it **compresses** all that knowledge into intelligent orchestration that delivers the same outcomes without the human overhead.

Every layer of the system is pluggable, customizable, and extensible. Agencies can add custom capabilities (skills/plugins), define their own operational structure, integrate with their existing tool stack, connect new communication channels, and contribute to a community ecosystem. DMClaw is not an app with features — it is an OS with an ecosystem.

---

## 2. Product Vision & Philosophy

### 2.1 Vision Statement

DMClaw enables anyone — from a solo founder with a laptop to a 500-person agency — to operate a world-class digital marketing operation powered by AI. It is the operating system that makes the question "how many people do you have?" irrelevant, because the answer is "enough."

### 2.2 Core Philosophy

**Not mimicking — replacing.** The traditional agency organizational structure (C-suite → VPs → pod leads → department heads → PMs → specialists → interns) exists because of human limitations: humans need managers for accountability, departments for specialization, PMs for coordination, HR for talent management. AI agents have none of these limitations. They don't need motivation. They don't forget SOPs. They can simultaneously excel at SEO, content, and ads. They don't take leave or underperform on Friday evenings. DMClaw doesn't build an AI org chart — it internalizes the organizational knowledge and delivers outcomes directly.

**Capabilities, not departments.** Traditional agencies have an "SEO department" because humans specialize. DMClaw has an "SEO capability" that any workflow can invoke. The distinction matters: a department has headcount, a manager, office politics, and capacity constraints. A capability is a function call with context.

**The autonomy dial, not a fixed mode.** The same DMClaw installation can run in full-autopilot mode (solo founder) or careful-draft-for-review mode (enterprise agency with compliance requirements). This isn't two products — it's one configurable parameter: how much autonomy does the AI have, per capability, per client, per task type?

**OS, not app.** An app has features you use or don't. An OS has a kernel that everything else builds on. DMClaw's job as an OS is to provide stable APIs, pluggable interfaces, and an ecosystem where agencies, developers, and the community build the capabilities that matter to them. The bundled capabilities (ContentForge, SEO, Ads, etc.) are the "system apps" — they ship with the OS and demonstrate what's possible. The real value compounds as the ecosystem grows.

**Context is everything.** The same AI capability produces radically different output depending on context: a pharma client requires PubMed citations, DCGI compliance, conservative voice, medical-legal review gates. A real estate client needs aggressive CTAs, RERA disclaimers, locality keywords, and fast turnaround. The same ContentForge pipeline, the same orchestrator, the same AI models — but the identity cascade (agency soul → brand soul → campaign context) shapes every decision. Context is the product's moat.

### 2.3 What DMClaw Is NOT

- **Not a project management tool.** It doesn't replace Asana, Monday, or Jira — it integrates with them. It manages AI-driven work internally and syncs with human-managed work externally.
- **Not a content generation app.** Apps like Jasper or Copy.ai generate text. DMClaw orchestrates entire marketing operations — content is one capability among many.
- **Not a chatbot.** It's not a "talk to your marketing AI" interface. It's an operating system that runs marketing workflows, manages client contexts, coordinates capabilities, and produces professional deliverables.
- **Not a SaaS dashboard.** While it has a web UI, the core experience is work being done autonomously in the background, with humans intervening only when needed.

---

## 3. The Compression Model

### 3.1 What Gets Compressed

A traditional 200-person digital marketing agency has the following organizational machinery:

**Leadership Layer (5-10 people):** CEO/Founders, COO, VP Delivery, VP Sales, Head of Strategy, CFO/Finance Head, HR Head. They set vision, define company KPIs, establish policies, make strategic decisions about which verticals to pursue, which clients to retain or sunset, and where to invest.

**Middle Management (15-30 people):** Pod leads / Senior PMs managing client relationships. Department heads enforcing craft quality. Operations managers coordinating across pods and departments. Account directors handling key client escalations.

**Execution Layer (100-150 people):** SEO specialists, content writers, copywriters, PPC managers, social media managers, creative designers, video editors, web developers, data analysts. Organized into departments that serve all pods.

**Support Functions (20-40 people):** HR (hiring, onboarding, performance management, talent development), Finance (invoicing, P&L, budgets, collections), Sales (BDMs, pre-sales, pipeline management), Customer Success (retention, upselling, health monitoring), Administration.

**Coordination Overhead (consumes 30-40% of everyone's time):** Meetings, status updates, handoff documentation, approval chains, review cycles, email threads, Slack messages about Slack messages. This is the tax that organizational complexity imposes.

### 3.2 How DMClaw Compresses It

| Traditional Agency Role       | DMClaw Equivalent                                                            | Who Does It                        |
| ----------------------------- | ---------------------------------------------------------------------------- | ---------------------------------- |
| CEO/Founder vision & strategy | Agency Soul configuration + Strategy capability                              | Human (1 person)                   |
| VP Delivery oversight         | Orchestrator + quality gates + dashboards                                    | AI (automated)                     |
| VP Sales pipeline management  | Sales capability + CRM integrations                                          | AI + Human (for relationships)     |
| Pod leads / Account managers  | Brand context + client SOP configs + orchestrator routing                    | AI (automated)                     |
| Department heads (quality)    | Capability-level quality gates + methodology configs                         | AI (automated, human-configurable) |
| Senior PMs (coordination)     | Orchestrator task dispatching + progress tracking                            | AI (automated)                     |
| Junior PMs, Asst PMs          | Eliminated — coordination overhead doesn't exist when AI coordinates         | N/A                                |
| SEO specialists               | SEO capability (audits, research, technical, tracking)                       | AI (human reviews strategy)        |
| Content writers               | Content capability / ContentForge (research → draft → review → optimize)     | AI (human approves final)          |
| PPC managers                  | Ads capability (campaign setup, optimization, reporting)                     | AI (human sets budgets/strategy)   |
| Creative designers            | Creative capability (using generative AI + design systems)                   | AI (human art-directs)             |
| Data analysts                 | Analytics capability (automated dashboards, insights, reports)               | AI (automated)                     |
| HR team                       | Eliminated — AI capabilities don't need hiring, reviews, or leave management | N/A                                |
| Finance team                  | Reduced to 1 human + AI (invoicing, P&L tracking, budget monitoring)         | AI + Human (1 person)              |
| Customer Success              | Client comms capability + health scoring                                     | AI + Human (for key relationships) |
| Interns, support staff        | Eliminated — no grunt work to delegate                                       | N/A                                |

**Net result:** A solo founder + DMClaw matches the _output_ of a 50-person agency. A 5-person team + DMClaw matches a 200-person agency. A 200-person agency + DMClaw operates at 500-person capacity.

### 3.3 What Cannot Be Compressed

Some functions remain human because they require judgment, trust, or legal personhood:

- **Vision and strategic direction** — defining what the agency stands for, which markets to serve, what quality means. This is the founder's irreplaceable contribution.
- **Client relationships** — signing contracts, building trust in meetings, handling emotional escalations, reading body language in a pitch. Humans buy from humans.
- **High-stakes judgment calls** — "Should we fire this client?", "Is this campaign too risky?", "Do we pivot our positioning?" These require wisdom, not computation.
- **Legal accountability** — someone must sign the contract, own the compliance, be liable. AI can prepare, draft, and check — but a human signs.
- **Creative direction** — AI generates, but a human decides whether it _feels_ right. The soul of brand work is human sensibility.

---

## 4. Agency Reality Model — How Agencies Actually Work

This section documents the organizational reality that DMClaw's intelligence is built from. The system doesn't replicate this structure — it absorbs this knowledge to deliver equivalent outcomes.

### 4.1 The Matrix Organization

A digital marketing agency operates as a **matrix organization** with two simultaneous axes:

**Vertical Axis — Pods (Client-Facing):** Pods are teams organized around client relationships. A pod is led by a Senior PM or Team Lead and handles 3-5 client accounts. The pod owns the client relationship, the contract, the SLAs, the deliverable schedule. Pod members know the client's preferences, their internal stakeholders, their approval quirks. Pods own the _what_ and _when_ — what gets delivered and by when.

**Horizontal Axis — Departments (Functional Specialization):** Departments are teams organized around craft expertise. The SEO department, the Content/Copy department, the Ads/PPC department, the Creative/Design department, the Development department, the Video department, the Strategy department. Each department has its own head, its own team hierarchy, its own quality standards, its own KPIs, and its own methodology. Departments own the _how_ — how work gets done to professional standards.

**The Intersection:** Work happens at the intersection of pods and departments. When Pod A's pharma client needs an SEO audit, the request goes laterally from the pod to the SEO department. The SEO specialist assigned to this task has **dual accountability** — to the SEO department head for craft quality and methodology adherence, and to the Pod A lead for meeting the client's specific requirements and timeline.

This matrix creates organizational complexity but also quality: the department ensures professional standards are maintained across all clients, while the pod ensures client-specific needs are met.

### 4.2 The Leadership Layer

At the top, the leadership layer sets the agency's direction:

- **Founders / C-Suite:** Define the agency's vision, positioning, and long-term strategy. Set company-wide KPIs (revenue targets, profitability margins, client retention rates, growth targets). Establish policies around compliance, quality standards, pricing models, and acceptable clients.
- **L1 Leaders (VPs / Directors):** Translate vision into operational reality. The VP of Delivery ensures all client work ships on time and at quality. The VP of Sales owns the pipeline and new business acquisition. These leaders have their own KPIs that roll up to company KPIs.
- **Operations Head:** Oversees the daily functioning of both axes — ensures pods and departments coordinate effectively, resolves resource conflicts, manages cross-functional dependencies.

### 4.3 Pod Structure in Detail

Each pod is a mini-economy within the agency:

- **Team composition:** Senior PM → PM → Assistant PM → Interns/Trainees. Larger pods may have multiple PMs each handling specific clients.
- **Pod KPIs:** Client satisfaction scores, delivery timeline adherence, utilization rate, revenue per client, upsell/cross-sell conversion.
- **Client management:** Each client within a pod has:
  - A **contract** defining the engagement model (retainer, project-based, or performance-based), deliverable types, frequency commitments, budget caps, and performance clauses.
  - A **strategy document** mapping what the agency is executing — which channels, which campaigns, which KPIs are being targeted.
  - **SOPs specific to that client** — the pharma client has medical-legal review requirements, the BFSI client has compliance sign-off workflows, the real estate client needs RERA disclaimers on everything.
  - An **approval chain** that may involve the client's own internal teams — their marketing manager, brand manager, legal team, sometimes their C-suite.

### 4.4 Department Structure in Detail

Each department operates as a center of excellence:

- **Department head:** Sets methodology standards, maintains quality benchmarks, mentors team members, ensures consistency across all client work.
- **Team hierarchy:** Department Head → Senior Specialists → Specialists → Junior Staff. The seniority determines which clients/tasks they handle — pharma SEO goes to the senior specialist, routine blog SEO goes to the junior.
- **Department KPIs:** Independent of any single client. The SEO department tracks overall organic traffic growth across all clients, technical SEO health scores, ranking improvements, audit turnaround time. The Content department tracks content quality scores, revision rates, production velocity.
- **Cross-pod service:** The department receives requests from ALL pods. When Pod A and Pod B both need SEO work in the same week, the department head prioritizes based on deadline urgency, client tier, and capacity. This creates a natural queue and priority system.
- **Strategy department:** Often advisory rather than execution-oriented. Pod leaders and other departments consult Strategy for campaign planning, competitive positioning, and high-level direction. Strategy may not have its own delivery KPIs but is measured on the quality of strategic input and the resulting campaign performance.

### 4.5 Cross-Cutting Functions

**Sales:** A completely separate motion from delivery. Sales heads, Business Development Managers (BDMs), and pre-sales teams manage the pipeline — prospecting, proposals, pitches, negotiations, closing. Their KPIs are pipeline value, conversion rates, average deal size, and new revenue. Sales interacts with delivery at two points: (a) pre-sales, where delivery expertise helps build credible proposals, and (b) handoff, where a closed deal transitions to a delivery pod with contract terms, client expectations, and initial strategy from the proposal.

**Customer Success:** Sits between sales and delivery. Owns client retention, upselling opportunities, health monitoring, and relationship management. CS is the early warning system — when a client is unhappy, CS flags it before the client churns. CS data feeds back into both delivery quality improvements and sales expansion opportunities.

**HR / Talent Management:** Hiring, onboarding, performance reviews, skill development, team allocation, leave management, internal training programs. HR affects capacity planning directly — when a pod needs a specialist for a new pharma client, HR sources that talent. When someone underperforms, there's a review process. This function is largely eliminated in the DMClaw model since AI capabilities don't need HR.

**Finance:** Revenue tracking per client, profitability analysis per pod and per department, invoicing, payment follow-ups, budget allocation, vendor payments (media budgets, tool subscriptions). The leadership layer uses finance data to make strategic decisions about which verticals to invest in, which clients to retain or sunset, and where to hire.

### 4.6 Multi-Directional Accountability

Accountability in an agency is NOT a simple reporting tree. A junior PM on a pharma account is simultaneously accountable to:

- Their **pod lead** for delivery timelines and client satisfaction
- The **client's brand manager** for content accuracy and brand voice adherence
- The agency's **compliance officer** for regulatory adherence
- The **VP of Delivery** for overall quality metrics
- Their **department head** (if they also do specialist work) for craft quality

This creates a web of accountability, not a hierarchy. DMClaw must internalize these accountability patterns and enforce them through quality gates, approval workflows, and context-aware routing — without needing the human intermediaries who traditionally enforce them.

### 4.7 Client-Side Complexity

Clients are not passive recipients of agency work. Many brands have:

- **Their own marketing teams** who work alongside the agency. The agency may handle execution while the client's in-house team handles strategy, or vice versa.
- **Internal approval hierarchies** — content might need sign-off from the marketing manager, then the brand manager, then the medical affairs team (for pharma), then sometimes the client's C-suite.
- **Varying decision-making styles** — some clients are a single founder who approves everything on WhatsApp at midnight. Others are a 20-person marketing department with monthly review committees.
- **Their own brand guidelines, style guides, terminology databases, and restricted word lists** that the agency must adhere to.

DMClaw must model this per-client complexity configurably — supporting the full spectrum from "founder approves on WhatsApp" to "5-stage committee review with documented sign-off at each gate."

### 4.8 Scale Variations

Not all agencies look the same:

- **Solo consultant (1 person):** Does everything — sales, strategy, execution, client management. No pods, no departments. DMClaw in this context IS the agency.
- **Small agency (5-15 people):** Flatter structure. The founder is the VP of everything. Pods may not be formalized — everyone works on everything. Departments are implicit (the same person does SEO and content).
- **Mid-size agency (20-80 people):** Formal pods emerge. Some departmental specialization. Clear team hierarchies. This is where the matrix starts forming.
- **Large agency (100-500+ people):** Full matrix organization. Multiple pods per vertical. Large departments with deep specialization. Formal approval chains, compliance teams, dedicated HR and finance functions.

DMClaw must work for ALL of these — configurable from "zero structure" to "full enterprise hierarchy." The operational configuration layer allows each agency to model their reality, whatever that reality looks like.

---

## 5. Deployment Spectrum

### 5.1 Full Agency Mode (Solo Founders / Small Teams, 1-5 Humans)

In this mode, DMClaw IS the agency. The human(s) provide vision, sign clients, build relationships, and make judgment calls. Everything else — content production, SEO audits, ad campaign management, reporting, client communications, analytics, invoicing prompts — is handled by DMClaw.

**How it works:**

- The founder configures the Agency Soul (vision, standards, pricing model, service offerings).
- When a new client is signed, the founder creates a Brand Context — uploading brand guidelines, contract terms, SOPs, compliance requirements, and defining the approval workflow (which may be as simple as "notify me on WhatsApp when something is ready to publish").
- The founder inputs campaign briefs or strategy directions. DMClaw's orchestrator decomposes these into capability tasks, executes them through the pipeline (with quality gates at each stage), and produces deliverables.
- The founder reviews, approves, and the deliverables go out to the client.
- DMClaw handles ongoing activities (scheduled posts, recurring reports, SEO monitoring, ad optimization) autonomously, flagging issues that need human attention.

**The value proposition:** A solo founder managing 10+ clients across pharma, BFSI, and real estate — each with different SOPs, different compliance requirements, different content cadences — with consistent quality, on-time delivery, and professional reporting. The client never knows (or needs to know) that the "agency" is one person + AI.

### 5.2 Augmentation Mode (Existing Agencies, 20-500+ People)

In this mode, DMClaw is the acceleration layer. The agency's existing human structure — pods, departments, hierarchies — remains intact. DMClaw makes each layer faster.

**How it works:**

- The agency configures DMClaw to match their existing organizational structure — defining pods, departments, roles, approval chains, and client contexts.
- DMClaw capabilities are deployed selectively — maybe Content and Analytics first, with SEO and Ads added later.
- The autonomy dial is set conservatively: AI generates drafts, human specialists refine. AI produces analytics, human analysts add insights. AI creates ad variations, human PPC managers select and deploy.
- Integration with existing tools: DMClaw syncs with Asana/Monday for task tracking, pushes reports to Google Workspace, connects to ad platforms for data ingestion.
- Over time, as trust builds, the autonomy dial can be turned up: some capabilities go to full autopilot, others remain human-reviewed.

**The value proposition for large agencies:**

- **Speed:** What took a 5-person content team 2 weeks for a pharma client now takes 2 days of AI work + 1 day of human review. Promise clients faster turnaround, win more pitches on speed.
- **Margin:** Same retainer revenue, significantly less human time per deliverable. An agency running at 15% margin could be at 35-40% with the same client base.
- **Quality consistency:** Human output varies — Monday morning vs. Friday evening, senior hire vs. intern. DMClaw's quality gates are identical at midnight and noon. Delivery quality becomes predictable and measurable.
- **Scalability:** Take on 2x the clients without hiring proportionally. Each human team member, backed by DMClaw, operates at 3-5x capacity.

### 5.3 Gradual Adoption Path for Large Agencies

No 200-person agency deploys an AI OS across every department overnight. The adoption path is:

1. **Pilot (Month 1-2):** Deploy one capability (typically Content or Analytics) for one vertical or one pod. Prove ROI with measurable metrics — delivery speed, cost per deliverable, quality scores.
2. **Expand within vertical (Month 3-4):** Add more capabilities for the same pod/vertical. Content + SEO + Reporting for the pharma pod.
3. **Cross-pod expansion (Month 5-8):** Roll out proven capabilities to other pods. The BFSI pod gets the same Content + SEO + Reporting stack.
4. **Department-wide adoption (Month 9-12):** Entire departments adopt DMClaw as their standard workflow. The content department uses ContentForge for all first drafts across all clients.
5. **Full deployment (Month 12+):** DMClaw is the agency's operating layer. All capabilities active, all pods connected, all clients contextualized. Human teams focus on strategy, relationships, and creative direction.

---

## 6. Identity Cascade Architecture

The identity cascade is DMClaw's core differentiator. It ensures that the same AI capability produces contextually appropriate output for any client, any industry, any campaign — automatically.

### 6.1 Cascade Levels

**Level 1 — Agency Soul (system-wide)**

The top-level context that makes this agency's DMClaw instance unique. Configured once, inherited by everything.

Contents:

- Agency vision, positioning statement, and brand personality
- Company-wide quality standards and minimum thresholds
- Default SOPs for common workflows
- Legal jurisdiction and compliance framework (e.g., Indian advertising regulations, GST compliance)
- Service offerings and pricing models
- Team structure definition (for augmentation mode — who approves what)
- Default tool preferences and integration configurations
- Financial targets and profitability thresholds
- Ethical guidelines and content policies (e.g., "we don't make unsubstantiated health claims")

Stored as: `AGENCY_SOUL.yaml` + supporting documents in the agency workspace.

**Level 2 — Brand Soul (per-client)**

The client-specific context that shapes every piece of work for that brand.

Contents:

- Brand name, industry vertical, and market positioning
- Brand voice guidelines (tone, style, vocabulary, do's and don'ts)
- Compliance requirements specific to this client's industry
  - Pharma: DCGI guidelines, medical-legal review requirements, mandatory citations from peer-reviewed sources
  - BFSI: SEBI/RBI advertising guidelines, disclaimer requirements, risk disclosure rules
  - Real Estate: RERA compliance, mandatory project registration display, advertising standards
- Content guardrails (restricted words, mandatory disclaimers, competitor mention policies)
- Client-side stakeholder map (who approves what, what's the escalation path)
- Contract terms (deliverable types, frequencies, SLAs, budget caps, performance clauses)
- Engagement model (retainer, project-based, performance-based)
- Data Source Vault (trusted sources for this brand — specific journals, databases, industry bodies)
- Brand Knowledge Vault (uploaded brand guidelines, past approved content, style guides, terminology databases)
- Historical context (past campaigns, what worked, what didn't, lessons learned)

Stored as: `brands/{brand-slug}/BRAND_SOUL.yaml` + supporting documents in the brand workspace.

**Level 3 — Campaign Context (per-campaign, temporal)**

The time-bound context for specific initiatives within a brand.

Contents:

- Campaign name, objectives, and timeline
- Target KPIs and success metrics
- Budget allocation across capabilities (content budget, ad spend, etc.)
- Target audience definition for this campaign
- Key messages and talking points
- Competitive context (what competitors are doing in this space right now)
- Content calendar and deliverable schedule
- Campaign-specific guardrails (e.g., "for this launch, don't mention competitor X")

Stored as: `brands/{brand-slug}/campaigns/{campaign-slug}/CAMPAIGN.yaml`

### 6.2 How the Cascade Works

When any capability executes a task, it receives the full cascade as context:

```
Agency SOPs (universal)
  + Brand voice & compliance (client-specific)
    + Campaign objectives (time-bound)
      + Capability methodology (how this craft is done)
        + Task-specific instructions (what to produce right now)
```

Example: The Content capability (ContentForge) is asked to write a blog article for Brand X's Q2 product launch campaign.

The ContentForge pipeline receives:

- **Agency Soul:** Quality threshold is 85/100 minimum. All content must be original. Indian English spelling standards. Citations required for factual claims.
- **Brand Soul (Brand X):** Pharma vertical. Conservative, authoritative tone. PubMed and WHO citations mandatory. No superlatives ("best", "most effective"). DCGI compliance required. Medical-legal review gate active. Specific terminology database loaded.
- **Campaign Context (Q2 Launch):** Focus on efficacy data from Phase 3 trials. Target audience: healthcare professionals. Key message: "First-in-class mechanism of action." Avoid mentioning competitor drug Y by name.
- **Capability methodology:** 8-phase pipeline — Research → Fact Check → Draft → Domain Validate → Structure → SEO Optimize → Review → Output.
- **Task specifics:** 2000-word blog article on "Understanding [Drug Name]'s Mechanism of Action for HCPs."

The same ContentForge pipeline, on the same day, writing for a real estate client:

- **Agency Soul:** Same quality thresholds, same citation requirements, same spelling standards.
- **Brand Soul (Brand Z):** Real estate vertical. Aggressive, aspirational tone. RERA registration number must appear on all content. Locality keywords are mandatory. Use Hindi-English code-mixing for certain markets.
- **Campaign Context (Mumbai Launch):** Focus on proximity to metro line. Target audience: first-time homebuyers, 28-35 age group. Key message: "Your dream home, 10 minutes from [Station]."
- **Task specifics:** 800-word landing page copy with 3 CTAs.

Radically different output. Same pipeline. The cascade is the mechanism.

### 6.3 Cascade Inheritance & Override Rules

- **Lower levels override higher levels** for the same parameter. If the Agency Soul says "formal tone" but Brand X's Brand Soul says "conversational tone," the brand-level setting wins for Brand X's work.
- **Higher levels provide defaults** that apply when lower levels don't specify. If a Brand Soul doesn't define citation requirements, the Agency Soul's defaults apply.
- **Campaign Context can temporarily override Brand Soul** for specific initiatives. A pharma brand that's usually conservative might run an awareness campaign with a more casual tone — the campaign context captures this exception.
- **Capability methodology is independent of the cascade** — it defines HOW the craft is executed (the pipeline, the quality gates, the evaluation criteria), not WHAT is produced. The cascade shapes the output; the methodology shapes the process.

---

## 7. System Architecture Overview

### 7.1 Architectural Layers

DMClaw is organized as a stack of pluggable layers, each with clear responsibilities and stable APIs:

```
┌─────────────────────────────────────────────────────┐
│  Channel Layer (pluggable adapters)                  │
│  WhatsApp · Slack · Email · Telegram · Web UI        │
│  + client portals + mobile apps + custom channels    │
├─────────────────────────────────────────────────────┤
│  Gateway Core (stable API contract)                  │
│  Sessions · Routing · Auth · RBAC · WebSocket        │
├─────────────────────────────────────────────────────┤
│  Operational Layer (agency-customizable)              │
│  Org structure · approval chains · autonomy levels   │
│  KPI definitions · role configs · workflow rules      │
├─────────────────────────────────────────────────────┤
│  Orchestration Engine (the brain)                    │
│  Task decomposition · capability routing ·            │
│  quality gate enforcement · priority queue ·          │
│  context assembly (identity cascade) ·                │
│  progress tracking · escalation logic                 │
├─────────────────────────────────────────────────────┤
│  Capability Layer (skills/plugins — extensible)       │
│  Bundled: ContentForge · SEO · Ads · Creative ·      │
│  Analytics · Reporting · Client Comms · Sales Support │
│  + Community skills (DMClawHub) + Agency-private      │
├─────────────────────────────────────────────────────┤
│  Integration Layer (pluggable connectors)             │
│  Ahrefs · SEMrush · Google Ads · Meta Ads ·          │
│  Asana · Monday · Google Workspace · Razorpay ·      │
│  + any service via MCP protocol + custom connectors   │
├─────────────────────────────────────────────────────┤
│  Knowledge Infrastructure                            │
│  Brand Vaults · Data Source Vaults · RAG per brand ·  │
│  Document processing · Embedding pipelines            │
├─────────────────────────────────────────────────────┤
│  Memory System                                       │
│  Cross-capability shared state · Campaign history ·   │
│  Decision logs · Performance data · Learning loops    │
├─────────────────────────────────────────────────────┤
│  Model Routing Layer                                 │
│  Multi-LLM intelligent selection per task ·           │
│  Claude · GPT · Gemini · LLaMA · custom models ·     │
│  Cost optimization · fallback chains                  │
├─────────────────────────────────────────────────────┤
│  Foundation                                          │
│  Database · File storage · Vector store ·             │
│  Queue system · Cron · Logging · Monitoring           │
└─────────────────────────────────────────────────────┘
```

### 7.2 Design Principles

- **Stable core, pluggable periphery:** The Gateway Core and Orchestration Engine are the stable spine. Everything above (channels) and below (integrations, models) plugs in through defined interfaces.
- **Configuration over code:** Agencies customize their operational layer through configuration files (YAML/JSON), not by modifying source code. Operational structure, approval chains, autonomy levels, KPI definitions — all configurable.
- **Capability-agnostic orchestration:** The orchestrator doesn't know what ContentForge or SEO or Ads actually do. It knows they're capabilities with defined input/output contracts, quality gates, and execution patterns. New capabilities plug in without modifying the orchestrator.
- **Context assembly is automatic:** When a task executes, the orchestrator automatically assembles the full identity cascade (Agency Soul + Brand Soul + Campaign Context + Capability Config + Task Instructions) and injects it as context. Capabilities don't need to know about the cascade — they just receive their context and execute.
- **Event-driven architecture:** Components communicate through events. When ContentForge completes a draft, it emits an event. The orchestrator catches it and routes to the next phase. When a quality gate fails, an event triggers a feedback loop or human escalation. This decouples components and enables extensibility.

---

## 8. Layer-by-Layer Architecture

### 8.1 Channel Layer

**Purpose:** Connect DMClaw to the communication surfaces where humans interact — both agency teams and clients.

**Forked from OpenClaw:** OpenClaw's channel adapter pattern, which abstracts each messaging platform into a standard interface (receive message, send message, handle media, manage sessions). We keep the adapter architecture and cherry-pick specific channel implementations.

**Bundled Channels:**

- **WhatsApp** (via Baileys) — Primary for Indian agency operations. Client communications, quick approvals, status notifications. Critical for the "approve on WhatsApp at midnight" workflow that many Indian agency clients use.
- **Slack** (via Bolt) — Internal team communications, capability notifications, dashboard integrations. Primary for augmentation-mode agencies where internal teams coordinate through Slack.
- **Email / Gmail** (via Gmail Pub/Sub) — Client communications, deliverable delivery, formal notifications. Inbound email triggers (client feedback, revision requests) automatically route to the right capability.
- **Telegram** — Alternative to WhatsApp for certain markets and client preferences.
- **Web UI / WebChat** — The primary workspace interface. Dashboard, pipeline views, content editor, analytics. Served directly from the Gateway.

**Extensible:**

- **Client Portals** — Custom-built white-label interfaces where clients see campaign progress, approve deliverables, and provide feedback without knowing they're interacting with an AI system. These are custom channel adapters built per agency or as community plugins.
- **Community Channels** — Any messaging platform can be added as a channel adapter following the standard interface. The community might build adapters for Microsoft Teams, Google Chat, or platform-specific channels relevant to certain markets.
- **Custom Integrations** — Agencies can build their own channel adapters for proprietary internal tools, custom CRM surfaces, or niche communication platforms.

**Channel adapter interface contract:**

```
ChannelAdapter {
  connect(): Promise<void>
  disconnect(): Promise<void>
  sendMessage(sessionId, content, options): Promise<MessageResult>
  onMessage(handler: (message: InboundMessage) => void): void
  onMedia(handler: (media: InboundMedia) => void): void
  getCapabilities(): ChannelCapabilities  // text, images, files, reactions, threads, etc.
}
```

### 8.2 Gateway Core

**Purpose:** The stable spine that everything plugs into. Session management, authentication, routing, and the WebSocket control plane.

**Forked from OpenClaw:** The Gateway WebSocket architecture — the single control plane for clients, tools, and events. This is the most mature part of OpenClaw and provides the communication backbone.

**Key modifications from OpenClaw:**

- **Multi-tenant session model:** OpenClaw sessions are single-user. DMClaw sessions are tenant-aware — every session belongs to an agency, a brand context, and optionally a campaign. Session routing respects brand isolation (Brand A's data never leaks to Brand B's context).
- **Role-Based Access Control (RBAC):** OpenClaw has basic DM pairing. DMClaw needs granular RBAC — agency admin, pod lead, specialist, client viewer, external collaborator. Each role has different permissions on what they can see, approve, and modify.
- **API surface expansion:** Beyond WebSocket, the Gateway exposes REST APIs for integration with external tools, webhook endpoints for event-driven workflows, and GraphQL for the Web UI.

**Gateway responsibilities:**

- Session creation, management, and routing
- Authentication and authorization (RBAC)
- WebSocket connection management
- Event bus (internal pub/sub for component communication)
- Configuration management (loading and validating agency configs)
- Health monitoring and diagnostics (`dmclaw doctor`)
- Cron job scheduling for recurring tasks
- Webhook handling for external triggers

### 8.3 Operational Configuration Layer

**Purpose:** Allow each agency to model their organizational reality into DMClaw without writing code.

This layer is what makes DMClaw configurable from "zero structure" (solo founder) to "full enterprise matrix" (200-person agency). It's a configuration space, not a fixed structure.

**Configurable elements:**

**Org Structure Definition:**

```yaml
# Example: Mid-size agency with pods and departments
org:
  type: matrix # flat | hierarchical | matrix
  pods:
    - name: pharma-pod
      lead: user:neel
      clients: [brand:clientx, brand:clienty]
      kpis:
        delivery_on_time: 95%
        client_satisfaction: 4.5/5
    - name: bfsi-pod
      lead: user:priya
      clients: [brand:clientz]
  departments:
    - name: content
      head: user:arun
      methodology: contentforge-v2
      kpis:
        quality_score_avg: 85/100
        revision_rate_max: 15%
    - name: seo
      head: user:kavita
      methodology: seo-standard-v1
```

**Approval Chain Definitions:**

```yaml
# Per-client approval workflows
brands:
  clientx:
    approval_chains:
      content:
        - step: ai_quality_gate # automated
          threshold: 85/100
        - step: department_review # human or AI based on autonomy
          reviewer: department:content:head
        - step: pod_review
          reviewer: pod:pharma-pod:lead
        - step: client_approval
          reviewer: external:clientx:marketing_manager
        - step: client_legal # pharma-specific
          reviewer: external:clientx:medical_affairs
      social_post:
        - step: ai_quality_gate
          threshold: 80/100
        - step: pod_review
          reviewer: pod:pharma-pod:lead
        # No client legal review needed for social posts
```

**Autonomy Levels:**

```yaml
# Per-capability, per-client autonomy settings
autonomy:
  defaults:
    mode: draft_and_review # full_auto | draft_and_review | assist_only
  overrides:
    brand:clientx:
      content: draft_and_review # pharma = always human-reviewed
      analytics: full_auto # automated dashboards, no human needed
      seo_audit: full_auto
    brand:clientz:
      content: full_auto # less regulated, founder trusts the AI
      ads: draft_and_review # still wants to review ad spend decisions
```

**KPI Hierarchy:**

```yaml
# KPIs cascade and roll up
kpis:
  company:
    revenue_target: 50000000 # ₹5Cr annual
    profitability: 30%
    client_retention: 90%
  per_pod:
    inherits: company
    additional:
      delivery_on_time: 95%
      utilization: 80%
  per_brand:
    inherits: per_pod
    additional:
      sla_compliance: 98%
      quality_score: 85/100
  per_campaign:
    inherits: per_brand
    custom: true # campaigns define their own KPIs
```

### 8.4 Orchestration Engine

**Purpose:** The brain of DMClaw. Receives work requests, decomposes them into capability tasks, routes with full context, enforces quality gates, manages priority, tracks progress, and handles escalations.

This is the most critical component and the one that is built NEW (not forked from OpenClaw, which has a conversational agent loop, not a pipeline orchestrator).

**Core functions:**

**Task Decomposition:** When a high-level request comes in ("Create the Q2 content calendar for Brand X"), the orchestrator breaks it down into capability-level tasks:

1. Pull Brand X context → SEO capability: keyword research for Q2 focus areas
2. Strategy capability: map content themes to campaign objectives
3. ContentForge: generate article briefs for each piece
4. Creative capability: plan visual assets needed
5. Orchestrate the sequence, manage dependencies, assemble the calendar

**Context Assembly:** For each capability task, automatically assemble the full identity cascade context. The capability receives a complete context package — it doesn't need to know where the context came from.

**Quality Gate Enforcement:** After each capability completes, check the output against the quality gates defined for this brand/capability combination. If the gate fails, trigger feedback (send back to the capability with specific improvement instructions) or escalate to a human reviewer.

**Priority Queue Management:** Multiple brands, multiple campaigns, multiple tasks — all competing for execution. The orchestrator maintains a priority queue based on:

- Deadline urgency (SLA-driven)
- Client tier (premium clients get priority)
- Task dependencies (blocking tasks run first)
- Resource availability (model rate limits, integration quotas)
- Business impact (revenue-affecting tasks get priority)

**Progress Tracking:** Real-time visibility into where every task stands in the pipeline. Which quality gate it's at, whether it's waiting for human review, estimated completion time. This feeds the dashboards and notification systems.

**Escalation Logic:** When things go wrong (quality gate fails 3 times, deadline approaching, integration down), the orchestrator follows escalation rules defined in the operational config — notify the pod lead, alert the department head, flag on the dashboard, send a WhatsApp message to the founder.

**Two Execution Paradigms:**

The orchestrator supports two fundamentally different execution patterns:

1. **Pipeline execution** (for structured workflows like ContentForge): Sequential phases with quality gates between each. Research → Fact Check → Draft → Validate → Structure → Optimize → Review → Output. Each phase must pass its gate before the next begins. Supports feedback loops (quality gate failure sends back to the previous phase).

2. **Conversational execution** (for interactive tasks like strategy consulting, client Q&A, brainstorming): The traditional chat-agent model where the AI engages in back-and-forth dialogue. This uses the Pi agent runtime forked from OpenClaw.

Both paradigms coexist. The orchestrator routes to the right paradigm based on the task type. A content creation request goes to pipeline execution. A "help me think through our Q2 strategy" request goes to conversational execution.

### 8.5 Capability Layer (Skills/Plugins)

**Purpose:** The modular functional units that do the actual work. Each capability is a self-contained skill that registers with the orchestrator and can be invoked with context.

**This is the extensible heart of DMClaw.** Three categories of capabilities coexist:

**Bundled Capabilities (ship with DMClaw):**

| Capability        | What It Does                                                                                                                                                                                | Execution Pattern                  |
| ----------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ---------------------------------- |
| **ContentForge**  | End-to-end content production: research, fact-check, draft, validate, structure, SEO optimize, review, output. Supports articles, whitepapers, blog posts, FAQs, case studies, newsletters. | Pipeline (8-phase)                 |
| **SEO**           | Technical audits, keyword research, SERP analysis, on-page optimization, schema markup generation, ranking tracking, competitor SEO analysis.                                               | Pipeline (multi-phase) + scheduled |
| **Ads/PPC**       | Campaign structure recommendations, ad copy generation, audience targeting suggestions, bid strategy analysis, performance reporting, A/B test design.                                      | Pipeline + scheduled monitoring    |
| **Creative**      | Design briefs, creative direction, visual concept descriptions, asset specifications. Integrates with generative AI for image creation and design systems for templated outputs.            | Pipeline                           |
| **Analytics**     | Automated dashboards, performance analysis, trend detection, anomaly alerts, cross-channel attribution, ROI calculations.                                                                   | Scheduled + on-demand              |
| **Reporting**     | Client-facing reports (monthly, quarterly), internal performance reports, KPI dashboards, executive summaries.                                                                              | Scheduled + on-demand              |
| **Client Comms**  | Client email drafts, status updates, meeting agendas, presentation decks, QBR preparation.                                                                                                  | Conversational + pipeline          |
| **Sales Support** | Proposal generation, pitch deck creation, competitive intelligence, lead research, outreach email drafts.                                                                                   | Pipeline + conversational          |
| **Strategy**      | Campaign planning, competitive analysis, market research synthesis, strategic recommendations. Advisory capability that other capabilities consult.                                         | Conversational                     |
| **AEO**           | AI Engine Optimization — ensuring brand visibility in AI-generated answers (ChatGPT, Gemini, Perplexity). Schema optimization, knowledge graph alignment, AI citation tracking.             | Pipeline + scheduled               |

**Community Capabilities (DMClawHub):**

Capabilities published by the community or third-party developers. Examples that would emerge:

- **Pharma Compliance Agent** — pre-screens content against DCGI, FDA, and EMA guidelines. Published by a pharma-specialist agency and shared with the community.
- **BFSI Compliance Agent** — checks content and ads against SEBI, RBI, and IRDAI advertising guidelines.
- **Influencer Management** — identifies, evaluates, and manages influencer collaborations. Tracks ROI per influencer.
- **PR & Media Outreach** — media list building, press release drafting, journalist pitch personalization, coverage tracking.
- **Competitor Intelligence** — continuous competitor monitoring across all channels. Alerts on competitor campaigns, content, ad spend changes.
- **Reputation Management** — review monitoring, sentiment analysis, response drafting for negative reviews, crisis playbooks.
- **Localization Agent** — adapts content for regional markets (Hindi, Tamil, Bengali, Marathi) with cultural nuance, not just translation.

**Agency-Private Capabilities:**

Capabilities built by an agency for their own use — proprietary workflows, custom SOPs, internal tools. These never leave the agency's instance. Examples:

- A custom client onboarding workflow that matches the agency's specific process
- A proprietary scoring model for evaluating content quality based on the agency's unique quality criteria
- An internal knowledge base agent that answers team questions about agency processes and policies

**Capability Interface Contract:**

Every capability — bundled, community, or private — implements the same interface:

```
Capability {
  // Metadata
  id: string
  name: string
  description: string
  version: string
  category: string  // content, seo, ads, creative, analytics, etc.
  executionPattern: "pipeline" | "conversational" | "scheduled" | "hybrid"

  // Registration
  register(orchestrator: Orchestrator): void
  getInputSchema(): JSONSchema  // what this capability needs
  getOutputSchema(): JSONSchema  // what this capability produces
  getQualityGates(): QualityGate[]  // evaluation criteria per phase

  // Execution
  execute(task: Task, context: CascadedContext): AsyncIterator<PhaseResult>
  handleFeedback(feedback: QualityFeedback): AsyncIterator<PhaseResult>

  // Configuration
  getConfigSchema(): JSONSchema  // agency-configurable parameters
  getMethodologyDoc(): string  // human-readable methodology description
}
```

### 8.6 Integration Layer

**Purpose:** Connect DMClaw to external tools and platforms that agencies already use.

**Architecture:** Integrations are pluggable connectors that expose a standard tool interface. The orchestrator and capabilities invoke integrations through this interface without knowing the underlying implementation.

**MCP (Model Context Protocol) as the primary integration standard.** MCP is already becoming the standard for LLM-to-tool communication. DMClaw adopts MCP natively — any MCP-compatible server can be connected as an integration.

**Bundled Integrations:**

- **Google Workspace** — Drive (document storage, brand vault hosting), Sheets (data inputs, reporting outputs), Docs (collaborative editing), Gmail (email communications)
- **Google Ads** — Campaign data ingestion, performance metrics, optimization signals
- **Meta Ads** — Facebook/Instagram ad data, audience insights
- **Google Analytics** — Traffic data, conversion tracking, user behavior
- **Google Search Console** — Search performance, indexing status, technical SEO data

**Community / Third-Party Integrations:**

- SEO tools: Ahrefs, SEMrush, Moz, Screaming Frog
- Project management: Asana, Monday.com, ClickUp, Jira, Trello
- Social media: Hootsuite, Buffer, Sprout Social
- CRM: HubSpot, Salesforce, Zoho CRM
- Communication: Microsoft Teams, Zoom
- Design: Canva, Figma
- Payment: Razorpay, Stripe (for invoicing)
- Any MCP-compatible service

**Integration Interface Contract:**

```
Integration {
  id: string
  name: string
  category: string  // seo_tool, ad_platform, pm_tool, crm, etc.
  authType: "oauth" | "api_key" | "webhook"

  connect(credentials: Credentials): Promise<void>
  disconnect(): Promise<void>

  // Tool interface (MCP-compatible)
  listTools(): Tool[]
  invokeTool(name: string, params: object): Promise<ToolResult>

  // Data sync (for platforms that provide continuous data)
  subscribe(event: string, handler: EventHandler): void
  getStatus(): IntegrationStatus
}
```

---

## 9. The Autonomy Dial

### 9.1 Concept

The autonomy dial is a configurable parameter that controls how much independent decision-making authority DMClaw has for each capability, for each client, and for each task type. It's not a single global setting — it's a matrix of fine-grained controls.

### 9.2 Autonomy Levels

| Level | Name                | What AI Does                                                                                                              | What Human Does                                                                                   |
| ----- | ------------------- | ------------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------- |
| 0     | **Assist Only**     | Provides suggestions, research, data analysis. Never produces deliverables.                                               | Makes all decisions, produces all deliverables. AI is a research assistant.                       |
| 1     | **Draft & Review**  | Produces complete drafts. Queues everything for human review before any action.                                           | Reviews every AI output. Approves, modifies, or rejects. Nothing goes out without human sign-off. |
| 2     | **Smart Draft**     | Produces drafts. Routine/low-risk items are auto-approved. High-risk items queued for review.                             | Reviews only flagged items. Trust the AI for routine work, check the important stuff.             |
| 3     | **Supervised Auto** | Executes autonomously. Human gets post-hoc notifications with the ability to intervene.                                   | Monitors dashboards. Intervenes when something looks off. Most work flows without human touch.    |
| 4     | **Full Auto**       | Complete autonomy. Executes, publishes, optimizes without human involvement. Escalates only on system-defined exceptions. | Sets the strategy and checks results periodically. Trusts the system entirely for execution.      |

### 9.3 Configuration Matrix

```yaml
autonomy:
  brand:clientx: # Pharma client
    content:
      blog_articles: 1 # Always human-reviewed
      social_posts: 2 # Routine posts auto-approved, campaign posts reviewed
      internal_reports: 4 # Full auto
    seo:
      technical_audit: 4 # Full auto
      content_optimization: 2 # Smart draft
    ads:
      copy_generation: 1 # Always reviewed (regulated industry)
      bid_optimization: 3 # Supervised auto
      reporting: 4 # Full auto

  brand:clientz: # Real estate client
    content:
      blog_articles: 3 # Supervised auto
      landing_pages: 2 # Smart draft (high conversion impact)
    seo:
      technical_audit: 4 # Full auto
    ads:
      copy_generation: 3 # Supervised auto
      bid_optimization: 4 # Full auto
```

### 9.4 Autonomy Level Selection Guidance

For agencies unsure about settings, DMClaw provides smart defaults based on:

- **Industry risk profile:** Pharma defaults to level 1-2 (high regulatory risk). Real estate defaults to level 2-3.
- **Task impact:** Client-facing content defaults lower than internal reporting. Ad spend decisions default lower than keyword research.
- **Agency maturity with the system:** New installations default to level 1-2 across the board, with guided prompts to increase as trust builds.
- **Client contract terms:** If the contract specifies human review, that overrides any autonomy setting.

---

## 10. Extensibility Architecture

### 10.1 Four Types of Extensibility

DMClaw is extensible at four distinct levels, ensuring that every agency can customize the system to their needs and the community can build on top of it:

**Type 1 — Capability Plugins (Skills)**

The most visible extensibility layer. New capabilities that add functional domains to DMClaw.

- **Bundled skills** ship with DMClaw and are maintained by the core team.
- **Community skills** are published to DMClawHub (the skill registry, analogous to ClawHub) and installable by any agency.
- **Private skills** are built by an agency for their own use and never leave their instance.

Skills are discovered, installed, and managed through the CLI and Web UI:

```bash
dmclaw skills search "pharma compliance"
dmclaw skills install @community/pharma-compliance-agent
dmclaw skills list
dmclaw skills update @community/pharma-compliance-agent
```

Skills are workspace-level: installed into `~/.dmclaw/workspace/skills/{skill-name}/`. Each skill has a `SKILL.md` manifest that defines its interface, configuration options, and dependencies.

**Type 2 — Operational Configuration**

Every aspect of the operational layer is configurable without code changes:

- Org structure (flat, hierarchical, matrix — or custom)
- Role definitions and RBAC policies
- Approval chain templates (reusable across brands)
- KPI definitions and rollup hierarchies
- Quality gate thresholds
- Autonomy levels
- Notification rules and escalation paths
- Scheduling rules (business hours, timezone-aware delivery windows)

**Type 3 — Channel & Integration Adapters**

New communication channels and external tool integrations plug in through standardized interfaces:

- Channel adapters follow the ChannelAdapter interface contract
- Integration adapters follow the Integration interface contract (MCP-compatible)
- Both can be bundled, community-published, or privately developed

```bash
dmclaw integrations search "ahrefs"
dmclaw integrations install @community/ahrefs-connector
dmclaw integrations configure ahrefs --api-key=...
```

**Type 4 — Foundation Extensibility**

Even the bottom layer is pluggable:

- **Model providers:** Add new LLM providers beyond the bundled ones. An agency running self-hosted LLaMA adds it as a custom model provider.
- **Vector stores:** Swap the default vector store for a custom one (Pinecone, Weaviate, self-hosted Qdrant).
- **Storage backends:** Use local filesystem, S3, GCS, or custom storage for brand vaults and documents.
- **Queue systems:** Swap the default task queue for Redis, RabbitMQ, or cloud-native alternatives.

### 10.2 DMClawHub — The Skill Registry

Analogous to OpenClaw's ClawHub, DMClawHub is the community marketplace for DMClaw extensions:

- **Publishing:** Developers publish skills with metadata (description, category, version, compatibility, dependencies, rating).
- **Discovery:** Agencies search for skills by category (content, SEO, compliance, vertical-specific), rating, and popularity.
- **Installation:** One-command install with dependency resolution.
- **Updates:** Semantic versioning, automatic update notifications, optional auto-update.
- **Ratings & Reviews:** Community feedback drives quality.
- **Monetization (future):** Skill developers can charge for premium skills. DMClaw takes a platform fee. This creates an ecosystem incentive.

### 10.3 Extension Development

DMClaw provides an SDK and documentation for building extensions:

- **Skill Development Kit:** Templates, testing framework, local development server, publishing tools.
- **Channel Adapter Kit:** Base class, testing harness, mock messaging surfaces.
- **Integration Connector Kit:** MCP-compatible scaffolding, auth helpers, data sync patterns.
- **Documentation:** Comprehensive developer docs, tutorials, example skills, API reference.

---

## 11. Knowledge Infrastructure

### 11.1 Brand Knowledge Vault

Each brand has a dedicated knowledge vault — a structured repository of brand-specific information that capabilities draw from.

**Contents:**

- Brand guidelines (PDF, DOCX — processed into structured data)
- Style guides (voice, tone, terminology)
- Past approved content (used for voice learning and consistency checking)
- Product/service information sheets
- Competitor profiles
- Client-provided reference materials
- Legal/compliance documents
- Approved imagery and brand assets metadata

**Storage:** Google Drive folder (for agencies using Google Workspace) or local filesystem, organized per brand:

```
~/.dmclaw/workspace/brands/{brand-slug}/vault/
  brand-guidelines/
  reference-content/
  compliance-docs/
  product-info/
  brand-profile.json  ← auto-generated cache
```

**Processing Pipeline:**

1. Documents uploaded to the vault are processed through a document pipeline (extraction, chunking, embedding).
2. A `brand-profile.json` cache is generated containing extracted voice guidelines, key terminology, citation rules, guardrails, and style patterns.
3. On subsequent tasks for this brand, capabilities read the cache first. Source documents are re-processed only if modified (change detection via file hash).
4. RAG (Retrieval-Augmented Generation) is available per brand — capabilities can query the brand vault for relevant context when generating content.

### 11.2 Data Source Vault

A registry of trusted information sources per brand and per industry, used by research-oriented capabilities.

```yaml
# Data Source Vault configuration
data_sources:
  brand:clientx:
    industry: pharma
    mandatory_sources:
      - name: PubMed
        url: https://pubmed.ncbi.nlm.nih.gov/
        type: peer_reviewed_journal
        priority: 1
      - name: WHO Guidelines
        url: https://www.who.int/
        type: government_authority
        priority: 1
    recommended_sources:
      - name: The Lancet
        type: peer_reviewed_journal
        priority: 2
    blocked_sources:
      - pattern: "*.blogspot.com"
      - pattern: "quora.com"
    recency_requirement: 3_years # Flag data older than 3 years
```

### 11.3 RAG Architecture

Each brand has its own vector store index, ensuring brand isolation in retrieval:

- **Embedding model:** Configurable per agency (default: a high-quality open embedding model to minimize costs).
- **Vector store:** Pluggable — default is a lightweight local store, with options for Pinecone, Weaviate, Qdrant, pgvector.
- **Retrieval:** When a capability needs brand context, it queries the brand's vector index with the task description. Top-k results are injected into the capability's context alongside the identity cascade.
- **Refresh:** Vector indices are automatically updated when vault documents change. Background processing ensures minimal latency impact.

---

## 12. Memory System

### 12.1 Purpose

The memory system provides persistent, cross-capability shared state that makes DMClaw get smarter over time. Unlike session memory (which is conversation-scoped), the memory system retains strategic knowledge across all interactions.

### 12.2 Memory Types

**Campaign Memory:** What happened in past campaigns for this brand — what strategies worked, what content performed well, what ad approaches failed, what keywords drove traffic. Used by Strategy and Analytics capabilities to inform future recommendations.

**Decision Log:** A structured record of significant decisions made by the orchestrator and capabilities — why a certain content angle was chosen, why an ad campaign was paused, why a quality gate was overridden. Provides auditability and learning.

**Performance Data:** Historical performance metrics per brand, per capability, per campaign — content quality scores over time, SEO ranking trajectories, ad ROAS trends, client satisfaction scores. Used for trend detection and forecasting.

**Inter-Capability Context:** When the SEO capability discovers that Brand X's competitor just launched a new campaign targeting keyword Y, this insight is written to shared memory. The Content capability picks it up and factors it into the next content brief. The Ads capability adjusts bid strategy accordingly. Capabilities don't need to talk to each other directly — they communicate through shared memory.

**Agency Learning:** Patterns that apply across brands — "pharma content with data tables gets 2x engagement", "real estate landing pages with video tours convert 40% better", "BFSI clients prefer formal report formatting." These learnings emerge from performance data and are surfaced to the Strategy capability.

### 12.3 Memory Architecture

- **Short-term memory:** In-session context, conversation history. Managed by the Gateway session system.
- **Medium-term memory:** Campaign-duration context, recent decisions, active performance data. Stored in the database, indexed for fast retrieval.
- **Long-term memory:** Historical patterns, cumulative learning, archived campaign data. Stored in the database + vector store for semantic retrieval.

---

## 13. Mobile Architecture

### 13.1 Why Mobile Is Operational Infrastructure

In traditional OpenClaw, mobile is a convenience — check your personal AI from the couch. In DMClaw, mobile is operational infrastructure:

- **Agency founders** check cross-brand dashboards, revenue tracking, and agent utilization from anywhere. They make approval decisions at midnight when a critical deliverable is waiting.
- **Account managers** receive client notifications, approve content in the pipeline, and respond to client queries through WhatsApp — all while commuting or in meetings.
- **Content reviewers** do checkpoint approvals at quality gates — a yes/no/feedback decision doesn't need a laptop.
- **Clients** (via client portal) see campaign progress, approve deliverables, and give feedback on their phone.

### 13.2 What We Fork from OpenClaw

OpenClaw's iOS and Android node architecture provides:

- **Device pairing** over the Gateway WebSocket — the phone connects to the same gateway as the desktop.
- **Canvas surface** — can render dashboards and visual workspaces on mobile.
- **Notification routing** — push notifications for pipeline events, approvals needed, client messages.
- **Camera integration** — potentially useful for creative asset capture (photo → brand asset pipeline).

### 13.3 Mobile Experience Design

**For agency teams:**

- Pipeline overview: see all active tasks, their status, and what needs attention
- Quick approvals: swipe to approve/reject content at quality gates, with the ability to add feedback
- Client alerts: real-time notifications when a client sends a message or provides feedback
- KPI dashboard: key metrics at a glance, filterable by brand and campaign
- Voice input: dictate feedback, instructions, or strategy thoughts that the system processes

**For clients (via client portal app):**

- Campaign dashboard: see what's being worked on, what's delivered, what's next
- Approval interface: review and approve deliverables with simple gestures
- Communication: message the agency team (routed through DMClaw's channel layer)
- Reports: access automated reports and analytics on mobile

---

## 14. Multi-Tenancy & Security

### 14.1 Tenant Model

DMClaw operates with a clear tenant hierarchy:

- **Agency** is the top-level tenant. One DMClaw installation = one agency. All configuration, data, and capabilities are scoped to the agency.
- **Brands** are sub-tenants within an agency. Brand data (vault, memory, campaign history) is strictly isolated. Brand A's context never leaks into Brand B's processing.
- **Users** are members of the agency with defined roles. A user may have access to multiple brands based on their role.
- **External users** (clients) have limited access through client portals — they can see their brand's data only.

### 14.2 Brand Isolation

Brand isolation is enforced at multiple levels:

- **Session isolation:** Each brand's work runs in its own session context. The orchestrator never mixes brand contexts in a single execution.
- **Data isolation:** Brand vaults, memory, and campaign data are stored with brand-scoped keys. Database queries always include brand scope.
- **Context isolation:** When assembling the identity cascade, only the relevant brand's context is loaded. No cross-brand context leakage.
- **Output isolation:** Deliverables, reports, and communications are routed to brand-specific storage and channels.

### 14.3 Security Model

**Authentication:**

- Local auth (username/password) for self-hosted installations
- OAuth/SSO for enterprise deployments
- API key auth for programmatic access
- Device pairing (inherited from OpenClaw) for mobile nodes

**Authorization (RBAC):**
| Role | Scope | Can Do |
|---|---|---|
| Agency Admin | All brands | Full configuration, user management, billing |
| Pod Lead | Assigned brands | Configure brand contexts, approve deliverables, manage campaigns |
| Specialist | Assigned brands | Execute tasks, review outputs, provide feedback |
| Viewer | Assigned brands | View dashboards, reports. No modifications. |
| Client | Own brand only | View campaign progress, approve deliverables, communicate |

**Data Security:**

- All data at rest encrypted (AES-256)
- All communication encrypted in transit (TLS 1.3)
- Brand vault documents encrypted per-brand
- API keys and credentials stored in encrypted secrets store
- Audit logging for all data access and modifications

**For on-premise deployments (large agencies with compliance requirements):**

- Entire system runs on agency's infrastructure
- No data leaves the agency's network
- Agency controls all encryption keys
- Compliance with local data protection regulations (Indian DPDP Act, GDPR for international agencies)

---

## 15. OpenClaw Fork Strategy

### 15.1 What We Fork

| Component                                           | Source                             | Modification Level                                |
| --------------------------------------------------- | ---------------------------------- | ------------------------------------------------- |
| Gateway WebSocket core                              | `src/gateway/`                     | Moderate — add multi-tenancy, RBAC                |
| Session management                                  | `src/sessions/`                    | Significant — brand-scoped sessions               |
| Channel adapters (WhatsApp, Slack, Telegram, Email) | `apps/channels/`                   | Minor — keep as-is, strip unused channels         |
| WebChat                                             | `ui/webchat/`                      | Significant — rebuild as agency workspace         |
| Skills platform                                     | `skills/`                          | Moderate — extend for DMClaw capability interface |
| Browser control                                     | `src/tools/browser/`               | Minor — keep as-is for research capabilities      |
| Cron + webhooks                                     | `src/automation/`                  | Minor — extend for campaign scheduling            |
| CLI surface                                         | `src/cli/`                         | Moderate — DMClaw-specific commands               |
| macOS app                                           | `apps/macos/`                      | Moderate — rebrand, agency-specific features      |
| iOS node                                            | `apps/ios/`                        | Moderate — agency mobile experience               |
| Android node                                        | `apps/android/`                    | Moderate — agency mobile experience               |
| Security / DM pairing                               | `src/security/`                    | Moderate — extend with RBAC                       |
| Docker / deployment                                 | `Dockerfile`, `docker-compose.yml` | Minor — add DMClaw-specific config                |
| SOUL/AGENTS templates                               | `.pi/`, `AGENTS.md`                | Significant — replace with identity cascade       |

### 15.2 What We Strip

- **Channels we don't need:** IRC, Nostr, Twitch, Zalo, Zalo Personal, LINE, Matrix, Feishu, Tlon, Synology Chat, Mattermost, Nextcloud Talk, BlueBubbles (iMessage legacy). Strip from the monorepo entirely to reduce codebase size and maintenance burden.
- **Voice Wake / Talk Mode:** Not a voice-first product. Remove from core, retain as optional plugin if community wants it.
- **"Personal assistant" framing:** All documentation, prompts, and identity templates that position OpenClaw as a personal assistant. Replace with agency OS framing.
- **Swabble** and other experimental features that aren't relevant.
- **Unnecessary test fixtures and development tooling** for stripped components.

### 15.3 What We Build New

| Component                           | Description                                                                                                                                               |
| ----------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------- |
| **Orchestration Engine**            | Pipeline execution engine with quality gates, feedback loops, task decomposition, priority queue, context assembly. Core differentiator.                  |
| **Identity Cascade System**         | Agency Soul → Brand Soul → Campaign Context configuration, storage, validation, and context assembly.                                                     |
| **Operational Configuration Layer** | Configurable org structure, approval chains, autonomy dial, KPI hierarchies.                                                                              |
| **Knowledge Infrastructure**        | Brand Vaults, Data Source Vaults, document processing pipeline, per-brand RAG.                                                                            |
| **Memory System**                   | Cross-capability shared state, decision logging, performance tracking, agency learning.                                                                   |
| **Model Routing Layer**             | Multi-LLM intelligent routing per task type, cost optimization, fallback chains.                                                                          |
| **Bundled Capabilities**            | ContentForge, SEO, Ads, Creative, Analytics, Reporting, Client Comms, Sales Support, Strategy, AEO. Each built as a skill using the capability interface. |
| **DMClawHub**                       | Skill registry, community publishing, discovery, installation management.                                                                                 |
| **Agency Workspace UI**             | Complete web application replacing OpenClaw's simple WebChat — dashboards, pipeline views, brand management, analytics, settings.                         |
| **Client Portal**                   | White-label interface for agency clients to view progress, approve deliverables, communicate.                                                             |
| **Agency Analytics**                | Revenue tracking, profitability analysis, utilization metrics, quality trending.                                                                          |

### 15.4 Fork Maintenance Strategy

- **One-way fork:** DMClaw is a clean fork at a specific OpenClaw release. We do NOT maintain merge compatibility with upstream OpenClaw. The codebases diverge permanently after the fork point.
- **Cherry-pick critical fixes:** If OpenClaw releases security patches or critical bug fixes in components we share (Gateway, channel adapters), we evaluate and manually cherry-pick. No automated syncing.
- **Independent release cycle:** DMClaw releases on its own schedule, with its own versioning, independent of OpenClaw.
- **MIT license compliance:** OpenClaw is MIT licensed. Our fork retains the MIT license for forked components and clearly attributes the origin. DMClaw-specific additions can be licensed differently (proprietary or separate open-source license, depending on business model).

---

## 16. Data Model

### 16.1 Core Entities

```
Agency
  ├── Users (with roles)
  ├── Agency Soul (configuration)
  ├── Brands[]
  │     ├── Brand Soul (configuration)
  │     ├── Brand Vault (documents, assets)
  │     ├── Data Source Vault (trusted sources)
  │     ├── Campaigns[]
  │     │     ├── Campaign Context (configuration)
  │     │     ├── Tasks[]
  │     │     │     ├── Capability assignment
  │     │     │     ├── Pipeline state
  │     │     │     ├── Quality gate results
  │     │     │     ├── Deliverables[]
  │     │     │     └── Approval records
  │     │     └── Campaign Memory
  │     ├── Approval Chains (configuration)
  │     ├── Autonomy Settings
  │     └── Brand Memory
  ├── Capabilities (installed skills)
  ├── Integrations (configured connectors)
  ├── Operational Config (org structure, KPIs, etc.)
  └── Agency Memory (cross-brand learning)
```

### 16.2 Database Choice

- **Primary database:** PostgreSQL — relational data (users, brands, campaigns, tasks, configurations), with strong ACID guarantees and JSON support for flexible schemas.
- **Vector store:** pgvector extension (keeps everything in PostgreSQL) or dedicated vector DB (Qdrant, Pinecone) for agencies with large knowledge vaults.
- **File storage:** Local filesystem for self-hosted, S3/GCS for cloud deployments. Brand vaults and deliverables stored here.
- **Cache:** Redis for session state, priority queue, and real-time data.
- **Queue:** Bull/BullMQ (Redis-backed) for task queue management.

---

## 17. Build Phases & Roadmap

### Phase 0 — Fork & Foundation (Weeks 1-3)

**Objective:** Clean fork of OpenClaw, strip unnecessary components, establish DMClaw repo and development environment.

**Tasks:**

- Fork OpenClaw at latest stable release
- Strip unused channels (IRC, Nostr, Twitch, Zalo, LINE, Matrix, Feishu, Tlon, Synology Chat, Mattermost, Nextcloud Talk, BlueBubbles)
- Strip Voice Wake / Talk Mode
- Rename and rebrand (OpenClaw references → DMClaw)
- Verify stripped Gateway boots with WhatsApp + Slack + WebChat
- Set up DMClaw repo, CI/CD, development environment
- Document the fork: what was kept, what was stripped, why

**Deliverable:** Bootable DMClaw gateway with 3 channels, clean codebase, ready for development.

### Phase 1 — Identity Cascade & Operational Layer (Weeks 4-8)

**Objective:** Build the multi-tenancy model, identity cascade system, and operational configuration layer.

**Tasks:**

- Implement brand-scoped session model in the Gateway
- Build Agency Soul configuration (YAML loading, validation, inheritance)
- Build Brand Soul configuration (per-brand, YAML, inheritance from Agency Soul)
- Build Campaign Context configuration
- Implement context assembly — the cascade loader that merges Agency + Brand + Campaign context for any task
- Build operational configuration layer (org structure, approval chains, autonomy levels)
- Implement RBAC on the Gateway (roles, permissions, brand scoping)
- Build basic agency workspace UI (brand list, configuration editors)

**Deliverable:** Multi-tenant DMClaw with identity cascade working end-to-end. Can configure an agency, add brands with different contexts, and see context isolation in action.

### Phase 2 — Orchestration Engine + ContentForge (Weeks 9-16)

**Objective:** Build the orchestration engine and port ContentForge as the first capability, proving the architecture end-to-end.

**Tasks:**

- Build the orchestration engine:
  - Task decomposition logic
  - Pipeline execution engine (sequential phases with quality gates)
  - Conversational execution integration (reuse OpenClaw's Pi agent)
  - Priority queue with brand-aware scheduling
  - Progress tracking and event emission
  - Escalation logic
- Port ContentForge as a DMClaw capability:
  - Implement the Capability interface
  - Adapt the 8-phase pipeline (Research → Fact Check → Draft → Domain Validate → Structure → SEO Optimize → Review → Output)
  - Wire quality gates to the orchestrator
  - Integrate brand context (cascade) into each phase's prompts
- Build pipeline monitoring UI in the workspace
- End-to-end test: message on WhatsApp → brand context loaded → ContentForge pipeline → quality gates → output

**Deliverable:** Working content production pipeline. A message triggers content creation with full brand context, quality gates, and deliverable output. This is the "it actually works" milestone.

### Phase 3 — Knowledge Infrastructure & Memory (Weeks 17-22)

**Objective:** Build Brand Vaults, Data Source Vaults, RAG, and the cross-capability memory system.

**Tasks:**

- Build Brand Vault system (document upload, processing, chunking, embedding)
- Build Data Source Vault (trusted source registry, per-brand configuration)
- Implement per-brand RAG (vector indexing, retrieval, context injection)
- Build memory system (campaign memory, decision log, performance data, inter-capability context)
- Integrate knowledge infrastructure with ContentForge (research phase uses Data Source Vault, draft phase uses Brand Vault for voice matching)
- Build model routing layer (multi-LLM selection per task, cost optimization)

**Deliverable:** ContentForge now uses real brand knowledge — research pulls from trusted sources, drafts match brand voice from the vault, and cross-task learning begins accumulating.

### Phase 4 — Additional Capabilities (Weeks 23-32)

**Objective:** Build the remaining bundled capabilities, each proving a different orchestration pattern.

**Tasks (parallel tracks):**

- SEO capability (audit pipeline, keyword research, technical monitoring)
- Ads/PPC capability (campaign analysis, copy generation, performance reporting)
- Analytics capability (dashboard generation, trend detection, automated insights)
- Reporting capability (client reports, internal reports, KPI dashboards)
- Client Comms capability (email drafts, status updates, meeting prep)
- Sales Support capability (proposal generation, pitch decks, lead research)
- Strategy capability (advisory agent, campaign planning, competitive analysis)
- AEO capability (AI visibility optimization)

**Deliverable:** Full capability suite operational. An agency can use DMClaw for content, SEO, ads, analytics, reporting, client communications, and sales support.

### Phase 5 — Mobile, Client Portal & Ecosystem (Weeks 33-40)

**Objective:** Build the mobile experience, client-facing portal, and ecosystem infrastructure.

**Tasks:**

- Adapt iOS node for agency mobile experience (dashboards, quick approvals, notifications)
- Adapt Android node similarly
- Build client portal (white-label, per-brand, approval workflows, progress views)
- Build DMClawHub (skill registry, publishing, discovery, installation)
- Build skill development SDK and documentation
- Community onboarding (documentation, example skills, contribution guidelines)

**Deliverable:** Complete product — desktop, mobile, client-facing, with ecosystem infrastructure ready for community growth.

### Phase 6 — Enterprise & Scale (Weeks 41+)

**Objective:** Enterprise features for large agency deployment.

**Tasks:**

- SSO integration (SAML, OIDC)
- Advanced RBAC (custom role definitions, attribute-based access control)
- On-premise deployment toolkit
- Multi-region data residency options
- Advanced analytics (cross-brand benchmarking, agency-wide performance)
- SLA monitoring and alerting
- White-label customization for agency branding
- Enterprise support infrastructure

---

## 18. Business Model

### 18.1 Pricing Tiers

| Tier             | Target                       | Price (INR/month)       | What's Included                                                                              |
| ---------------- | ---------------------------- | ----------------------- | -------------------------------------------------------------------------------------------- |
| **Starter**      | Solo founders, freelancers   | ₹5,000 - ₹15,000        | 3 brands, core capabilities, community skills, email support                                 |
| **Growth**       | Small agencies (5-20 people) | ₹25,000 - ₹75,000       | 15 brands, all capabilities, integrations, priority support                                  |
| **Professional** | Mid-size agencies (20-80)    | ₹1,00,000 - ₹3,00,000   | Unlimited brands, advanced RBAC, custom skills, client portals, dedicated support            |
| **Enterprise**   | Large agencies (100+)        | ₹5,00,000 - ₹10,00,000+ | On-premise option, SSO, SLA guarantees, custom integrations, white-label, enterprise support |

### 18.2 Revenue Streams

- **Subscription revenue:** Primary revenue from tiered SaaS subscriptions.
- **Usage-based component:** LLM API costs passed through with margin (or agencies bring their own keys — BYOK option).
- **DMClawHub marketplace commission:** Take a percentage on paid community skill sales (e.g., 20-30%).
- **Enterprise services:** Custom integration development, on-premise deployment support, training and onboarding services.
- **Partner program:** Certified DMClaw implementation partners who help agencies deploy and customize.

### 18.3 Cost Structure Considerations

- **LLM API costs:** The largest variable cost. Mitigated through intelligent model routing (use cheaper models for routine tasks, expensive models only when needed), prompt caching, and the BYOK option where agencies use their own API keys.
- **Infrastructure:** Self-hosted model keeps infrastructure costs on the agency side. Cloud-hosted option uses pay-as-you-go infrastructure.
- **Support:** Tiered support — community forum for Starter, email for Growth, dedicated for Professional, SLA-backed for Enterprise.

---

## 19. Technical Decisions & Stack

### 19.1 Core Stack

- **Runtime:** Node.js (≥22) — inherited from OpenClaw, TypeScript throughout
- **Package manager:** pnpm — inherited from OpenClaw monorepo
- **Gateway:** WebSocket (ws) + Express/Fastify for REST APIs
- **Database:** PostgreSQL (with pgvector extension for RAG)
- **Cache/Queue:** Redis + BullMQ
- **Frontend:** Next.js 15 (agency workspace), React (mobile companion via React Native or OpenClaw's native approach)
- **LLM integration:** Multi-provider abstraction layer — Anthropic (Claude), OpenAI (GPT), Google (Gemini), self-hosted (LLaMA/Ollama)
- **Search / RAG:** pgvector for default, pluggable for dedicated vector stores
- **File processing:** Document parsing (PDF, DOCX, XLSX), image processing, media handling — leveraging OpenClaw's existing media pipeline
- **Deployment:** Docker (primary), Nix (optional), direct Node.js

### 19.2 TypeScript vs Python Decision

OpenClaw is TypeScript. ContentForge specs were Python/LangGraph. Resolution:

**Option A (recommended): TypeScript-native with Python bridge for heavy ML tasks.**

- Core system (Gateway, orchestrator, capabilities) stays TypeScript for consistency with the OpenClaw fork.
- Heavy ML tasks (custom model inference, specialized NLP, advanced RAG pipelines) can call out to Python microservices when needed.
- LLM API calls are HTTP-based and language-agnostic — no need for Python just to call Claude/GPT.
- LangGraph-style pipeline logic is reimplemented in TypeScript (it's state machine logic, not Python-specific).

**Option B: Python capabilities with TypeScript gateway.**

- Gateway and orchestrator stay TypeScript (from OpenClaw).
- Capabilities are implemented in Python, running as separate processes that the orchestrator communicates with via RPC.
- Cleaner separation but adds deployment complexity (two runtimes).

Recommendation: Start with Option A. Add Python bridges only for specific capabilities that need heavy ML libraries not available in TypeScript.

---

## 20. Success Metrics

### 20.1 Product Metrics

- **Content velocity:** Time from brief to published deliverable (target: 80% reduction from manual process)
- **Quality consistency:** Standard deviation of quality scores across deliverables (target: <5% variance)
- **Multi-brand capacity:** Number of brands one human can effectively manage with DMClaw (target: 10-15x vs. manual)
- **Autonomy utilization:** Percentage of tasks that run at autonomy level 3+ without human intervention (target: 70%+ for mature installations)

### 20.2 Business Metrics

- **Agency margin improvement:** Profitability change for augmentation-mode agencies (target: 15-20 percentage point increase)
- **Time to first value:** Days from installation to first client deliverable produced through DMClaw (target: <7 days)
- **Capability adoption curve:** How quickly agencies expand from first capability to full suite (target: 60% use 3+ capabilities within 6 months)
- **Ecosystem growth:** Number of community skills on DMClawHub (target: 50+ in year 1, 200+ in year 2)

### 20.3 Platform Metrics

- **Uptime:** 99.9% for cloud-hosted, measured at the Gateway level
- **Pipeline latency:** Average time per pipeline phase (target: <30 seconds for content phases, <5 seconds for automated checks)
- **Quality gate pass rate:** First-attempt pass rate at quality gates (target: >80%, indicating well-calibrated thresholds)

---

## 21. Risks & Mitigations

| Risk                                                           | Impact                              | Likelihood | Mitigation                                                                                                                                                                                                                                 |
| -------------------------------------------------------------- | ----------------------------------- | ---------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| **OpenClaw codebase too complex to fork cleanly**              | High (delays Phase 0 significantly) | Medium     | Invest extra time in Phase 0. If the fork is too entangled, build the Gateway from scratch using OpenClaw as reference architecture rather than codebase fork.                                                                             |
| **LLM costs make the product uneconomical at scale**           | High (margin erosion)               | Medium     | Aggressive model routing (use cheapest adequate model per task). Prompt caching. BYOK option. Proprietary data capture for future fine-tuning to reduce API dependency.                                                                    |
| **Quality inconsistency across capabilities**                  | High (client trust erosion)         | Medium     | Rigorous quality gate calibration. Human-in-the-loop for early deployments. Performance monitoring with automatic threshold adjustment.                                                                                                    |
| **Adoption resistance from large agencies**                    | Medium (limits enterprise revenue)  | High       | Pilot-first approach. Measurable ROI within 30 days. Gradual capability expansion. Champion-led adoption (find one internal champion).                                                                                                     |
| **Community ecosystem doesn't develop**                        | Medium (limits differentiation)     | Medium     | Seed with 10-15 quality skills built internally. Incentivize early community developers with bounties or revenue sharing. Clear documentation and SDK.                                                                                     |
| **Regulatory risk in pharma/BFSI content**                     | High (legal liability)              | Low-Medium | Conservative autonomy defaults for regulated verticals. Mandatory human review gates. Clear disclaimers that AI-generated content requires professional review. Insurance considerations.                                                  |
| **Data security breach / brand context leakage**               | Critical                            | Low        | Brand isolation at every layer. Encryption at rest and in transit. Regular security audits. Penetration testing. Bug bounty program.                                                                                                       |
| **Founder bandwidth (single founder building complex system)** | High (execution bottleneck)         | High       | Phase the build ruthlessly. Phase 0-2 deliver a usable product (content production for a few brands). Revenue from early adopters funds further development. Consider finding a technical co-founder or early developer hire for Phase 3+. |

---

## 22. Appendix: ContentForge as Reference Capability

ContentForge is the first and most fully specified capability in DMClaw. It serves as the reference implementation for how capabilities work within the system.

### A.1 Pipeline Phases

1. **Research Agent:** Web research, SERP analysis, competitive content analysis, source identification from Data Source Vault. Outputs a Research Brief.
2. **Fact Checker Agent:** Cross-references all claims against 2+ independent sources, verifies URLs, assigns confidence scores (Verified/Likely/Unverified/Flagged). Outputs a Verified Research Brief.
3. **Content Drafter Agent:** Writes the first complete draft using verified research, brand voice (from Brand Vault), and content type structure. Outputs a First Draft.
4. **Domain Validator Agent:** Industry-specific validation — pharma checks for medical accuracy, BFSI checks for regulatory compliance, real estate checks for RERA requirements. Outputs a Validated Draft with compliance annotations.
5. **Content Structurer Agent:** Optimizes information architecture — heading hierarchy, content flow, readability, section balance. Outputs a Structured Draft.
6. **SEO Optimizer Agent:** On-page SEO optimization — keyword placement, meta descriptions, schema markup, internal linking suggestions. Outputs an SEO-Optimized Draft.
7. **Content Reviewer Agent:** Final quality evaluation against the brand's quality threshold (configured in Brand Soul). Scores against originality, accuracy, voice adherence, readability, SEO, compliance. Outputs a Quality Report with pass/fail.
8. **Output Manager Agent:** Formats the final content for delivery — Google Docs, DOCX, HTML, or whatever the client's preferred format is. Handles file naming, folder organization, and delivery notification.

### A.2 Quality Gates

Between each phase, a quality gate evaluates the output:

- **Gate 1 (after Research):** Minimum 5 citable sources, competitor analysis complete, clear content angle identified.
- **Gate 2 (after Fact Check):** Zero flagged items, all URLs verified, unverified items explicitly marked.
- **Gate 3 (after Draft):** Word count within 10% of target, brand voice score ≥ 80%, all sections complete.
- **Gate 4 (after Domain Validation):** All compliance requirements met for this brand's industry.
- **Gate 5 (after Structure):** Readability score meets target, heading hierarchy valid, section balance within thresholds.
- **Gate 6 (after SEO):** Primary keyword density in range, meta description complete, schema markup valid.
- **Gate 7 (after Review):** Overall quality score ≥ brand threshold (default 85/100). If below threshold, loops back to the appropriate earlier phase with specific feedback.

### A.3 Context Usage

ContentForge receives the full identity cascade and uses it at every phase:

- **Research:** Data Source Vault determines where to search. Brand Soul determines the content angle's compliance boundaries.
- **Draft:** Brand Vault provides voice examples. Brand Soul provides tone, terminology, and guardrails. Campaign Context provides key messages and objectives.
- **Domain Validation:** Brand Soul's industry classification triggers the right compliance checks.
- **SEO:** Campaign Context provides target keywords. Agency Soul provides default SEO standards.

ContentForge is documented separately in the ContentForge Implementation Specification (7 documents, ~48K words). This appendix provides the architectural summary relevant to DMClaw integration.

---

## Document History

| Version | Date       | Author            | Changes                                          |
| ------- | ---------- | ----------------- | ------------------------------------------------ |
| 1.0     | 2026-03-17 | Indranil Banerjee | Initial comprehensive architecture specification |

---

_This document is the foundational product architecture for DMClaw. It should be used as the starting point for detailed technical specifications, sprint planning, and build execution. For implementation-level detail on individual capabilities (starting with ContentForge), refer to the respective capability specification documents._

_DMClaw is part of the NeelVerse ecosystem._
