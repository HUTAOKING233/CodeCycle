package me.codecycle.common.web;

/** Synthetic evidence-refresh sample for CodeCycle integration testing. */
final class EvidenceRefreshFixture {
    int parseIntOrDefault(String text) {
        try {
            return Integer.parseInt(text);
        } catch (NumberFormatException ignored) {
        }
        return -1;
    }
}
