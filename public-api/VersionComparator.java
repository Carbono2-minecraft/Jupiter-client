package dev.carbono2.jupiter.updater;

public final class VersionComparator {
    private VersionComparator() {}

    /**
     * Compares two semantic version strings (e.g. "1.0.2" vs "1.0.10").
     * Returns < 0 if a < b, 0 if equal, > 0 if a > b.
     */
    public static int compare(String a, String b) {
        if (a == null) a = "0.0.0";
        if (b == null) b = "0.0.0";
        String cleanA = a.replaceFirst("^v", "").split("[+-]")[0];
        String cleanB = b.replaceFirst("^v", "").split("[+-]")[0];
        String[] pa = cleanA.split("\\.");
        String[] pb = cleanB.split("\\.");
        int len = Math.max(pa.length, pb.length);
        for (int i = 0; i < len; i++) {
            int na = i < pa.length ? parseIntSafe(pa[i]) : 0;
            int nb = i < pb.length ? parseIntSafe(pb[i]) : 0;
            if (na != nb) return Integer.compare(na, nb);
        }
        return 0;
    }

    public static boolean isNewer(String candidate, String current) {
        return compare(candidate, current) > 0;
    }

    public static boolean isBelowMinimum(String current, String minimumRequired) {
        if (minimumRequired == null || minimumRequired.isBlank()) return false;
        return compare(current, minimumRequired) < 0;
    }

    private static int parseIntSafe(String s) {
        try {
            return Integer.parseInt(s.replaceAll("[^0-9]", ""));
        } catch (NumberFormatException e) {
            return 0;
        }
    }
}
