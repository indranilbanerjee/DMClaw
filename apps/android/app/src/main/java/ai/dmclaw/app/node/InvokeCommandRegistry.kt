package ai.dmclaw.app.node

import ai.dmclaw.app.protocol.DMClawCalendarCommand
import ai.dmclaw.app.protocol.DMClawCanvasA2UICommand
import ai.dmclaw.app.protocol.DMClawCanvasCommand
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

data class NodeRuntimeFlags(
  val cameraEnabled: Boolean,
  val locationEnabled: Boolean,
  val smsAvailable: Boolean,
  val voiceWakeEnabled: Boolean,
  val motionActivityAvailable: Boolean,
  val motionPedometerAvailable: Boolean,
  val debugBuild: Boolean,
)

enum class InvokeCommandAvailability {
  Always,
  CameraEnabled,
  LocationEnabled,
  SmsAvailable,
  MotionActivityAvailable,
  MotionPedometerAvailable,
  DebugBuild,
}

enum class NodeCapabilityAvailability {
  Always,
  CameraEnabled,
  LocationEnabled,
  SmsAvailable,
  VoiceWakeEnabled,
  MotionAvailable,
}

data class NodeCapabilitySpec(
  val name: String,
  val availability: NodeCapabilityAvailability = NodeCapabilityAvailability.Always,
)

data class InvokeCommandSpec(
  val name: String,
  val requiresForeground: Boolean = false,
  val availability: InvokeCommandAvailability = InvokeCommandAvailability.Always,
)

object InvokeCommandRegistry {
  val capabilityManifest: List<NodeCapabilitySpec> =
    listOf(
      NodeCapabilitySpec(name = DMClawCapability.Canvas.rawValue),
      NodeCapabilitySpec(name = DMClawCapability.Device.rawValue),
      NodeCapabilitySpec(name = DMClawCapability.Notifications.rawValue),
      NodeCapabilitySpec(name = DMClawCapability.System.rawValue),
      NodeCapabilitySpec(
        name = DMClawCapability.Camera.rawValue,
        availability = NodeCapabilityAvailability.CameraEnabled,
      ),
      NodeCapabilitySpec(
        name = DMClawCapability.Sms.rawValue,
        availability = NodeCapabilityAvailability.SmsAvailable,
      ),
      NodeCapabilitySpec(
        name = DMClawCapability.VoiceWake.rawValue,
        availability = NodeCapabilityAvailability.VoiceWakeEnabled,
      ),
      NodeCapabilitySpec(
        name = DMClawCapability.Location.rawValue,
        availability = NodeCapabilityAvailability.LocationEnabled,
      ),
      NodeCapabilitySpec(name = DMClawCapability.Photos.rawValue),
      NodeCapabilitySpec(name = DMClawCapability.Contacts.rawValue),
      NodeCapabilitySpec(name = DMClawCapability.Calendar.rawValue),
      NodeCapabilitySpec(
        name = DMClawCapability.Motion.rawValue,
        availability = NodeCapabilityAvailability.MotionAvailable,
      ),
    )

