import Foundation

// Stable identifier used for both the macOS LaunchAgent label and Nix-managed defaults suite.
// nix-dmclaw writes app defaults into this suite to survive app bundle identifier churn.
let launchdLabel = "ai.dmclaw.mac"
let gatewayLaunchdLabel = "ai.dmclaw.gateway"
let onboardingVersionKey = "dmclaw.onboardingVersion"
let onboardingSeenKey = "dmclaw.onboardingSeen"
let currentOnboardingVersion = 7
let pauseDefaultsKey = "dmclaw.pauseEnabled"
let iconAnimationsEnabledKey = "dmclaw.iconAnimationsEnabled"
let swabbleEnabledKey = "dmclaw.swabbleEnabled"
let swabbleTriggersKey = "dmclaw.swabbleTriggers"
let voiceWakeTriggerChimeKey = "dmclaw.voiceWakeTriggerChime"
let voiceWakeSendChimeKey = "dmclaw.voiceWakeSendChime"
let showDockIconKey = "dmclaw.showDockIcon"
let defaultVoiceWakeTriggers = ["dmclaw"]
let voiceWakeMaxWords = 32
let voiceWakeMaxWordLength = 64
let voiceWakeMicKey = "dmclaw.voiceWakeMicID"
let voiceWakeMicNameKey = "dmclaw.voiceWakeMicName"
let voiceWakeLocaleKey = "dmclaw.voiceWakeLocaleID"
let voiceWakeAdditionalLocalesKey = "dmclaw.voiceWakeAdditionalLocaleIDs"
let voicePushToTalkEnabledKey = "dmclaw.voicePushToTalkEnabled"
let talkEnabledKey = "dmclaw.talkEnabled"
let iconOverrideKey = "dmclaw.iconOverride"
let connectionModeKey = "dmclaw.connectionMode"
let remoteTargetKey = "dmclaw.remoteTarget"
let remoteIdentityKey = "dmclaw.remoteIdentity"
let remoteProjectRootKey = "dmclaw.remoteProjectRoot"
let remoteCliPathKey = "dmclaw.remoteCliPath"
let canvasEnabledKey = "dmclaw.canvasEnabled"
let cameraEnabledKey = "dmclaw.cameraEnabled"
let systemRunPolicyKey = "dmclaw.systemRunPolicy"
let systemRunAllowlistKey = "dmclaw.systemRunAllowlist"
let systemRunEnabledKey = "dmclaw.systemRunEnabled"
let locationModeKey = "dmclaw.locationMode"
let locationPreciseKey = "dmclaw.locationPreciseEnabled"
let peekabooBridgeEnabledKey = "dmclaw.peekabooBridgeEnabled"
let deepLinkKeyKey = "dmclaw.deepLinkKey"
let modelCatalogPathKey = "dmclaw.modelCatalogPath"
let modelCatalogReloadKey = "dmclaw.modelCatalogReload"
let cliInstallPromptedVersionKey = "dmclaw.cliInstallPromptedVersion"
let heartbeatsEnabledKey = "dmclaw.heartbeatsEnabled"
let debugPaneEnabledKey = "dmclaw.debugPaneEnabled"
let debugFileLogEnabledKey = "dmclaw.debug.fileLogEnabled"
let appLogLevelKey = "dmclaw.debug.appLogLevel"
let voiceWakeSupported: Bool = ProcessInfo.processInfo.operatingSystemVersion.majorVersion >= 26
