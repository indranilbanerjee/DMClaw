import { describe, expect, it } from "vitest";
import { buildPlatformRuntimeLogHints, buildPlatformServiceStartHints } from "./runtime-hints.js";

describe("buildPlatformRuntimeLogHints", () => {
  it("renders launchd log hints on darwin", () => {
    expect(
      buildPlatformRuntimeLogHints({
        platform: "darwin",
        env: {
          DMCLAW_STATE_DIR: "/tmp/dmclaw-state",
          DMCLAW_LOG_PREFIX: "gateway",
        },
        systemdServiceName: "dmclaw-gateway",
        windowsTaskName: "DMClaw Gateway",
      }),
    ).toEqual([
      "Launchd stdout (if installed): /tmp/dmclaw-state/logs/gateway.log",
      "Launchd stderr (if installed): /tmp/dmclaw-state/logs/gateway.err.log",
    ]);
  });

  it("renders systemd and windows hints by platform", () => {
    expect(
      buildPlatformRuntimeLogHints({
        platform: "linux",
        systemdServiceName: "dmclaw-gateway",
        windowsTaskName: "DMClaw Gateway",
      }),
    ).toEqual(["Logs: journalctl --user -u dmclaw-gateway.service -n 200 --no-pager"]);
    expect(
      buildPlatformRuntimeLogHints({
        platform: "win32",
        systemdServiceName: "dmclaw-gateway",
        windowsTaskName: "DMClaw Gateway",
      }),
    ).toEqual(['Logs: schtasks /Query /TN "DMClaw Gateway" /V /FO LIST']);
  });
});

describe("buildPlatformServiceStartHints", () => {
  it("builds platform-specific service start hints", () => {
    expect(
      buildPlatformServiceStartHints({
        platform: "darwin",
        installCommand: "dmclaw gateway install",
        startCommand: "dmclaw gateway",
        launchAgentPlistPath: "~/Library/LaunchAgents/com.dmclaw.gateway.plist",
        systemdServiceName: "dmclaw-gateway",
        windowsTaskName: "DMClaw Gateway",
      }),
    ).toEqual([
      "dmclaw gateway install",
      "dmclaw gateway",
      "launchctl bootstrap gui/$UID ~/Library/LaunchAgents/com.dmclaw.gateway.plist",
    ]);
    expect(
      buildPlatformServiceStartHints({
        platform: "linux",
        installCommand: "dmclaw gateway install",
        startCommand: "dmclaw gateway",
        launchAgentPlistPath: "~/Library/LaunchAgents/com.dmclaw.gateway.plist",
        systemdServiceName: "dmclaw-gateway",
        windowsTaskName: "DMClaw Gateway",
      }),
    ).toEqual([
      "dmclaw gateway install",
      "dmclaw gateway",
      "systemctl --user start dmclaw-gateway.service",
    ]);
  });
});
