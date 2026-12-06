package com.apollodevelopments.GNW.ads;

/**
 * Frequency cap for interstitials: at most one per {@link #minIntervalMs}.
 * The first interstitial is also held back until one interval has passed since
 * the gate was created, so launching the app never leads straight into an ad.
 */
public final class InterstitialGate {

    /** 2.5 minutes. */
    public static final long DEFAULT_MIN_INTERVAL_MS = 150000L;

    /** Monotonic millisecond clock, replaceable in tests. */
    public interface Clock {
        long nowMs();
    }

    public static final Clock SYSTEM = new Clock() {
        @Override public long nowMs() {
            return System.nanoTime() / 1000000L;
        }
    };

    private final Clock clock;
    private final long minIntervalMs;
    private long lastMs;

    public InterstitialGate() {
        this(SYSTEM, DEFAULT_MIN_INTERVAL_MS);
    }

    public InterstitialGate(Clock clock, long minIntervalMs) {
        this.clock = clock;
        this.minIntervalMs = minIntervalMs;
        this.lastMs = clock.nowMs();
    }

    /** True when enough time has passed since the last interstitial (or since start). */
    public boolean isDue() {
        return clock.nowMs() - lastMs >= minIntervalMs;
    }

    /** Record that an interstitial was just shown. */
    public void markShown() {
        lastMs = clock.nowMs();
    }
}
