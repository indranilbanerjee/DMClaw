// swift-tools-version: 6.2
// Package manifest for the DMClaw macOS companion (menu bar app + IPC library).

import PackageDescription

let package = Package(
    name: "DMClaw",
    platforms: [
        .macOS(.v15),
    ],
    products: [
        .library(name: "DMClawIPC", targets: ["DMClawIPC"]),
        .library(name: "DMClawDiscovery", targets: ["DMClawDiscovery"]),
        .executable(name: "DMClaw", targets: ["DMClaw"]),
        .executable(name: "dmclaw-mac", targets: ["DMClawMacCLI"]),
    ],
    dependencies: [
        .package(url: "https://github.com/orchetect/MenuBarExtraAccess", exact: "1.2.2"),
        .package(url: "https://github.com/swiftlang/swift-subprocess.git", from: "0.1.0"),
        .package(url: "https://github.com/apple/swift-log.git", from: "1.8.0"),
        .package(url: "https://github.com/sparkle-project/Sparkle", from: "2.8.1"),
        .package(url: "https://github.com/steipete/Peekaboo.git", branch: "main"),
        .package(path: "../shared/DMClawKit"),
        .package(path: "../../Swabble"),
    ],
    targets: [
        .target(
            name: "DMClawIPC",
            dependencies: [],
            swiftSettings: [
                .enableUpcomingFeature("StrictConcurrency"),
            ]),
        .target(
            name: "DMClawDiscovery",
            dependencies: [
                .product(name: "DMClawKit", package: "DMClawKit"),
            ],
            path: "Sources/DMClawDiscovery",
            swiftSettings: [
                .enableUpcomingFeature("StrictConcurrency"),
            ]),
        .executableTarget(
            name: "DMClaw",
            dependencies: [
                "DMClawIPC",
                "DMClawDiscovery",
                .product(name: "DMClawKit", package: "DMClawKit"),
                .product(name: "DMClawChatUI", package: "DMClawKit"),
                .product(name: "DMClawProtocol", package: "DMClawKit"),
                .product(name: "SwabbleKit", package: "swabble"),
                .product(name: "MenuBarExtraAccess", package: "MenuBarExtraAccess"),
                .product(name: "Subprocess", package: "swift-subprocess"),
                .product(name: "Logging", package: "swift-log"),
                .product(name: "Sparkle", package: "Sparkle"),
                .product(name: "PeekabooBridge", package: "Peekaboo"),
                .product(name: "PeekabooAutomationKit", package: "Peekaboo"),
            ],
            exclude: [
                "Resources/Info.plist",
            ],
            resources: [
                .copy("Resources/DMClaw.icns"),
                .copy("Resources/DeviceModels"),
            ],
            swiftSettings: [
                .enableUpcomingFeature("StrictConcurrency"),
            ]),
        .executableTarget(
            name: "DMClawMacCLI",
            dependencies: [
                "DMClawDiscovery",
                .product(name: "DMClawKit", package: "DMClawKit"),
                .product(name: "DMClawProtocol", package: "DMClawKit"),
            ],
            path: "Sources/DMClawMacCLI",
            swiftSettings: [
                .enableUpcomingFeature("StrictConcurrency"),
            ]),
        .testTarget(
            name: "DMClawIPCTests",
            dependencies: [
                "DMClawIPC",
                "DMClaw",
                "DMClawDiscovery",
                .product(name: "DMClawProtocol", package: "DMClawKit"),
                .product(name: "SwabbleKit", package: "swabble"),
            ],
            swiftSettings: [
                .enableUpcomingFeature("StrictConcurrency"),
                .enableExperimentalFeature("SwiftTesting"),
            ]),
    ])
