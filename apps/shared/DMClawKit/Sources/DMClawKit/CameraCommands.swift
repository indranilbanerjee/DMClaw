import Foundation

public enum DMClawCameraCommand: String, Codable, Sendable {
    case list = "camera.list"
    case snap = "camera.snap"
    case clip = "camera.clip"
}

public enum DMClawCameraFacing: String, Codable, Sendable {
    case back
    case front
}

public enum DMClawCameraImageFormat: String, Codable, Sendable {
    case jpg
    case jpeg
}

public enum DMClawCameraVideoFormat: String, Codable, Sendable {
    case mp4
}

public struct DMClawCameraSnapParams: Codable, Sendable, Equatable {
    public var facing: DMClawCameraFacing?
    public var maxWidth: Int?
    public var quality: Double?
    public var format: DMClawCameraImageFormat?
    public var deviceId: String?
    public var delayMs: Int?

    public init(
        facing: DMClawCameraFacing? = nil,
        maxWidth: Int? = nil,
        quality: Double? = nil,
        format: DMClawCameraImageFormat? = nil,
        deviceId: String? = nil,
        delayMs: Int? = nil)
    {
        self.facing = facing
        self.maxWidth = maxWidth
        self.quality = quality
        self.format = format
        self.deviceId = deviceId
        self.delayMs = delayMs
    }
}

public struct DMClawCameraClipParams: Codable, Sendable, Equatable {
    public var facing: DMClawCameraFacing?
    public var durationMs: Int?
    public var includeAudio: Bool?
    public var format: DMClawCameraVideoFormat?
    public var deviceId: String?

    public init(
        facing: DMClawCameraFacing? = nil,
        durationMs: Int? = nil,
        includeAudio: Bool? = nil,
        format: DMClawCameraVideoFormat? = nil,
        deviceId: String? = nil)
    {
        self.facing = facing
        self.durationMs = durationMs
        self.includeAudio = includeAudio
        self.format = format
        self.deviceId = deviceId
    }
}
