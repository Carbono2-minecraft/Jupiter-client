package dev.carbono2.jupiter.updater;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.PublicKey;
import java.security.Signature;
import java.security.spec.X509EncodedKeySpec;
import java.util.Base64;
import java.util.HexFormat;

/**
 * Cryptographic verification for updates:
 * - SHA-256 verification of downloaded JARs
 * - Ed25519 manifest signature verification using JDK 21 standard library
 */
public final class UpdateVerifier {
    /**
     * Replace with your generated Ed25519 X.509 SPKI Base64 public key from tools/GenerateKeys.java
     * before publishing production releases.
     */
    public static final String PINNED_ED25519_PUBLIC_KEY_B64 = "";

    private UpdateVerifier() {}

    public static String sha256Hex(Path file) throws IOException {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            try (InputStream in = Files.newInputStream(file)) {
                byte[] buf = new byte[8192];
                int n;
                while ((n = in.read(buf)) != -1) {
                    md.update(buf, 0, n);
                }
            }
            return HexFormat.of().formatHex(md.digest());
        } catch (IOException e) {
            throw e;
        } catch (Exception e) {
            throw new IOException("SHA-256 computation failed", e);
        }
    }

    public static boolean verifySha256(Path file, String expectedHex) throws IOException {
        if (expectedHex == null || expectedHex.isBlank()) return false;
        String actual = sha256Hex(file);
        return actual.equalsIgnoreCase(expectedHex.trim());
    }

    public static boolean verifyManifestSignature(UpdateManifest manifest) {
        if (PINNED_ED25519_PUBLIC_KEY_B64.isBlank()) {
            // No public key pinned yet in dev build; accept only SHA-256 check on downloads.
            return true;
        }
        if (manifest == null || manifest.signature == null || manifest.signature.isBlank()) {
            return false;
        }
        try {
            byte[] keyBytes = Base64.getDecoder().decode(PINNED_ED25519_PUBLIC_KEY_B64);
            PublicKey pub = KeyFactory.getInstance("Ed25519")
                    .generatePublic(new X509EncodedKeySpec(keyBytes));
            Signature sig = Signature.getInstance("Ed25519");
            sig.initVerify(pub);
            sig.update(manifest.canonicalPayload().getBytes(StandardCharsets.UTF_8));
            return sig.verify(Base64.getDecoder().decode(manifest.signature.trim()));
        } catch (Exception e) {
            return false;
        }
    }
}
