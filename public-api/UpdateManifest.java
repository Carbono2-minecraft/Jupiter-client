package dev.carbono2.jupiter.updater;

import java.util.List;
import java.util.Map;

public class UpdateManifest {
    public String client_name;
    public String channel;
    public String latest_version;
    public String minimum_required_version;
    public boolean mandatory_update;
    public String release_date;
    public List<String> changelog;
    public Map<String, Map<String, DownloadEntry>> downloads;
    public String signature; // Base64 Ed25519 signature over canonical payload (empty in unsigned dev mode)

    public static class DownloadEntry {
        public String download_url;
        public String sha256;
    }

    public DownloadEntry resolveDownload(String mcVersion) {
        if (downloads == null) return null;
        Map<String, DownloadEntry> byLoader = downloads.get(mcVersion);
        if (byLoader == null) {
            byLoader = downloads.get("default");
        }
        if (byLoader == null) return null;
        return byLoader.get("fabric");
    }

    /**
     * Canonical payload used for Ed25519 signing/verification.
     */
    public String canonicalPayload() {
        return (client_name == null ? "" : client_name) + "|"
                + (channel == null ? "" : channel) + "|"
                + (latest_version == null ? "" : latest_version) + "|"
                + (minimum_required_version == null ? "" : minimum_required_version) + "|"
                + mandatory_update + "|"
                + (release_date == null ? "" : release_date);
    }
}
