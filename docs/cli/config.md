---
summary: "CLI reference for `dmclaw config` (get/set/unset/file/validate)"
read_when:
  - You want to read or edit config non-interactively
title: "config"
---

# `dmclaw config`

Config helpers: get/set/unset/validate values by path and print the active
config file. Run without a subcommand to open
the configure wizard (same as `dmclaw configure`).

## Examples

```bash
dmclaw config file
dmclaw config get browser.executablePath
dmclaw config set browser.executablePath "/usr/bin/google-chrome"
dmclaw config set agents.defaults.heartbeat.every "2h"
dmclaw config set agents.list[0].tools.exec.node "node-id-or-name"
dmclaw config unset tools.web.search.apiKey
dmclaw config validate
dmclaw config validate --json
```

## Paths

Paths use dot or bracket notation:

```bash
dmclaw config get agents.defaults.workspace
dmclaw config get agents.list[0].id
```

Use the agent list index to target a specific agent:

```bash
dmclaw config get agents.list
dmclaw config set agents.list[1].tools.exec.node "node-id-or-name"
```

## Values

Values are parsed as JSON5 when possible; otherwise they are treated as strings.
Use `--strict-json` to require JSON5 parsing. `--json` remains supported as a legacy alias.

```bash
dmclaw config set agents.defaults.heartbeat.every "0m"
dmclaw config set gateway.port 19001 --strict-json
dmclaw config set channels.whatsapp.groups '["*"]' --strict-json
```

## Subcommands

- `config file`: Print the active config file path (resolved from `DMCLAW_CONFIG_PATH` or default location).

Restart the gateway after edits.

## Validate

Validate the current config against the active schema without starting the
gateway.

```bash
dmclaw config validate
dmclaw config validate --json
```
