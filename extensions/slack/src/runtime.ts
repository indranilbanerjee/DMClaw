import { createPluginRuntimeStore } from "dmclaw/plugin-sdk/compat";
import type { PluginRuntime } from "dmclaw/plugin-sdk/slack";

const { setRuntime: setSlackRuntime, getRuntime: getSlackRuntime } =
  createPluginRuntimeStore<PluginRuntime>("Slack runtime not initialized");
export { getSlackRuntime, setSlackRuntime };