  val all: List<InvokeCommandSpec> =
    listOf(
      InvokeCommandSpec(
        name = DMClawCanvasCommand.Present.rawValue,
        requiresForeground = true,
      ),
      InvokeCommandSpec(
        name = DMClawCanvasCommand.Hide.rawValue,
        requiresForeground = true,
      ),
      InvokeCommandSpec(
        name = DMClawCanvasCommand.Navigate.rawValue,
        requiresForeground = true,
      ),
      InvokeCommandSpec(
        name = DMClawCanvasCommand.Eval.rawValue,
        requiresForeground = true,
      ),
      InvokeCommandSpec(
        name = DMClawCanvasCommand.Snapshot.rawValue,
        requiresForeground = true,
      ),
      InvokeCommandSpec(
        name = DMClawCanvasA2UICommand.Push.rawValue,
        requiresForeground = true,
      ),
      InvokeCommandSpec(
        name = DMClawCanvasA2UICommand.PushJSONL.rawValue,
        requiresForeground = true,
      ),
      InvokeCommandSpec(
        name = DMClawCanvasA2UICommand.Reset.rawValue,
        requiresForeground = true,
      ),
      InvokeCommandSpec(
        name = DMClawSystemCommand.Notify.rawValue,
      ),
      InvokeCommandSpec(
        name = DMClawCameraCommand.List.rawValue,
        requiresForeground = true,
        availability = InvokeCommandAvailability.CameraEnabled,
      ),
      InvokeCommandSpec(
        name = DMClawCameraCommand.Snap.rawValue,
        requiresForeground = true,
        availability = InvokeCommandAvailability.CameraEnabled,
      ),
      InvokeCommandSpec(
        name = DMClawCameraCommand.Clip.rawValue,
        requiresForeground = true,
        availability = InvokeCommandAvailability.CameraEnabled,
      ),
      InvokeCommandSpec(
        name = DMClawLocationCommand.Get.rawValue,
        availability = InvokeCommandAvailability.LocationEnabled,
      ),
      InvokeCommandSpec(
        name = DMClawDeviceCommand.Status.rawValue,
      ),
      InvokeCommandSpec(
        name = DMClawDeviceCommand.Info.rawValue,
      ),
      InvokeCommandSpec(
        name = DMClawDeviceCommand.Permissions.rawValue,
      ),
      InvokeCommandSpec(
        name = DMClawDeviceCommand.Health.rawValue,
      ),
      InvokeCommandSpec(
        name = DMClawNotificationsCommand.List.rawValue,
      ),
      InvokeCommandSpec(
        name = DMClawNotificationsCommand.Actions.rawValue,
      ),
      InvokeCommandSpec(
        name = DMClawPhotosCommand.Latest.rawValue,
      ),
      InvokeCommandSpec(
        name = DMClawContactsCommand.Search.rawValue,
      ),
      InvokeCommandSpec(
        name = DMClawContactsCommand.Add.rawValue,
      ),
      InvokeCommandSpec(
        name = DMClawCalendarCommand.Events.rawValue,
      ),
      InvokeCommandSpec(
        name = DMClawCalendarCommand.Add.rawValue,
      ),
      InvokeCommandSpec(
        name = DMClawMotionCommand.Activity.rawValue,
        availability = InvokeCommandAvailability.MotionActivityAvailable,
      ),
      InvokeCommandSpec(
        name = DMClawMotionCommand.Pedometer.rawValue,
        availability = InvokeCommandAvailability.MotionPedometerAvailable,
      ),
      InvokeCommandSpec(
        name = DMClawSmsCommand.Send.rawValue,
        availability = InvokeCommandAvailability.SmsAvailable,
      ),
      InvokeCommandSpec(
        name = "debug.logs",
        availability = InvokeCommandAvailability.DebugBuild,
      ),
      InvokeCommandSpec(
        name = "debug.ed25519",
        availability = InvokeCommandAvailability.DebugBuild,
      ),
    )

  private val byNameInternal: Map<String, InvokeCommandSpec> = all.associateBy { it.name }

  fun find(command: String): InvokeCommandSpec? = byNameInternal[command]

  fun advertisedCapabilities(flags: NodeRuntimeFlags): List<String> {
    return capabilityManifest
      .filter { spec ->
        when (spec.availability) {
          NodeCapabilityAvailability.Always -> true
          NodeCapabilityAvailability.CameraEnabled -> flags.cameraEnabled
          NodeCapabilityAvailability.LocationEnabled -> flags.locationEnabled
          NodeCapabilityAvailability.SmsAvailable -> flags.smsAvailable
          NodeCapabilityAvailability.VoiceWakeEnabled -> flags.voiceWakeEnabled
          NodeCapabilityAvailability.MotionAvailable -> flags.motionActivityAvailable || flags.motionPedometerAvailable
        }
      }
      .map { it.name }
  }

  fun advertisedCommands(flags: NodeRuntimeFlags): List<String> {
    return all
      .filter { spec ->
        when (spec.availability) {
          InvokeCommandAvailability.Always -> true
          InvokeCommandAvailability.CameraEnabled -> flags.cameraEnabled
          InvokeCommandAvailability.LocationEnabled -> flags.locationEnabled
          InvokeCommandAvailability.SmsAvailable -> flags.smsAvailable
          InvokeCommandAvailability.MotionActivityAvailable -> flags.motionActivityAvailable
          InvokeCommandAvailability.MotionPedometerAvailable -> flags.motionPedometerAvailable
          InvokeCommandAvailability.DebugBuild -> flags.debugBuild
        }
      }
      .map { it.name }
  }
}
