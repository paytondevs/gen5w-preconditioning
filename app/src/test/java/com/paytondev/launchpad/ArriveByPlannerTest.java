package com.paytondev.launchpad;

import org.junit.Test;
import static org.junit.Assert.*;

public class ArriveByPlannerTest {
    static final long NOW = 1793613600000L;
    static final long MIN = 60_000L;
    static final long T = NOW + 120 * MIN;

    @Test public void thermalModelAccountsForPackAndAmbientAndIsUncapped() {
        int mild = ArriveByPlanner.heatMinutes(10, 10, 21);
        assertTrue("10->21 at 10°C out should be ~20 min, got " + mild, mild >= 19 && mild <= 21);
        int freezing = ArriveByPlanner.heatMinutes(0, 0, 21);
        assertTrue("0->21 at 0°C out should be uncapped (>30 min), got " + freezing, freezing >= 36 && freezing <= 40);
        int deepCold = ArriveByPlanner.heatMinutes(-10, -10, 21);
        assertTrue("-10->21 at -10°C out should be ~60 min, got " + deepCold, deepCold >= 56 && deepCold <= 64);
        int garageCold = ArriveByPlanner.heatMinutes(12, -10, 21);
        int garageWarm = ArriveByPlanner.heatMinutes(12, 12, 21);
        assertTrue("Colder outside air lengthens warm-up from the same pack temp", garageCold > garageWarm);
        assertEquals(ArriveByPlanner.UNKNOWN_PACK_MINUTES, ArriveByPlanner.heatMinutes(null, 0, 21));
        assertEquals(0, ArriveByPlanner.heatMinutes(21, 0, 21));
    }

    @Test public void plansBackFromArrivalWithActivationLeadAndNoThirtyMinuteCap() {
        ArriveByPlanner.Plan plan = ArriveByPlanner.plan(T, 0, 0, 21, NOW);
        int expected = ArriveByPlanner.heatMinutes(0, 0, 21);
        assertTrue(expected > 30);
        assertEquals(T - expected * MIN - 70_000L, plan.sendAt);
        assertEquals(expected, plan.heatMinutes);
        assertFalse(plan.alreadyWarm || plan.lateStart);
        assertEquals("About " + expected + " min to warm the battery from 32°F to 70°F.", plan.reason);
    }

    @Test public void learnedRateScalesEstimatedMinutes() {
        int defaultMin = ArriveByPlanner.heatMinutes(5, 0, 21, BatteryHeatingModel.DEFAULT_R0_C_PER_MIN);
        int fasterMin = ArriveByPlanner.heatMinutes(5, 0, 21, 0.90);
        int slowerMin = ArriveByPlanner.heatMinutes(5, 0, 21, 0.55);
        assertTrue(fasterMin < defaultMin);
        assertTrue(slowerMin > defaultMin);
    }

    @Test public void unknownPackPlansTheFallbackWindow() {
        ArriveByPlanner.Plan plan = ArriveByPlanner.plan(T, null, null, 21, NOW);
        assertEquals(T - ArriveByPlanner.UNKNOWN_PACK_MINUTES * MIN - 70_000L, plan.sendAt);
        assertTrue(plan.reason, plan.reason.startsWith("Battery temperature unknown"));
    }

    @Test public void tooLateSendsNow() {
        ArriveByPlanner.Plan plan = ArriveByPlanner.plan(NOW + 5 * MIN, 15, 10, 21, NOW);
        assertEquals(NOW, plan.sendAt);
        assertTrue(plan.lateStart);
        assertTrue(plan.reason, plan.reason.contains("starts right away"));
    }

    @Test public void warmPackSendsNothing() {
        ArriveByPlanner.Plan plan = ArriveByPlanner.plan(T, 21, 0, 21, NOW);
        assertTrue(plan.alreadyWarm);
        assertEquals(PreconditioningSchedule.NONE, plan.sendAt);
        assertTrue(plan.reason, plan.reason.startsWith("Battery is already warm"));
        assertFalse(ArriveByPlanner.plan(T, 20, 0, 21, NOW).alreadyWarm);
    }
}
