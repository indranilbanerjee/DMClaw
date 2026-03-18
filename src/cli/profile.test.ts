import path from "node:path";
import { describe, expect, it } from "vitest";
import { formatCliCommand } from "./command-format.js";
import { applyCliProfileEnv, parseCliProfileArgs } from "./profile.js";

describe("parseCliProfileArgs", () => {
  it("leaves gateway --dev for subcommands", () => {
    const res = parseCliProfileArgs([
      "node",
      "dmclaw",
      "gateway",
      "--dev",
      "--allow-unconfigured",
    ]);
    if (!res.ok) {
      throw new Error(res.error);
    }
    expect(res.profile).toBeNull();
    expect(res.argv).toEqual(["node", "dmclaw", "gateway", "--dev", "--allow-unconfigured"]);
  });

  it("still accepts global --dev before subcommand", () => {
    const res = parseCliProfileArgs(["node", "dmclaw", "--dev", "gateway"]);
    if (!res.ok) {
      throw new Error(res.error);
    }
    expect(res.profile).toBe("dev");
    expect(res.argv).toEqual(["node", "dmclaw", "gateway"]);
  });

  it("parses --profile value and strips it", () => {
    const res = parseCliProfileArgs(["node", "dmclaw", "--profile", "work", "status"]);
    if (!res.ok) {
      throw new Error(res.error);
    }
    expect(res.profile).toBe("work");
    expect(res.argv).toEqual(["node", "dmclaw", "status"]);
  });

  it("rejects missing profile value", () => {
    const res = parseCliProfileArgs(["node", "dmclaw", "--profile"]);
    expect(res.ok).toBe(false);
  });

  it.each([
    ["--dev first", ["node", "dmclaw", "--dev", "--profile", "work", "status"]],
    ["--profile first", ["node", "dmclaw", "--profile", "work", "--dev", "status"]],
  ])("rejects combining --dev with --profile (%s)", (_name, argv) => {
    const res = parseCliProfileArgs(argv);
    expect(res.ok).toBe(false);
  });
});

describe("applyCliProfileEnv", () => {
  it("fills env defaults for dev profile", () => {
    const env: Record<string, string | undefined> = {};
    applyCliProfileEnv({
      profile: "dev",
      env,
      homedir: () => "/home/peter",
    });
    const expectedStateDir = path.join(path.resolve("/home/peter"), ".dmclaw-dev");
    expect(env.DMCLAW_PROFILE).toBe("dev");
    expect(env.DMCLAW_STATE_DIR).toBe(expectedStateDir);
    expect(env.DMCLAW_CONFIG_PATH).toBe(path.join(expectedStateDir, "dmclaw.json"));
    expect(env.DMCLAW_GATEWAY_PORT).toBe("19001");
  });

  it("does not override explicit env values", () => {
    const env: Record<string, string | undefined> = {
      DMCLAW_STATE_DIR: "/custom",
      DMCLAW_GATEWAY_PORT: "19099",
    };
    applyCliProfileEnv({
      profile: "dev",
      env,
      homedir: () => "/home/peter",
    });
    expect(env.DMCLAW_STATE_DIR).toBe("/custom");
    expect(env.DMCLAW_GATEWAY_PORT).toBe("19099");
    expect(env.DMCLAW_CONFIG_PATH).toBe(path.join("/custom", "dmclaw.json"));
  });

  it("uses DMCLAW_HOME when deriving profile state dir", () => {
    const env: Record<string, string | undefined> = {
      DMCLAW_HOME: "/srv/dmclaw-home",
      HOME: "/home/other",
    };
    applyCliProfileEnv({
      profile: "work",
      env,
      homedir: () => "/home/fallback",
    });

    const resolvedHome = path.resolve("/srv/dmclaw-home");
    expect(env.DMCLAW_STATE_DIR).toBe(path.join(resolvedHome, ".dmclaw-work"));
    expect(env.DMCLAW_CONFIG_PATH).toBe(
      path.join(resolvedHome, ".dmclaw-work", "dmclaw.json"),
    );
  });
});

describe("formatCliCommand", () => {
  it.each([
    {
      name: "no profile is set",
      cmd: "dmclaw doctor --fix",
      env: {},
      expected: "dmclaw doctor --fix",
    },
    {
      name: "profile is default",
      cmd: "dmclaw doctor --fix",
      env: { DMCLAW_PROFILE: "default" },
      expected: "dmclaw doctor --fix",
    },
    {
      name: "profile is Default (case-insensitive)",
      cmd: "dmclaw doctor --fix",
      env: { DMCLAW_PROFILE: "Default" },
      expected: "dmclaw doctor --fix",
    },
    {
      name: "profile is invalid",
      cmd: "dmclaw doctor --fix",
      env: { DMCLAW_PROFILE: "bad profile" },
      expected: "dmclaw doctor --fix",
    },
    {
      name: "--profile is already present",
      cmd: "dmclaw --profile work doctor --fix",
      env: { DMCLAW_PROFILE: "work" },
      expected: "dmclaw --profile work doctor --fix",
    },
    {
      name: "--dev is already present",
      cmd: "dmclaw --dev doctor",
      env: { DMCLAW_PROFILE: "dev" },
      expected: "dmclaw --dev doctor",
    },
  ])("returns command unchanged when $name", ({ cmd, env, expected }) => {
    expect(formatCliCommand(cmd, env)).toBe(expected);
  });

  it("inserts --profile flag when profile is set", () => {
    expect(formatCliCommand("dmclaw doctor --fix", { DMCLAW_PROFILE: "work" })).toBe(
      "dmclaw --profile work doctor --fix",
    );
  });

  it("trims whitespace from profile", () => {
    expect(formatCliCommand("dmclaw doctor --fix", { DMCLAW_PROFILE: "  jbdmclaw  " })).toBe(
      "dmclaw --profile jbdmclaw doctor --fix",
    );
  });

  it("handles command with no args after dmclaw", () => {
    expect(formatCliCommand("dmclaw", { DMCLAW_PROFILE: "test" })).toBe(
      "dmclaw --profile test",
    );
  });

  it("handles pnpm wrapper", () => {
    expect(formatCliCommand("pnpm dmclaw doctor", { DMCLAW_PROFILE: "work" })).toBe(
      "pnpm dmclaw --profile work doctor",
    );
  });
});
