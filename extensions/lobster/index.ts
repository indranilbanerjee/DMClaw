import type {
  AnyAgentTool,
  DMClawPluginApi,
  DMClawPluginToolFactory,
} from "dmclaw/plugin-sdk/lobster";
import { createLobsterTool } from "./src/lobster-tool.js";

export default function register(api: DMClawPluginApi) {
  api.registerTool(
    ((ctx) => {
      if (ctx.sandboxed) {
        return null;
      }
      return createLobsterTool(api) as AnyAgentTool;
    }) as DMClawPluginToolFactory,
    { optional: true },
  );
}
