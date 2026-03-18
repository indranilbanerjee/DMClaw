# Reusable Prompt Templates

Quick-reference prompt templates for common DMClaw development tasks. For full workflow templates, see `.agent/workflows/`.

## Architecture Decision

```
I need to make an architecture decision for DMClaw.

Context: [describe the component and what it needs to do]
Options I'm considering: [list options]
Constraints: [performance, cost, complexity, timeline]

Read `.ai-context/architecture.md` for the system architecture context.

Analyze each option against DMClaw's architectural principles:
- Does it maintain brand isolation?
- Does it work with the identity cascade?
- Is it pluggable/extensible?
- Does it support the autonomy dial?
- What's the testing story?

Recommend one option with rationale.
```

## New Capability Scaffold

```
Create a new DMClaw capability called [NAME].

Read the Capability interface in `.ai-context/architecture.md`.

This capability should:
- [describe what it does]
- Execution pattern: [pipeline / conversational / scheduled / hybrid]
- [list specific phases if pipeline]

Generate:
1. The capability class implementing the Capability interface
2. Zod schemas for input, output, and configuration
3. Quality gate definitions
4. A basic test file using MockModelProvider
5. Registration code for the orchestrator

Follow `.agent/rules/dmclaw-standards.md` for all coding standards.
```

## Brand Context Setup

```
Create a new Brand Soul configuration for a [INDUSTRY] client.

Read the Brand Soul schema in `.ai-context/architecture.md`.

Brand details:
- Name: [name]
- Industry: [pharma / BFSI / real estate / ecommerce / SaaS / other]
- Voice: [describe tone and style]
- Compliance: [specific regulations]
- Guardrails: [restricted words, mandatory disclaimers]

Generate a complete BRAND_SOUL.yaml file with all required fields.
```

## Debug Multi-Tenant Issue

```
I'm seeing a potential brand isolation issue.

Symptoms: [describe what's happening]
Expected: [Brand A should see X]
Actual: [Brand A is seeing Y, which belongs to Brand B]

Check:
1. Is the cascade assembly scoping by brandId?
2. Are database queries including the brand filter?
3. Is any caching happening across brand boundaries?
4. Are session contexts properly isolated?

Read `.ai-context/architecture.md` section on Multi-Tenancy.
```

## Pipeline Phase Implementation

```
Implement the [PHASE NAME] phase for the [CAPABILITY] pipeline.

This phase:
- Receives: [input from previous phase]
- Does: [processing logic]
- Produces: [output for next phase]
- Quality gate: [pass/fail criteria]

Requirements:
- Must be idempotent (re-runnable without side effects)
- Must use the Model Router for any LLM calls
- Must respect brand context from the identity cascade
- Must log with agencyId + brandId + taskId

Generate the phase implementation + quality gate + unit tests.
```
