---
summary: "Messaging platforms DMClaw can connect to"
read_when:
  - You want to choose a chat channel for DMClaw
  - You need a quick overview of supported messaging platforms
title: "Chat Channels"
---

# Chat Channels

DMClaw can talk to you on any chat app you already use. Each channel connects via the Gateway.
Text is supported everywhere; media and reactions vary by channel.

## Supported channels

- [Discord](/channels/discord) — Discord Bot API + Gateway; supports servers, channels, and DMs.
- [Google Chat](/channels/googlechat) — Google Chat API app via HTTP webhook.
- [Microsoft Teams](/channels/msteams) — Bot Framework; enterprise support (plugin, installed separately).
- [Slack](/channels/slack) — Bolt SDK; workspace apps.
- [Telegram](/channels/telegram) — Bot API via grammY; supports groups.
- [WebChat](/web/webchat) — Gateway WebChat UI over WebSocket.
- [WhatsApp](/channels/whatsapp) — Most popular; uses Baileys and requires QR pairing.

## Notes

- Channels can run simultaneously; configure multiple and DMClaw will route per chat.
- Fastest setup is usually **Telegram** (simple bot token). WhatsApp requires QR pairing and
  stores more state on disk.
- Group behavior varies by channel; see [Groups](/channels/groups).
- DM pairing and allowlists are enforced for safety; see [Security](/gateway/security).
- Troubleshooting: [Channel troubleshooting](/channels/troubleshooting).
- Model providers are documented separately; see [Model Providers](/providers/models).
