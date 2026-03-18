import type { DMClawPluginApi } from "dmclaw/plugin-sdk/googlechat";
import { emptyPluginConfigSchema } from "dmclaw/plugin-sdk/googlechat";
import { googlechatDock, googlechatPlugin } from "./src/channel.js";
import { setGoogleChatRuntime } from "./src/runtime.js";

const plugin = {
  id: "googlechat",
  name: "Google Chat",
  description: "DMClaw Google Chat channel plugin",
  configSchema: emptyPluginConfigSchema(),
  register(api: DMClawPluginApi) {
    setGoogleChatRuntime(api.runtime);
    api.registerChannel({ plugin: googlechatPlugin, dock: googlechatDock });
  },
};

export default plugin;
