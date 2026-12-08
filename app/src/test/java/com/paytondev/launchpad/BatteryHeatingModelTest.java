package com.paytondev.launchpad;

import org.junit.Test;
import static org.junit.Assert.*;

public class BatteryHeatingModelTest {
    @Test public void lagScalesWithColdPackAndLoopWarmth() {
        assertEquals(3.0, BatteryHeatingModel.baseLagMinutes(20.0), 1e-9);
        assertEquals(4.0, BatteryHeatingModel.baseLagMinutes(0.0), 1e-9);
        assertEquals(5.6, BatteryHeatingModel.baseLagMinutes(-20.0), 1e-9);
        assertEquals(5.6, BatteryHeatingModel.baseLagMinutes(-35.0), 1e-9);
        assertEquals(0.0, BatteryHeatingModel.effectiveLagMinutes(0.0, 1.0), 1e-9);
        assertEquals(2.0, BatteryHeatingModel.effectiveLagMinutes(0.0, 0.5), 1e-9);
    }

    @Test public void heaterTemperatureEliminatesLagWhenHot() {
        assertEquals(0.0, BatteryHeatingModel.loopWarmthFromHeater(10.0, 10.0), 1e-9);
        assertEquals(0.5, BatteryHeatingModel.loopWarmthFromHeater(10.0, 20.0), 1e-9);
        assertEquals(1.0, BatteryHeatingModel.loopWarmthFromHeater(10.0, 35.0), 1e-9);
        double coldStart = BatteryHeatingModel.estimateMinutes(10.0, 10.0, 21.0,
            BatteryHeatingModel.DEFAULT_R0_C_PER_MIN, 0.0, 10.0);
        double hotLoop = BatteryHeatingModel.estimateMinutes(10.0, 10.0, 21.0,
            BatteryHeatingModel.DEFAULT_R0_C_PER_MIN, 0.0, 35.0);
        assertEquals(BatteryHeatingModel.baseLagMinutes(10.0), coldStart - hotLoop, 1e-6);
    }

    @Test public void estimatesMatchEmpiricalIoniq5Benchmarks() {
        double r0 = BatteryHeatingModel.DEFAULT_R0_C_PER_MIN;
        // Almost warm: 18 -> 21 °C in 10 °C outside (~8 min)
        double warmish = BatteryHeatingModel.estimateMinutes(18, 10, 21, r0, 0.0);
        assertTrue("18->21 should be ~7–10 min, got " + warmish, warmish >= 7.0 && warmish <= 10.0);
        // Mild cool: 10 -> 21 °C in 10 °C outside (~19–21 min)
        double mild = BatteryHeatingModel.estimateMinutes(10, 10, 21, r0, 0.0);
        assertTrue("10->21 should be ~18–22 min, got " + mild, mild >= 18.0 && mild <= 22.0);
        // Freezing: 0 -> 21 °C in 0 °C outside (~36–40 min)
        double freezing = BatteryHeatingModel.estimateMinutes(0, 0, 21, r0, 0.0);
        assertTrue("0->21 should be ~35–42 min, got " + freezing, freezing >= 35.0 && freezing <= 42.0);
        // Sub-freezing: -10 -> 21 °C in -10 °C outside (~57–63 min)
        double subFreeze = BatteryHeatingModel.estimateMinutes(-10, -10, 21, r0, 0.0);
        assertTrue("-10->21 should be ~55–65 min, got " + subFreeze, subFreeze >= 55.0 && subFreeze <= 65.0);
        // Deep freeze: -20 -> 21 °C in -20 °C outside (~82–90 min)
        double deepFreeze = BatteryHeatingModel.estimateMinutes(-20, -20, 21, r0, 0.0);
        assertTrue("-20->21 should be ~80–92 min, got " + deepFreeze, deepFreeze >= 80.0 && deepFreeze <= 92.0);
        // Warm garage (12 °C pack) driving in -10 °C air takes longer than in +12 °C air
        double garageColdAir = BatteryHeatingModel.estimateMinutes(12, -10, 21, r0, 0.0);
        double garageMildAir = BatteryHeatingModel.estimateMinutes(12, 12, 21, r0, 0.0);
        assertTrue("Cold ambient must increase heating time", garageColdAir > garageMildAir + 3.0);
    }

    @Test public void projectionIsMonotonicAndReachesTargetAtEta() {
        double r0 = BatteryHeatingModel.DEFAULT_R0_C_PER_MIN;
        double eta = BatteryHeatingModel.estimateMinutes(5.0, 0.0, 21.0, r0, 0.0);
        double lag = BatteryHeatingModel.baseLagMinutes(5.0);
        assertEquals(5.0, BatteryHeatingModel.projectC(5.0, 0.0, r0, 0.0, lag), 1e-9);
        double mid = BatteryHeatingModel.projectC(5.0, 0.0, r0, 0.0, eta * 0.5);
        double end = BatteryHeatingModel.projectC(5.0, 0.0, r0, 0.0, eta);
        assertTrue(mid > 5.0 && mid < 21.0);
        assertEquals(21.0, end, 1e-6);
    }

    @Test public void sessionTrackerSmoothsSubDegreeAndLearnsR0() {
        BatteryHeatingModel.SessionTracker tracker = new BatteryHeatingModel.SessionTracker();
        long t = 1_000_000L;
        long min = 60_000L;
        double r0 = BatteryHeatingModel.DEFAULT_R0_C_PER_MIN;
        // Start heating at 8 °C in 0 °C outside.
        assertNull(tracker.update(t, true, 8, 0.0, r0));
        // 4 min in: first post-lag upward step to 9 °C sets anchor.
        assertNull(tracker.update(t + 4 * min, true, 9, 0.0, r0));
        BatteryHeatingModel.Projection p0 = tracker.liveProjection(t + 4 * min, 9, 0.0, 21, r0);
        BatteryHeatingModel.Projection p1 = tracker.liveProjection(t + 4 * min + 45_000L, 9, 0.0, 21, r0);
        assertNotNull(p0); assertNotNull(p1);
        assertTrue("Sub-degree smoothing advances startTempC", p1.startTempC > p0.startTempC);
        assertTrue("ETA counts down between integer °C steps", p1.etaMs < p0.etaMs);

        // Faster pack (e.g., 58 kWh): climbs 9 -> 13 °C in 5 min (0.80 °C/min + ambient loss ~0.10 = 0.90)
        assertNull(tracker.update(t + 9 * min, true, 13, 0.0, r0));
        // Session finishes -> emits EMA-blended learned r0 > default
        Double learned = tracker.update(t + 10 * min, false, 13, 0.0, r0);
        assertNotNull(learned);
        assertTrue("Faster session must raise learned r0, got " + learned, learned > r0);
        assertTrue(learned <= BatteryHeatingModel.MAX_LEARNED_R0);
        assertNull(tracker.liveProjection(t + 11 * min, 13, 0.0, 21, learned));
    }
}
