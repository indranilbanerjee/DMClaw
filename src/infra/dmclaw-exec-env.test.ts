import { describe, expect, it } from "vitest";
import {
  ensureDMClawExecMarkerOnProcess,
  markDMClawExecEnv,
  DMCLAW_CLI_ENV_VALUE,
  DMCLAW_CLI_ENV_VAR,
} from "./dmclaw-exec-env.js";

describe("markDMClawExecEnv", () => {
  it("returns a cloned env object with the exec marker set", () => {
    const env = { PATH: "/usr/bin", DMCLAW_CLI: "0" };
    const marked = markDMClawExecEnv(env);

    expect(marked).toEqual({
      PATH: "/usr/bin",
      DMCLAW_CLI: DMCLAW_CLI_ENV_VALUE,
    });
    expect(marked).not.toBe(env);
    expect(env.DMCLAW_CLI).toBe("0");
  });
});

describe("ensureDMClawExecMarkerOnProcess", () => {
  it("mutates and returns the provided process env", () => {
    const env: NodeJS.ProcessEnv = { PATH: "/usr/bin" };

    expect(ensureDMClawExecMarkerOnProcess(env)).toBe(env);
    expect(env[DMCLAW_CLI_ENV_VAR]).toBe(DMCLAW_CLI_ENV_VALUE);
  });

  it("defaults to mutating process.env when no env object is provided", () => {
    const previous = process.env[DMCLAW_CLI_ENV_VAR];
    delete process.env[DMCLAW_CLI_ENV_VAR];

    try {
      expect(ensureDMClawExecMarkerOnProcess()).toBe(process.env);
      expect(process.env[DMCLAW_CLI_ENV_VAR]).toBe(DMCLAW_CLI_ENV_VALUE);
    } finally {
      if (previous === undefined) {
        delete process.env[DMCLAW_CLI_ENV_VAR];
      } else {
        process.env[DMCLAW_CLI_ENV_VAR] = previous;
      }
    }
  });
});
