import { createPluginRuntimeStore } from "dmclaw/plugin-sdk/compat";
import type { PluginRuntime } from "dmclaw/plugin-sdk/telegram";

const { setRuntime: setTelegramRuntime, getRuntime: getTelegramRuntime } =
  createPluginRuntimeStore<PluginRuntime>("Telegram runtime not initialized");
export { getTelegramRuntime, setTelegramRuntime };
