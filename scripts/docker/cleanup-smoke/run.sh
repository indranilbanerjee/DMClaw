#!/usr/bin/env bash
set -euo pipefail

cd /repo

export DMCLAW_STATE_DIR="/tmp/dmclaw-test"
export DMCLAW_CONFIG_PATH="${DMCLAW_STATE_DIR}/dmclaw.json"

echo "==> Build"
pnpm build

echo "==> Seed state"
mkdir -p "${DMCLAW_STATE_DIR}/credentials"
mkdir -p "${DMCLAW_STATE_DIR}/agents/main/sessions"
echo '{}' >"${DMCLAW_CONFIG_PATH}"
echo 'creds' >"${DMCLAW_STATE_DIR}/credentials/marker.txt"
echo 'session' >"${DMCLAW_STATE_DIR}/agents/main/sessions/sessions.json"

echo "==> Reset (config+creds+sessions)"
pnpm dmclaw reset --scope config+creds+sessions --yes --non-interactive

test ! -f "${DMCLAW_CONFIG_PATH}"
test ! -d "${DMCLAW_STATE_DIR}/credentials"
test ! -d "${DMCLAW_STATE_DIR}/agents/main/sessions"

echo "==> Recreate minimal config"
mkdir -p "${DMCLAW_STATE_DIR}/credentials"
echo '{}' >"${DMCLAW_CONFIG_PATH}"

echo "==> Uninstall (state only)"
pnpm dmclaw uninstall --state --yes --non-interactive

test ! -d "${DMCLAW_STATE_DIR}"

echo "OK"
