---
summary: "CLI reference for `dmclaw reset` (reset local state/config)"
read_when:
  - You want to wipe local state while keeping the CLI installed
  - You want a dry-run of what would be removed
title: "reset"
---

# `dmclaw reset`

Reset local config/state (keeps the CLI installed).

```bash
dmclaw backup create
dmclaw reset
dmclaw reset --dry-run
dmclaw reset --scope config+creds+sessions --yes --non-interactive
```

Run `dmclaw backup create` first if you want a restorable snapshot before removing local state.
