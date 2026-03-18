export const DMCLAW_CLI_ENV_VAR = "DMCLAW_CLI";
export const DMCLAW_CLI_ENV_VALUE = "1";

export function markDMClawExecEnv<T extends Record<string, string | undefined>>(env: T): T {
  return {
    ...env,
    [DMCLAW_CLI_ENV_VAR]: DMCLAW_CLI_ENV_VALUE,
  };
}

export function ensureDMClawExecMarkerOnProcess(
  env: NodeJS.ProcessEnv = process.env,
): NodeJS.ProcessEnv {
  env[DMCLAW_CLI_ENV_VAR] = DMCLAW_CLI_ENV_VALUE;
  return env;
}
