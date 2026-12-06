package com.apollodevelopments.GNW.ads;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

public class InterstitialGateTest {

    private static final class FakeClock implements InterstitialGate.Clock {
        long now = 1000000L;
        @Override public long nowMs() { return now; }
    }

    @Test
    public void notDueRightAfterStart() {
        FakeClock clock = new FakeClock();
        InterstitialGate gate = new InterstitialGate(clock, 150000L);
        assertFalse(gate.isDue());
        clock.now += 149999L;
        assertFalse(gate.isDue());
    }

    @Test
    public void dueAfterIntervalSinceStart() {
        FakeClock clock = new FakeClock();
        InterstitialGate gate = new InterstitialGate(clock, 150000L);
        clock.now += 150000L;
        assertTrue(gate.isDue());
    }

    @Test
    public void markShownRestartsTheWindow() {
        FakeClock clock = new FakeClock();
        InterstitialGate gate = new InterstitialGate(clock, 150000L);
        clock.now += 200000L;
        assertTrue(gate.isDue());
        gate.markShown();
        assertFalse(gate.isDue());
        clock.now += 149999L;
        assertFalse(gate.isDue());
        clock.now += 1L;
        assertTrue(gate.isDue());
    }

    @Test
    public void defaultCapIsBetweenTwoAndThreeMinutes() {
        assertTrue(InterstitialGate.DEFAULT_MIN_INTERVAL_MS >= 120000L);
        assertTrue(InterstitialGate.DEFAULT_MIN_INTERVAL_MS <= 180000L);
    }
}
