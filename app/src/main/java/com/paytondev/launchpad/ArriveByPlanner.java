package com.paytondev.launchpad;

/**
 * Chooses when to send Start so the pack minimum reaches the warm threshold by arrival.
 *
 * Uses {@link BatteryHeatingModel}'s two-stage lumped thermal RC model (coolant dead-time
 * plus Newton ambient-loss heating curve) with optional per-vehicle learned r0. Sessions
 * via the navigation conditioning interface can run past 30 minutes, so plans are uncapped.
 */
final class ArriveByPlanner {
    /** Fallback heating allowance when the pack temperature is unknown. */
    static final int UNKNOWN_PACK_MINUTES = 30;
    /** Unknown outside temperature plans as if it were 0 °C. */
    static final int DEFAULT_OUTSIDE_C = 0;

    static final class Plan {
        final long sendAt;
        final int heatMinutes;
        final boolean alreadyWarm, lateStart;
        final String reason;
        Plan(long sendAt, int heatMinutes, boolean alreadyWarm, boolean lateStart, String reason) {
            this.sendAt = sendAt; this.heatMinutes = heatMinutes; this.alreadyWarm = alreadyWarm;
            this.lateStart = lateStart; this.reason = reason;
        }
    }

    private ArriveByPlanner() { }

    static int heatMinutes(Integer minimumC, Number outsideC, int thresholdC) {
        return heatMinutes(minimumC, outsideC, thresholdC, BatteryHeatingModel.DEFAULT_R0_C_PER_MIN, 0.0);
    }

    static int heatMinutes(Integer minimumC, Number outsideC, int thresholdC, double r0) {
        return heatMinutes(minimumC, outsideC, thresholdC, r0, 0.0);
    }

    static int heatMinutes(Integer minimumC, Number outsideC, int thresholdC, double r0, double loopWarmth) {
        if (minimumC == null) return UNKNOWN_PACK_MINUTES;
        if (minimumC >= thresholdC) return 0;
        double out = outsideC == null ? DEFAULT_OUTSIDE_C : outsideC.doubleValue();
        double exact = BatteryHeatingModel.estimateMinutes(minimumC, out, thresholdC, r0, loopWarmth);
        return Math.max(1, (int) Math.ceil(exact - 1e-9));
    }

    static Plan plan(long arriveAt, Integer minimumC, Number outsideC, int thresholdC, long now) {
        return plan(arriveAt, minimumC, outsideC, thresholdC, now, BatteryHeatingModel.DEFAULT_R0_C_PER_MIN);
    }

    static Plan plan(long arriveAt, Integer minimumC, Number outsideC, int thresholdC, long now, double r0) {
        if (BatteryTemperature.isWarm(minimumC, thresholdC))
            return new Plan(PreconditioningSchedule.NONE, 0, true, false,
                "Battery is already warm. It only starts if it cools down.");
        int minutes = heatMinutes(minimumC, outsideC, thresholdC, r0);
        long sendAt = arriveAt - minutes * 60_000L - PreconditioningSchedule.SEND_LEAD_MS;
        boolean late = sendAt < now;
        if (late) sendAt = now;
        String reason;
        if (late) reason = "Not enough time to fully warm the battery, so it starts right away.";
        else if (minimumC == null) reason = "Battery temperature unknown, so it allows " + UNKNOWN_PACK_MINUTES + " min.";
        else reason = "About " + minutes + " min to warm the battery from "
            + BatteryTemperatureReading.fahrenheit(minimumC) + "°F to " + BatteryTemperatureReading.fahrenheit(thresholdC) + "°F.";
        return new Plan(sendAt, minutes, false, late, reason);
    }
}
