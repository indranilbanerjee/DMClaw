# DMClaw Vision

DMClaw explores an agent-native operating model for digital marketing.

The premise is that adding more agents does not create an organization. Useful autonomy needs context, authority, memory, quality standards, and a clear path back to an accountable person. DMClaw is an attempt to model those pieces as infrastructure.

## Current phase

The project is in **foundation and architecture**, not production readiness. Its current codebase is a reduced, one-way fork of OpenClaw that supplies gateway, channel, plugin, security, and runtime foundations. The marketing-specific operating layers remain proposed work unless the repository explicitly marks them as implemented.

The authoritative boundary is documented in [FORK_NOTES.md](FORK_NOTES.md). The proposed system is described in [DMClaw-Product-Architecture.md](DMClaw-Product-Architecture.md).

## Principles

- **Context before action.** Agency, brand, campaign, and task context must travel with the work.
- **Authority must be explicit.** Autonomy is configured per capability and consequence, not granted globally.
- **Capabilities over theatre.** Model real functions and contracts instead of giving agents decorative job titles.
- **Evidence stays inspectable.** Work should produce artifacts, decision records, and quality signals—not disappear into a chat log.
- **Humans remain accountable.** Automation can increase throughput without obscuring who approved a consequential action.
- **Open interfaces matter.** Models, tools, and connectors will change; the operating model should not depend on one vendor.

## Direction

The next layer to prove is identity and operational context: inheritance, overrides, approval rules, and the autonomy dial. Orchestration, knowledge infrastructure, memory, and bundled marketing capabilities follow only after that foundation works end to end.

This document describes direction, not a delivery promise or release schedule.
