// Narrow plugin-sdk surface for the bundled diffs plugin.
// Keep this list additive and scoped to symbols used under extensions/diffs.

export type { DMClawConfig } from "../config/config.js";
export { resolvePreferredDMClawTmpDir } from "../infra/tmp-dmclaw-dir.js";
export type {
  AnyAgentTool,
  DMClawPluginApi,
  DMClawPluginConfigSchema,
  PluginLogger,
} from "../plugins/types.js";
