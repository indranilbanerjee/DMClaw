# Reference Repositories

Annotated list of repos that inform DMClaw's architecture and implementation.

## Primary Upstream

### OpenClaw

- **URL:** https://github.com/openclaw/openclaw
- **What:** General-purpose AI assistant OS. 310k+ stars, MIT licensed, TypeScript monorepo.
- **Relevance:** DMClaw's foundation. We fork the Gateway WebSocket architecture, channel adapters, skills platform, session management, CLI, mobile apps, security, and Docker setup.
- **Stars:** 320k+ (as of March 2026)
- **Key directories to study:**
  - `src/gateway/` — WebSocket control plane (we add multi-tenancy + RBAC)
  - `src/sessions/` — Session management (we add brand scoping)
  - `src/channels/` — Channel adapters (we keep WhatsApp, Slack, Email, Telegram, strip rest)
  - `skills/` — Skills/plugins system (50+ skills; we extend for Capability interface)
  - `src/cli/` — CLI surface (we adapt for DMClaw commands)
  - `src/providers/` — LLM provider abstraction (we rebuild as Model Router)
  - `apps/macos/`, `apps/ios/`, `apps/android/` — Mobile apps (we adapt for agency experience)
  - `.pi/` — SOUL/AGENTS templates (we replace with Identity Cascade)
  - `ui/src/` — Web UI (Vite-based; we rebuild as agency workspace)

## Social & Content

### social-flow

- **URL:** https://github.com/vishalgojha/social-flow
- **What:** Social media workflow automation tool.
- **Relevance:** Reference for social media management patterns. Useful when building the Social Media capability.

### Remotion

- **URL:** https://github.com/remotion-dev/remotion
- **What:** Programmatic video creation using React. Create videos with code.
- **Relevance:** Could power DMClaw's Creative capability for automated video content — social media clips, ad creatives, video reports. Reference for Phase 4 when building Creative capability.

## Agent Architecture

### superpowers

- **URL:** https://github.com/obra/superpowers
- **What:** AI agent capabilities and patterns reference.
- **Relevance:** Patterns for building the Orchestration Engine and capability system.

### claude-mem

- **URL:** https://github.com/thedotmack/claude-mem
- **What:** Persistent memory implementation for Claude.
- **Relevance:** Reference for DMClaw's Memory System — how to implement persistent, cross-session state.

### everything-claude-code

- **URL:** https://github.com/affaan-m/everything-claude-code
- **What:** Comprehensive Claude Code patterns, workflows, and approaches.
- **Relevance:** Best practices for AI-assisted development workflows.

### agents-from-scratch

- **URL:** https://github.com/pguso/agents-from-scratch
- **What:** Building AI agents from first principles.
- **Relevance:** Foundational patterns for the Orchestration Engine — state machines, tool use, planning loops.

### awesome-agentic-patterns

- **URL:** https://github.com/nibzard/awesome-agentic-patterns
- **What:** Curated catalog of agentic design patterns.
- **Relevance:** Pattern library for designing capability pipelines, quality gates, feedback loops, and escalation.

## Integration & Workflow

### n8n-mcp

- **URL:** https://github.com/czlonkowski/n8n-mcp
- **What:** Bridges n8n workflows with MCP (Model Context Protocol).
- **Relevance:** Reference for DMClaw's Integration Layer. Shows how to expose workflow automation tools via MCP.

### Google Workspace CLI

- **URL:** https://github.com/googleworkspace/cli
- **What:** CLI for programmatic Google Workspace access (Drive, Sheets, Docs, Gmail).
- **Relevance:** Reference for building Google Workspace integration connectors.

## Platform Intelligence

### x-algorithm

- **URL:** https://github.com/xai-org/x-algorithm
- **What:** Twitter/X recommendation algorithm source code.
- **Relevance:** Understanding social media ranking signals. Useful for Social Media capability and AEO/GEO capability.

## Founder's Own

### neels-plugins

- **URL:** https://github.com/indranilbanerjee/neels-plugins
- **What:** Neel's custom plugins and tools.
- **Relevance:** Check for existing tools, patterns, or utilities that can be reused in DMClaw.

## Other

### makingsoftware.com

- **URL:** https://www.makingsoftware.com/
- **What:** Software engineering reference and learning resource.
- **Relevance:** General engineering reference.
