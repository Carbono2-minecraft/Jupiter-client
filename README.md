# Jupiter Client — Public Trust & Assets Repository

Author: **CarbonO2**  
Repository: `https://github.com/Carbono2-minecraft/Jupiter-client`

This public repository hosts the **open-source half** of Jupiter Client:
- `assets/backdrops/*.png` — 1920×1080 painterly bokeh theme backdrops synced automatically by the client
- `assets/assets-manifest.json` — SHA-256 checksums and exact byte sizes for every asset
- `manifest/stable.json` & `manifest/beta.json` — Update manifests
- `public-api/` — Open-source SHA-256 & Ed25519 verification code
- `.github/workflows/verify-manifests.yml` — Automated manifest, checksum & `public-api/` verification

## Latest Release
- **v1.0.0 (Minecraft `26.3`, Fabric):** [Download `jupiter-client-1.0.0-mc26.3.jar`](https://github.com/Carbono2-minecraft/Jupiter-client/releases/download/v1.0.0/jupiter-client-1.0.0-mc26.3.jar)
- **SHA-256:** `0a676215ec6450238afd7e118f4b64659c8f8791b1565df608068c1c61c2fc9f`
- **Requirements:** Fabric Loader `>=0.18.4`, Fabric API, Java `25`

Drop the JAR into `.minecraft/mods/` and launch Fabric — no custom launcher required. Theme backdrops and update manifests sync automatically from this public repository.

## Zero Telemetry
See [CONFIG_SCHEMA.md](CONFIG_SCHEMA.md) and [SECURITY.md](SECURITY.md) for local storage details and manual SHA-256 verification commands.
