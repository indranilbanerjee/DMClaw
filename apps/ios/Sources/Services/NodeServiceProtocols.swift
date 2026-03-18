import CoreLocation
import Foundation
import DMClawKit
import UIKit

typealias DMClawCameraSnapResult = (format: String, base64: String, width: Int, height: Int)
typealias DMClawCameraClipResult = (format: String, base64: String, durationMs: Int, hasAudio: Bool)

protocol CameraServicing: Sendable {
    func listDevices() async -> [CameraController.CameraDeviceInfo]
    func snap(params: DMClawCameraSnapParams) async throws -> DMClawCameraSnapResult
    func clip(params: DMClawCameraClipParams) async throws -> DMClawCameraClipResult
}

protocol ScreenRecordingServicing: Sendable {
    func record(
        screenIndex: Int?,
        durationMs: Int?,
        fps: Double?,
        includeAudio: Bool?,
        outPath: String?) async throws -> String
}

@MainActor
protocol LocationServicing: Sendable {
    func authorizationStatus() -> CLAuthorizationStatus
    func accuracyAuthorization() -> CLAccuracyAuthorization
    func ensureAuthorization(mode: DMClawLocationMode) async -> CLAuthorizationStatus
    func currentLocation(
        params: DMClawLocationGetParams,
        desiredAccuracy: DMClawLocationAccuracy,
        maxAgeMs: Int?,
        timeoutMs: Int?) async throws -> CLLocation
    func startLocationUpdates(
        desiredAccuracy: DMClawLocationAccuracy,
        significantChangesOnly: Bool) -> AsyncStream<CLLocation>
    func stopLocationUpdates()
    func startMonitoringSignificantLocationChanges(onUpdate: @escaping @Sendable (CLLocation) -> Void)
    func stopMonitoringSignificantLocationChanges()
}

@MainActor
protocol DeviceStatusServicing: Sendable {
    func status() async throws -> DMClawDeviceStatusPayload
    func info() -> DMClawDeviceInfoPayload
}

protocol PhotosServicing: Sendable {
    func latest(params: DMClawPhotosLatestParams) async throws -> DMClawPhotosLatestPayload
}

protocol ContactsServicing: Sendable {
    func search(params: DMClawContactsSearchParams) async throws -> DMClawContactsSearchPayload
    func add(params: DMClawContactsAddParams) async throws -> DMClawContactsAddPayload
}

protocol CalendarServicing: Sendable {
    func events(params: DMClawCalendarEventsParams) async throws -> DMClawCalendarEventsPayload
    func add(params: DMClawCalendarAddParams) async throws -> DMClawCalendarAddPayload
}

protocol RemindersServicing: Sendable {
    func list(params: DMClawRemindersListParams) async throws -> DMClawRemindersListPayload
    func add(params: DMClawRemindersAddParams) async throws -> DMClawRemindersAddPayload
}

protocol MotionServicing: Sendable {
    func activities(params: DMClawMotionActivityParams) async throws -> DMClawMotionActivityPayload
    func pedometer(params: DMClawPedometerParams) async throws -> DMClawPedometerPayload
}

struct WatchMessagingStatus: Sendable, Equatable {
    var supported: Bool
    var paired: Bool
    var appInstalled: Bool
    var reachable: Bool
    var activationState: String
}

struct WatchQuickReplyEvent: Sendable, Equatable {
    var replyId: String
    var promptId: String
    var actionId: String
    var actionLabel: String?
    var sessionKey: String?
    var note: String?
    var sentAtMs: Int?
    var transport: String
}

struct WatchNotificationSendResult: Sendable, Equatable {
    var deliveredImmediately: Bool
    var queuedForDelivery: Bool
    var transport: String
}

protocol WatchMessagingServicing: AnyObject, Sendable {
    func status() async -> WatchMessagingStatus
    func setReplyHandler(_ handler: (@Sendable (WatchQuickReplyEvent) -> Void)?)
    func sendNotification(
        id: String,
        params: DMClawWatchNotifyParams) async throws -> WatchNotificationSendResult
}

extension CameraController: CameraServicing {}
extension ScreenRecordService: ScreenRecordingServicing {}
extension LocationService: LocationServicing {}
