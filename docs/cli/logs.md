---
summary: "CLI reference for `dmclaw logs` (tail gateway logs via RPC)"
read_when:
  - You need to tail Gateway logs remotely (without SSH)
  - You want JSON log lines for tooling
title: "logs"
---

# `dmclaw logs`

Tail Gateway file logs over RPC (works in remote mode).

Related:

- Logging overview: [Logging](/logging)

## Examples

```bash
dmclaw logs
dmclaw logs --follow
dmclaw logs --json
dmclaw logs --limit 500
dmclaw logs --local-time
dmclaw logs --follow --local-time
```

Use `--local-time` to render timestamps in your local timezone.
