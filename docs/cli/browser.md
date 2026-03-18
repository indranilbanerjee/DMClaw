---
summary: "CLI reference for `dmclaw browser` (profiles, tabs, actions, extension relay)"
read_when:
  - You use `dmclaw browser` and want examples for common tasks
  - You want to control a browser running on another machine via a node host
  - You want to use the Chrome extension relay (attach/detach via toolbar button)
title: "browser"
---

# `dmclaw browser`

Manage DMClaw’s browser control server and run browser actions (tabs, snapshots, screenshots, navigation, clicks, typing).

Related:

- Browser tool + API: [Browser tool](/tools/browser)
- Chrome extension relay: [Chrome extension](/tools/chrome-extension)

## Common flags

- `--url <gatewayWsUrl>`: Gateway WebSocket URL (defaults to config).
- `--token <token>`: Gateway token (if required).
- `--timeout <ms>`: request timeout (ms).
- `--browser-profile <name>`: choose a browser profile (default from config).
- `--json`: machine-readable output (where supported).

## Quick start (local)

```bash
dmclaw browser profiles
dmclaw browser --browser-profile dmclaw start
dmclaw browser --browser-profile dmclaw open https://example.com
dmclaw browser --browser-profile dmclaw snapshot
```

## Profiles

Profiles are named browser routing configs. In practice:

- `dmclaw`: launches/attaches to a dedicated DMClaw-managed Chrome instance (isolated user data dir).
- `user`: controls your existing signed-in Chrome session via Chrome DevTools MCP.
- `chrome-relay`: controls your existing Chrome tab(s) via the Chrome extension relay.

```bash
dmclaw browser profiles
dmclaw browser create-profile --name work --color "#FF5A36"
dmclaw browser delete-profile --name work
```

Use a specific profile:

```bash
dmclaw browser --browser-profile work tabs
```

## Tabs

```bash
dmclaw browser tabs
dmclaw browser open https://docs.dmclaw.ai
dmclaw browser focus <targetId>
dmclaw browser close <targetId>
```

## Snapshot / screenshot / actions

Snapshot:

```bash
dmclaw browser snapshot
```

Screenshot:

```bash
dmclaw browser screenshot
```

Navigate/click/type (ref-based UI automation):

```bash
dmclaw browser navigate https://example.com
dmclaw browser click <ref>
dmclaw browser type <ref> "hello"
```

## Chrome extension relay (attach via toolbar button)

This mode lets the agent control an existing Chrome tab that you attach manually (it does not auto-attach).

Install the unpacked extension to a stable path:

```bash
dmclaw browser extension install
dmclaw browser extension path
```

Then Chrome → `chrome://extensions` → enable “Developer mode” → “Load unpacked” → select the printed folder.

Full guide: [Chrome extension](/tools/chrome-extension)

## Remote browser control (node host proxy)

If the Gateway runs on a different machine than the browser, run a **node host** on the machine that has Chrome/Brave/Edge/Chromium. The Gateway will proxy browser actions to that node (no separate browser control server required).

Use `gateway.nodes.browser.mode` to control auto-routing and `gateway.nodes.browser.node` to pin a specific node if multiple are connected.

Security + remote setup: [Browser tool](/tools/browser), [Remote access](/gateway/remote), [Tailscale](/gateway/tailscale), [Security](/gateway/security)
