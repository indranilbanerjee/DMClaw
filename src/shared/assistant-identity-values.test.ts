import { describe, expect, it } from "vitest";
import { coerceIdentityValue } from "./assistant-identity-values.js";

describe("shared/assistant-identity-values", () => {
  it("returns undefined for missing or blank values", () => {
    expect(coerceIdentityValue(undefined, 10)).toBeUndefined();
    expect(coerceIdentityValue("   ", 10)).toBeUndefined();
    expect(coerceIdentityValue(42 as unknown as string, 10)).toBeUndefined();
  });

  it("trims values and preserves strings within the limit", () => {
    expect(coerceIdentityValue("  DMClaw  ", 20)).toBe("DMClaw");
    expect(coerceIdentityValue("  DMClaw  ", 8)).toBe("DMClaw");
  });

  it("truncates overlong trimmed values at the exact limit", () => {
    expect(coerceIdentityValue("  DMClaw Assistant  ", 8)).toBe("DMClaw");
  });

  it("returns an empty string when truncating to a zero-length limit", () => {
    expect(coerceIdentityValue("  DMClaw  ", 0)).toBe("");
    expect(coerceIdentityValue("  DMClaw  ", -1)).toBe("OpenCla");
  });
});
