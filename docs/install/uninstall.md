---
summary: "Uninstall DMClaw completely (CLI, service, state, workspace)"
read_when:
  - You want to remove DMClaw from a machine
  - The gateway service is still running after uninstall
title: "Uninstall"
---

# Uninstall

Two paths:

- **Easy path** if `dmclaw` is still installed.
- **Manual service removal** if the CLI is gone but the service is still running.

## Easy path (CLI still installed)

Recommended: use the built-in uninstaller:

```bash
dmclaw uninstall
```

Non-interactive (automation / npx):

```bash
dmclaw uninstall --all --yes --non-interactive
npx -y dmclaw uninstall --all --yes --non-interactive
```

Manual steps (same result):

1. Stop the gateway service:

```bash
dmclaw gateway stop
```

2. Uninstall the gateway service (launchd/systemd/schtasks):

```bash
dmclaw gateway uninstall
```

3. Delete state + config:

```bash
rm -rf "${DMCLAW_STATE_DIR:-$HOME/.dmclaw}"
```

If you set `DMCLAW_CONFIG_PATH` to a custom location outside the state dir, delete that file too.

4. Delete your workspace (optional, removes agent files):

```bash
rm -rf ~/.dmclaw/workspace
```

5. Remove the CLI install (pick the one you used):

```bash
npm rm -g dmclaw
pnpm remove -g dmclaw
bun remove -g dmclaw
```

6. If you installed the macOS app:

```bash
rm -rf /Applications/DMClaw.app
```

Notes:

- If you used profiles (`--profile` / `DMCLAW_PROFILE`), repeat step 3 for each state dir (defaults are `~/.dmclaw-<profile>`).
- In remote mode, the state dir lives on the **gateway host**, so run steps 1-4 there too.

## Manual service removal (CLI not installed)

Use this if the gateway service keeps running but `dmclaw` is missing.

### macOS (launchd)

Default label is `ai.dmclaw.gateway` (or `ai.dmclaw.<profile>`; legacy `com.dmclaw.*` may still exist):

```bash
launchctl bootout gui/$UID/ai.dmclaw.gateway
rm -f ~/Library/LaunchAgents/ai.dmclaw.gateway.plist
```

If you used a profile, replace the label and plist name with `ai.dmclaw.<profile>`. Remove any legacy `com.dmclaw.*` plists if present.

### Linux (systemd user unit)

Default unit name is `dmclaw-gateway.service` (or `dmclaw-gateway-<profile>.service`):

```bash
systemctl --user disable --now dmclaw-gateway.service
rm -f ~/.config/systemd/user/dmclaw-gateway.service
systemctl --user daemon-reload
```

### Windows (Scheduled Task)

Default task name is `DMClaw Gateway` (or `DMClaw Gateway (<profile>)`).
The task script lives under your state dir.

```powershell
schtasks /Delete /F /TN "DMClaw Gateway"
Remove-Item -Force "$env:USERPROFILE\.dmclaw\gateway.cmd"
```

If you used a profile, delete the matching task name and `~\.dmclaw-<profile>\gateway.cmd`.

## Normal install vs source checkout

### Normal install (install.sh / npm / pnpm / bun)

If you used `https://dmclaw.ai/install.sh` or `install.ps1`, the CLI was installed with `npm install -g dmclaw@latest`.
Remove it with `npm rm -g dmclaw` (or `pnpm remove -g` / `bun remove -g` if you installed that way).

### Source checkout (git clone)

If you run from a repo checkout (`git clone` + `dmclaw ...` / `bun run dmclaw ...`):

1. Uninstall the gateway service **before** deleting the repo (use the easy path above or manual service removal).
2. Delete the repo directory.
3. Remove state + workspace as shown above.
