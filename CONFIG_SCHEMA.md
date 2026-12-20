# Jupiter Client — Public Trust & Config Schema

Jupiter Client stores **all** user data locally under `.minecraft/jupiter-client/`:
- `config/settings.json` — Theme, preset, UI scale, crosshair, update channel, watermark opacity/size
- `config/modules.json` — Boolean enabled/disabled state per module ID
- `config/hud.json` — Per-HUD-element position, scale, visibility, opacity, corner radius, border
- `config/waypoints.json` — Saved local coordinates & death coordinates
- `config/accounts.json` — Local username labels & offline-mode profile names (NEVER stores passwords or Microsoft tokens!)
- `config/servers.json` — Favorite server names & addresses for Quick-Join
- `profiles/*.json` — Saved config snapshots (`pvp`, `smp`, `fps`, `custom`, etc.)
- `themes/*.json` — Custom user themes
- `cache/manifest-{channel}.json` — Cached update manifest for offline safety
- `assets/` — Downloaded & SHA-256-verified theme backdrop images
- `updates/` — Staged verified update JAR (`pending.jar`), rollback backup (`rollback-previous.jar`), and updater script
- `backups/` — Rolling automatic config backups (last 8)

## Zero Telemetry Promise
- Jupiter Client contacts **only** `https://github.com/Carbono2-minecraft/Jupiter-client` (`raw.githubusercontent.com`): fetching update manifests (`main/manifest/stable.json` or `beta.json`), theme backdrop assets (`main/assets/assets-manifest.json` and `main/assets/backdrops/*.png`), and main-menu banner config (`main/ads/ads.json` and referenced sponsor images).
- No analytics, no crash-report uploads, no credential harvesting, no anti-cheat bypasses.
