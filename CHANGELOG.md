# Changelog

## v0.0.1-fork (2026-03-18)

Phase 0: Fork & Foundation

### Added

- Project documentation: AGENTS.md, CLAUDE.md, architecture specs, engineering standards
- DMClaw-specific .env.example with database, Redis, feature flags, and cost controls
- FORK_NOTES.md documenting kept/stripped/new components

### Changed

- Forked from OpenClaw v2026.3.13-1 (2026-03-14)
- Rebranded all source code, configs, and application files: openclaw/OpenClaw/OPENCLAW → dmclaw/DMClaw/DMCLAW
- Updated package.json metadata (name, version, repository, author)
- Merged .env.example with DMClaw-specific environment variables
- Cleaned .gitignore with DMClaw-specific entries

### Removed

- 17 channel extensions: IRC, Nostr, Twitch, Zalo, ZaloUser, LINE, Matrix, Feishu, Tlon, Synology Chat, Mattermost, Nextcloud Talk, BlueBubbles, iMessage, Voice Call, Signal, Talk Voice
- 26 consumer/personal skills: 1Password, Apple Notes, Apple Reminders, Bear Notes, and others
- Swabble experimental directory
- Voice Wake / Talk Mode references
- Stripped plugin SDK exports and dependencies for removed extensions
