# DMClaw — GitHub Copilot Instructions

Read `AGENTS.md` in the project root for complete project context, architecture, tech stack, coding standards, and architectural guardrails.

## Project

DMClaw is a vertical AI operating system for digital marketing agencies, forked from OpenClaw. TypeScript monorepo (pnpm), Node.js >= 22, PostgreSQL + pgvector, Redis + BullMQ, Next.js 15.

## Deep Context

- `.ai-context/project_context.md` — What DMClaw is
- `.ai-context/architecture.md` — System design
- `.ai-context/BRD.md` — Business requirements
- `.agent/rules/dmclaw-standards.md` — Coding standards

## Key Rules

- TypeScript strict mode. No `any` types. Prefer `unknown` + type guards.
- Zod for runtime validation. Derive TS types from Zod schemas.
- Pino for structured logging. Tenant-scoped: always include `agencyId` + `brandId`.
- Async/await only. No raw Promises. try/catch on all async operations.
- No hardcoded secrets. Environment variables validated with Zod at startup.
- No AI-generated comments or commit messages.
- Conventional commits: `feat:`, `fix:`, `chore:`, `refactor:`.

## Current Phase

Phase 0 — Fork & Foundation (stripping OpenClaw, rebranding, Gateway boot).
