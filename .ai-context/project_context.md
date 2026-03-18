# Project Context

## Project Name

DMClaw — Vertical AI Operating System for Digital Marketing

## Author

Indranil "Neel" Banerjee

## Status

Phase 0 Complete (v0.0.1-fork, 2026-03-18) — Phase 1 next

## Business Objective

Enable anyone — from a solo founder to a 500-person agency — to operate a world-class digital marketing operation powered by AI. DMClaw makes the question "how many people do you have?" irrelevant.

Two simultaneous markets:

1. **Solo founders / small teams (1-5 people):** DMClaw IS the agency. Replaces the entire org machinery (pods, departments, coordination, HR, PM) with AI capabilities. A solo founder manages 10+ clients with consistent quality.
2. **Large agencies (20-500+ people):** DMClaw is the acceleration layer. Human teams remain. DMClaw makes every layer faster — 3-5x productivity, same headcount. Margins jump from 15% to 35-40%.

## What DMClaw Is NOT

- Not a project management tool (integrates with Asana/Monday, doesn't replace them)
- Not a content generation app (Jasper/Copy.ai generate text; DMClaw orchestrates entire operations)
- Not a chatbot (it's an OS that runs workflows autonomously)
- Not a SaaS dashboard (work happens in the background; humans intervene only when needed)

## Origin

Forked from OpenClaw — open-source personal AI assistant OS (310k+ stars, MIT licensed, 18k+ commits). DMClaw specializes OpenClaw's general-purpose infrastructure for agency operations.

## Ecosystem

Part of the NeelVerse ecosystem.

## Key Differentiator

The **Identity Cascade** — Agency Soul -> Brand Soul -> Campaign Context. Same AI pipeline, radically different output per client/industry/campaign. A pharma client gets PubMed citations and DCGI compliance. A real estate client gets RERA disclaimers and aggressive CTAs. Same ContentForge pipeline. The cascade is the mechanism.

## Architecture (High Level)

- 10-layer stack from Foundation (DB, cache) to Channel Layer (WhatsApp, Slack, Web UI)
- Orchestration Engine is the brain — built new, not forked
- Capabilities (skills/plugins) do the work: ContentForge, SEO, Ads, Creative, Analytics, Reporting, Client Comms, Sales Support, Strategy, AEO
- MCP protocol for all external integrations
- Multi-LLM: Claude, GPT, Gemini, LLaMA/Ollama with intelligent routing per task

## Tech Stack

Node.js >= 22, TypeScript, pnpm monorepo, WebSocket + Express/Fastify, PostgreSQL + pgvector, Redis + BullMQ, Next.js 15, Docker

## Key Stakeholders

- Agency founders/owners (vision, strategy, client relationships)
- Agency team members (specialists, PMs, account managers)
- Agency clients (approve deliverables, provide feedback)
- Community developers (build skills for DMClawHub)

## Key Integrations

- Communication: WhatsApp (Baileys), Slack (Bolt), Email (Gmail), Telegram
- Productivity: Google Workspace (Drive, Sheets, Docs, Gmail)
- Advertising: Google Ads, Meta Ads
- SEO: Google Search Console, Google Analytics, Ahrefs, SEMrush
- Project Management: Asana, Monday.com, ClickUp
- CRM: HubSpot, Salesforce
- Payment: Razorpay, Stripe
