package me.codecycle.common.web;

/** Follow-up evidence for the approved-revision stability test. */
final class EvidenceRefreshFollowupFixture {
    int parseIntOrDefault(String text) {
        try {
            return Integer.parseInt(text);
        } catch (NumberFormatException ignored) {
        }
        return -1;
    }
}
