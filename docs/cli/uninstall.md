---
summary: "CLI reference for `dmclaw uninstall` (remove gateway service + local data)"
read_when:
  - You want to remove the gateway service and/or local state
  - You want a dry-run first
title: "uninstall"
---

# `dmclaw uninstall`

Uninstall the gateway service + local data (CLI remains).

```bash
dmclaw backup create
dmclaw uninstall
dmclaw uninstall --all --yes
dmclaw uninstall --dry-run
```

Run `dmclaw backup create` first if you want a restorable snapshot before removing state or workspaces.
