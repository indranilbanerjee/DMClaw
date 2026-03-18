import { vi } from "vitest";
import { installChromeUserDataDirHooks } from "./chrome-user-data-dir.test-harness.js";

const chromeUserDataDir = { dir: "/tmp/dmclaw" };
installChromeUserDataDirHooks(chromeUserDataDir);

vi.mock("./chrome.js", () => ({
  isChromeCdpReady: vi.fn(async () => true),
  isChromeReachable: vi.fn(async () => true),
  launchDMClawChrome: vi.fn(async () => {
    throw new Error("unexpected launch");
  }),
  resolveDMClawUserDataDir: vi.fn(() => chromeUserDataDir.dir),
  stopDMClawChrome: vi.fn(async () => {}),
}));
