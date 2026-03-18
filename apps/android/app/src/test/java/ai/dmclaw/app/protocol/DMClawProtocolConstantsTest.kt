package ai.dmclaw.app.protocol

import org.junit.Assert.assertEquals
import org.junit.Test

class DMClawProtocolConstantsTest {
  @Test
  fun canvasCommandsUseStableStrings() {
    assertEquals("canvas.present", DMClawCanvasCommand.Present.rawValue)
    assertEquals("canvas.hide", DMClawCanvasCommand.Hide.rawValue)
    assertEquals("canvas.navigate", DMClawCanvasCommand.Navigate.rawValue)
    assertEquals("canvas.eval", DMClawCanvasCommand.Eval.rawValue)
    assertEquals("canvas.snapshot", DMClawCanvasCommand.Snapshot.rawValue)
  }

  @Test
  fun a2uiCommandsUseStableStrings() {
    assertEquals("canvas.a2ui.push", DMClawCanvasA2UICommand.Push.rawValue)
    assertEquals("canvas.a2ui.pushJSONL", DMClawCanvasA2UICommand.PushJSONL.rawValue)
    assertEquals("canvas.a2ui.reset", DMClawCanvasA2UICommand.Reset.rawValue)
  }

  @Test
  fun capabilitiesUseStableStrings() {
    assertEquals("canvas", DMClawCapability.Canvas.rawValue)
    assertEquals("camera", DMClawCapability.Camera.rawValue)
    assertEquals("voiceWake", DMClawCapability.VoiceWake.rawValue)
    assertEquals("location", DMClawCapability.Location.rawValue)
    assertEquals("sms", DMClawCapability.Sms.rawValue)
    assertEquals("device", DMClawCapability.Device.rawValue)
    assertEquals("notifications", DMClawCapability.Notifications.rawValue)
    assertEquals("system", DMClawCapability.System.rawValue)
    assertEquals("photos", DMClawCapability.Photos.rawValue)
    assertEquals("contacts", DMClawCapability.Contacts.rawValue)
    assertEquals("calendar", DMClawCapability.Calendar.rawValue)
    assertEquals("motion", DMClawCapability.Motion.rawValue)
  }

  @Test
  fun cameraCommandsUseStableStrings() {
    assertEquals("camera.list", DMClawCameraCommand.List.rawValue)
    assertEquals("camera.snap", DMClawCameraCommand.Snap.rawValue)
    assertEquals("camera.clip", DMClawCameraCommand.Clip.rawValue)
  }

  @Test
  fun notificationsCommandsUseStableStrings() {
    assertEquals("notifications.list", DMClawNotificationsCommand.List.rawValue)
    assertEquals("notifications.actions", DMClawNotificationsCommand.Actions.rawValue)
  }

  @Test
  fun deviceCommandsUseStableStrings() {
    assertEquals("device.status", DMClawDeviceCommand.Status.rawValue)
    assertEquals("device.info", DMClawDeviceCommand.Info.rawValue)
    assertEquals("device.permissions", DMClawDeviceCommand.Permissions.rawValue)
    assertEquals("device.health", DMClawDeviceCommand.Health.rawValue)
  }

  @Test
  fun systemCommandsUseStableStrings() {
    assertEquals("system.notify", DMClawSystemCommand.Notify.rawValue)
  }

  @Test
  fun photosCommandsUseStableStrings() {
    assertEquals("photos.latest", DMClawPhotosCommand.Latest.rawValue)
  }

  @Test
  fun contactsCommandsUseStableStrings() {
    assertEquals("contacts.search", DMClawContactsCommand.Search.rawValue)
    assertEquals("contacts.add", DMClawContactsCommand.Add.rawValue)
  }

  @Test
  fun calendarCommandsUseStableStrings() {
    assertEquals("calendar.events", DMClawCalendarCommand.Events.rawValue)
    assertEquals("calendar.add", DMClawCalendarCommand.Add.rawValue)
  }

  @Test
  fun motionCommandsUseStableStrings() {
    assertEquals("motion.activity", DMClawMotionCommand.Activity.rawValue)
    assertEquals("motion.pedometer", DMClawMotionCommand.Pedometer.rawValue)
  }
}
