import type { DMClawConfig } from "./config.js";

export function ensurePluginAllowlisted(cfg: DMClawConfig, pluginId: string): DMClawConfig {
  const allow = cfg.plugins?.allow;
  if (!Array.isArray(allow) || allow.includes(pluginId)) {
    return cfg;
  }
  return {
    ...cfg,
    plugins: {
      ...cfg.plugins,
      allow: [...allow, pluginId],
    },
  };
}
