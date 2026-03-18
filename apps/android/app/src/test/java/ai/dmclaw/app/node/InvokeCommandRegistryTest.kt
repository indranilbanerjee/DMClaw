package ai.dmclaw.app.node

import ai.dmclaw.app.protocol.DMClawCalendarCommand
import ai.dmclaw.app.protocol.DMClawCameraCommand
import ai.dmclaw.app.protocol.DMClawCapability
import ai.dmclaw.app.protocol.DMClawContactsCommand
import ai.dmclaw.app.protocol.DMClawDeviceCommand
import ai.dmclaw.app.protocol.DMClawLocationCommand
import ai.dmclaw.app.protocol.DMClawMotionCommand
import ai.dmclaw.app.protocol.DMClawNotificationsCommand
import ai.dmclaw.app.protocol.DMClawPhotosCommand
import ai.dmclaw.app.protocol.DMClawSmsCommand
import ai.dmclaw.app.protocol.DMClawSystemCommand
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class InvokeCommandRegistryTest {
  private val coreCapabilities =
    setOf(
      DMClawCapability.Canvas.rawValue,
      DMClawCapability.Device.rawValue,
      DMClawCapability.Notifications.rawValue,
      DMClawCapability.System.rawValue,
      DMClawCapability.Photos.rawValue,
      DMClawCapability.Contacts.rawValue,
      DMClawCapability.Calendar.rawValue,
    )

  private val optionalCapabilities =
    setOf(
      DMClawCapability.Camera.rawValue,
      DMClawCapability.Location.rawValue,
      DMClawCapability.Sms.rawValue,
      DMClawCapability.VoiceWake.rawValue,
      DMClawCapability.Motion.rawValue,
    )

  private val coreCommands =
    setOf(
      DMClawDeviceCommand.Status.rawValue,
      DMClawDeviceCommand.Info.rawValue,
      DMClawDeviceCommand.Permissions.rawValue,
      DMClawDeviceCommand.Health.rawValue,
      DMClawNotificationsCommand.List.rawValue,
      DMClawNotificationsCommand.Actions.rawValue,
      DMClawSystemCommand.Notify.rawValue,
      DMClawPhotosCommand.Latest.rawValue,
      DMClawContactsCommand.Search.rawValue,
      DMClawContactsCommand.Add.rawValue,
      DMClawCalendarCommand.Events.rawValue,
      DMClawCalendarCommand.Add.rawValue,
    )

  private val optionalCommands =
    setOf(
      DMClawCameraCommand.Snap.rawValue,
      DMClawCameraCommand.Clip.rawValue,
      DMClawCameraCommand.List.rawValue,
      DMClawLocationCommand.Get.rawValue,
      DMClawMotionCommand.Activity.rawValue,
      DMClawMotionCommand.Pedometer.rawValue,
      DMClawSmsCommand.Send.rawValue,
    )

  private val debugCommands = setOf("debug.logs", "debug.ed25519")

  @Test
  fun advertisedCapabilities_respectsFeatureAvailability() {
    val capabilities = InvokeCommandRegistry.advertisedCapabilities(defaultFlags())

    assertContainsAll(capabilities, coreCapabilities)
    assertMissingAll(capabilities, optionalCapabilities)
  }

  @Test
  fun advertisedCapabilities_includesFeatureCapabilitiesWhenEnabled() {
    val capabilities =
      InvokeCommandRegistry.advertisedCapabilities(
        defaultFlags(
          cameraEnabled = true,
          locationEnabled = true,
          smsAvailable = true,
          voiceWakeEnabled = true,
          motionActivityAvailable = true,
          motionPedometerAvailable = true,
        ),
      )

    assertContainsAll(capabilities, coreCapabilities + optionalCapabilities)
  }

  @Test
  fun advertisedCommands_respectsFeatureAvailability() {
    val commands = InvokeCommandRegistry.advertisedCommands(defaultFlags())

    assertContainsAll(commands, coreCommands)
    assertMissingAll(commands, optionalCommands + debugCommands)
  }

  @Test
  fun advertisedCommands_includesFeatureCommandsWhenEnabled() {
    val commands =
      InvokeCommandRegistry.advertisedCommands(
        defaultFlags(
          cameraEnabled = true,
          locationEnabled = true,
          smsAvailable = true,
          motionActivityAvailable = true,
          motionPedometerAvailable = true,
          debugBuild = true,
        ),
      )

    assertContainsAll(commands, coreCommands + optionalCommands + debugCommands)
  }

  @Test
  fun advertisedCommands_onlyIncludesSupportedMotionCommands() {
    val commands =
      InvokeCommandRegistry.advertisedCommands(
        NodeRuntimeFlags(
          cameraEnabled = false,
          locationEnabled = false,
          smsAvailable = false,
          voiceWakeEnabled = false,
          motionActivityAvailable = true,
          motionPedometerAvailable = false,
          debugBuild = false,
        ),
      )

    assertTrue(commands.contains(DMClawMotionCommand.Activity.rawValue))
    assertFalse(commands.contains(DMClawMotionCommand.Pedometer.rawValue))
  }

  private fun defaultFlags(
    cameraEnabled: Boolean = false,
    locationEnabled: Boolean = false,
    smsAvailable: Boolean = false,
    voiceWakeEnabled: Boolean = false,
    motionActivityAvailable: Boolean = false,
    motionPedometerAvailable: Boolean = false,
    debugBuild: Boolean = false,
  ): NodeRuntimeFlags =
    NodeRuntimeFlags(
      cameraEnabled = cameraEnabled,
      locationEnabled = locationEnabled,
      smsAvailable = smsAvailable,
      voiceWakeEnabled = voiceWakeEnabled,
      motionActivityAvailable = motionActivityAvailable,
      motionPedometerAvailable = motionPedometerAvailable,
      debugBuild = debugBuild,
    )

  private fun assertContainsAll(actual: List<String>, expected: Set<String>) {
    expected.forEach { value -> assertTrue(actual.contains(value)) }
  }

  private fun assertMissingAll(actual: List<String>, forbidden: Set<String>) {
    forbidden.forEach { value -> assertFalse(actual.contains(value)) }
  }
}
