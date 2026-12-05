package me.codecycle.analysis.integration;

/** Dedicated fixture for ordered Webhook analysis on the integration branch. */
public final class WebhookOrderProbe {
    private WebhookOrderProbe() {
    }

    public static int totalNonNegative(int[] values) {
        if (values == null) {
            throw new IllegalArgumentException("values must be provided");
        }
        int total = 0;
        for (int value : values) {
            if (value < 0) {
                throw new IllegalArgumentException("negative values are unsupported");
            }
            total = Math.addExact(total, value);
        }
        return total;
    }

    public static boolean withinLimit(int[] values, int limit) {
        requireNonNegativeLimit(limit);
        return totalNonNegative(values) <= limit;
    }

    private static void requireNonNegativeLimit(int limit) {
        if (limit < 0) {
            throw new IllegalArgumentException("limit must be non-negative");
        }
    }
}
