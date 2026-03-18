# Fork Notes

DMClaw is a one-way fork of [OpenClaw](https://github.com/openclaw/openclaw) v2026.3.13-1 (released 2026-03-14).

No merge compatibility with upstream. OpenClaw provides the gateway infrastructure; DMClaw builds a vertical AI operating system for digital marketing on top of it.

## What Was Kept

### Gateway Core

- WebSocket control plane (`src/gateway/`)
- Session management (`src/sessions/`)
- Authentication and RBAC (`src/security/`)
- Agent runtime (`src/agents/`)
- Event bus and cron (`src/cron/`)
- CLI entry point (`dmclaw.mjs`)
- Plugin system (`src/plugins/`)

### Channel Adapters (extensions/)

- `whatsapp` — Baileys (WhatsApp Web)
- `slack` — Bolt (Slack)
- `telegram` — grammy (Telegram)
- `discord` — Evaluate for community management
- `msteams` — Evaluate for enterprise
- `googlechat` — Evaluate for Google Workspace agencies

### Infrastructure Extensions

- `acpx`, `copilot-proxy`, `device-pair`, `diagnostics-otel`, `diffs`
- `google-gemini-cli-auth`, `llm-task`, `lobster`
- `memory-core`, `memory-lancedb`
- `minimax-portal-auth`, `ollama`, `open-prose`, `phone-control`
- `qwen-portal-auth`, `sglang`, `shared`, `test-utils`
- `thread-ownership`, `vllm`

### Skills (skills/)

- `blogwatcher`, `canvas`, `clawhub`, `coding-agent`, `discord`
- `gemini`, `gifgrep`, `github`, `goplaces`, `healthcheck`
- `himalaya`, `mcporter`, `model-usage`, `nano-pdf`, `node-connect`
- `notion`, `openai-image-gen`, `openai-whisper-api`, `sag`
- `session-logs`, `skill-creator`, `slack`, `summarize`
- `trello`, `video-frames`, `wacli`, `xurl`

### Other

- Admin UI (Lit 3, `ui/`)
- Mobile apps (iOS, Android, macOS — `apps/`)
- Docker configuration
- Build tooling (tsdown, oxlint, oxfmt)
- Documentation framework (Mintlify — `docs/`)

## What Was Stripped

### Channel Extensions (17 removed)

`irc`, `nostr`, `twitch`, `zalo`, `zalouser`, `line`, `matrix`, `feishu`, `tlon`, `synology-chat`, `mattermost`, `nextcloud-talk`, `bluebubbles`, `imessage`, `voice-call`, `signal`, `talk-voice`

### Skills (26 removed)

`1password`, `apple-notes`, `apple-reminders`, `bear-notes`, `blucli`, `bluebubbles`, `camsnap`, `eightctl`, `gh-issues`, `gog`, `imsg`, `obsidian`, `openhue`, `oracle`, `ordercli`, `peekaboo`, `songsee`, `sonoscli`, `spotify-player`, `things-mac`, `tmux`, `weather`, `openai-whisper` (local), `sherpa-onnx-tts`, `voice-call`, `nano-banana-pro`

### Other

- Swabble experimental directory
- Voice Wake / Talk Mode references
- Consumer-focused personal assistant identity (`.pi/` rebranded)

## What Will Be Built New

These components are NOT present in the fork and will be built from scratch:

1. **Orchestration Engine** — Task decomposition, capability routing, quality gates, priority queue
2. **Identity Cascade** — Agency Soul + Brand Soul + Campaign Context (YAML configs)
3. **Operational Config** — Org structure, approval chains, autonomy levels
4. **Knowledge Infrastructure** — Brand Vaults, Data Source Vaults, RAG per brand
5. **Memory System** — Campaign memory, decision logs, agency learning
6. **Model Router** — Multi-LLM selection, cost optimization, fallback chains
7. **Bundled Capabilities** — ContentForge, SEO, Ads, Creative, Analytics, Reporting, Client Comms, Sales Support, Strategy, AEO
8. **DMClawHub** — Community capability marketplace
9. **Agency Workspace UI** — Next.js 15 replacement for admin tasks
10. **Client Portal** — External-facing deliverable review interface

## Rebrand Summary

All references to `openclaw`/`OpenClaw`/`OPENCLAW` in source code, configs, and application files have been renamed to `dmclaw`/`DMClaw`/`DMCLAW`. Documentation files in `.ai-context/`, `.agent/`, and `AGENTS.md` intentionally retain OpenClaw references when discussing the upstream project.
