# Jupiter Client — Security & Verification Policy

- Author: **CarbonO2**
- Public Trust & Releases Repo: `https://github.com/Carbono2-minecraft/Jupiter-client`
- Every release JAR published under GitHub Releases has a matching **SHA-256** hash in `manifest/stable.json` or `manifest/beta.json`.
- Production manifests support **Ed25519** signing (`public-api/UpdateVerifier.java`).

## Verify a Downloaded JAR Manually
- **Windows PowerShell:**
  ```powershell
  Get-FileHash .\jupiter-client-1.0.0-mc26.3.jar -Algorithm SHA256
  ```
- **Linux / macOS:**
  ```sh
  sha256sum jupiter-client-1.0.0-mc26.3.jar
  ```
Compare the output against the matching version entry inside `manifest/stable.json`.
