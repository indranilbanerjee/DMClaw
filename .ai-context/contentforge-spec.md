# ContentForge Implementation Specification

> **Status:** Stub — to be expanded before Phase 2 (Weeks 9-16)
>
> The architecture doc (`DMClaw-Product-Architecture.md`, Appendix A) references a "ContentForge Implementation Specification (7 documents, ~48K words)." Those documents do not yet exist. This file serves as the single location for the ContentForge spec until the full 7-document set is written.

---

## What ContentForge Is

ContentForge is DMClaw's **first and reference capability** — an end-to-end content production pipeline. It demonstrates how the Capability interface, Orchestration Engine, Identity Cascade, Quality Gates, and Model Router all work together. Every subsequent capability (SEO, Ads, Analytics, etc.) will follow the patterns established here.

## Pipeline Architecture

### 8 Phases (Sequential, Quality-Gated)

```
[1. Research] -> Gate 1 -> [2. Fact Check] -> Gate 2 -> [3. Draft] -> Gate 3
-> [4. Domain Validate] -> Gate 4 -> [5. Structure] -> Gate 5
-> [6. SEO Optimize] -> Gate 6 -> [7. Review] -> Gate 7 -> [8. Output]
```

### Phase Details

| #   | Phase           | Agent                    | Input                    | Output                                                       | Key Context Used                                                                             |
| --- | --------------- | ------------------------ | ------------------------ | ------------------------------------------------------------ | -------------------------------------------------------------------------------------------- |
| 1   | Research        | Research Agent           | Content brief + keywords | Research Brief (sources, competitor analysis, content angle) | Data Source Vault, Campaign Context (keywords)                                               |
| 2   | Fact Check      | Fact Checker Agent       | Research Brief           | Verified Research Brief (confidence scores per claim)        | External verification APIs                                                                   |
| 3   | Draft           | Content Drafter Agent    | Verified Research Brief  | First Draft                                                  | Brand Vault (voice examples), Brand Soul (tone, guardrails), Campaign Context (key messages) |
| 4   | Domain Validate | Domain Validator Agent   | First Draft              | Validated Draft (compliance annotations)                     | Brand Soul (industry classification triggers compliance rules)                               |
| 5   | Structure       | Content Structurer Agent | Validated Draft          | Structured Draft                                             | Readability targets from Brand Soul                                                          |
| 6   | SEO Optimize    | SEO Optimizer Agent      | Structured Draft         | SEO-Optimized Draft                                          | Campaign Context (target keywords), Agency Soul (SEO standards)                              |
| 7   | Review          | Content Reviewer Agent   | SEO-Optimized Draft      | Quality Report (pass/fail with scores)                       | Brand Soul (quality threshold, default 85/100)                                               |
| 8   | Output          | Output Manager Agent     | Approved content         | Formatted deliverable (Google Docs, DOCX, HTML)              | Client delivery preferences                                                                  |

### Quality Gates

| Gate | After Phase     | Pass Criteria                                                                                     |
| ---- | --------------- | ------------------------------------------------------------------------------------------------- |
| 1    | Research        | Min 5 citable sources, competitor analysis complete, clear content angle identified               |
| 2    | Fact Check      | Zero flagged items, all URLs verified, unverified items explicitly marked                         |
| 3    | Draft           | Word count within 10% of target, brand voice score >= 80%, all sections complete                  |
| 4    | Domain Validate | All compliance requirements met for this brand's industry                                         |
| 5    | Structure       | Readability score meets target, heading hierarchy valid, section balance within thresholds        |
| 6    | SEO Optimize    | Primary keyword density in range, meta description complete, schema markup valid                  |
| 7    | Review          | Overall quality score >= brand threshold (default 85/100). Fail -> feedback loop to earlier phase |

### Failure Handling

When a quality gate fails:

1. The gate produces specific feedback (what failed, what score was, what score is needed)
2. The orchestrator routes the feedback back to the appropriate earlier phase
3. The phase re-executes with the feedback as additional context
4. Max retry count per gate: 3 (configurable in Brand Soul)
5. After max retries: escalate to human (respecting autonomy dial level)

## XState Machine Definition (Planned)

The ContentForge pipeline will be modeled as an XState v5 machine:

- **States:** `idle`, `researching`, `fact_checking`, `drafting`, `domain_validating`, `structuring`, `seo_optimizing`, `reviewing`, `outputting`, `completed`, `failed`, `escalated`
- **Events:** `START`, `RESEARCH_COMPLETE`, `FACT_CHECK_COMPLETE`, `DRAFT_COMPLETE`, etc. + `QUALITY_GATE_PASSED`, `QUALITY_GATE_FAILED`, `ESCALATE`, `CANCEL`
- **Guards:** Quality gate checks as guard conditions on transitions
- **Persistence:** Full machine state serialized to PostgreSQL via `getPersistedSnapshot()`. Resumes from any phase after interruption.

## Implementation Dependencies

ContentForge requires these components to exist first (built in Phase 1):

- Identity Cascade (`@dmclaw/identity-cascade`) — for context assembly
- Orchestration Engine (`@dmclaw/orchestrator`) — for pipeline execution and quality gate enforcement
- Model Router (`@dmclaw/model-router`) — for LLM calls
- Event Bus (`@dmclaw/events`) — for phase completion events

## Documents Still Needed

The full ContentForge spec (referenced as "7 documents, ~48K words" in the architecture doc) should cover:

1. **ContentForge Architecture** — How the pipeline integrates with the Orchestration Engine, data flow diagrams
2. **Phase Specifications** — Detailed prompt engineering per phase, input/output schemas, retry logic
3. **Quality Gate Specifications** — Scoring algorithms, threshold calibration, feedback generation
4. **Domain Validation Rules** — Per-industry compliance checks (pharma, BFSI, real estate, etc.)
5. **Content Types Catalog** — Blog posts, whitepapers, case studies, social media, email — each with type-specific pipeline variants
6. **Integration Points** — How ContentForge connects to Brand Vaults, Data Source Vaults, external SEO tools
7. **Testing & Calibration** — Test scenarios, quality benchmarks, prompt versioning strategy

> These documents should be written during Phase 2 planning (Week 8-9), before implementation begins.
