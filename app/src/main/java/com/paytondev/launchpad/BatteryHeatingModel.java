package com.paytondev.launchpad;

/**
 * Two-stage lumped thermal RC model for E-GMP (IONIQ 5 / EV6) battery preconditioning.
 *
 * Stage 1 (coolant & cold-plate lag): the ~4.4 kW PTC heater must warm the liquid coolant
 * loop and aluminum cold plates before heat conducts to the coldest corner thermistor
 * (XEV_MIN_BATT_TEMP). From a cold loop, this takes ~3.0–5.6 min depending on pack temp.
 *
 * Stage 2 (lumped RC heating): once the loop is hot, the coldest module follows
 *   dT/dt = r0 - k * (T - T_out)
 * with exact closed-form heating time
 *   t = lag + (1 / k) * ln((T_inf - T0) / (T_inf - T_target)),  T_inf = T_out + r0 / k.
 *
 * Defaults (r0 = 0.72 °C/min, k = 0.009 /min) fit published 77.4 kWh IONIQ 5 OBD logs from
 * -20 °C to +20 °C and self-calibrate per vehicle across observed sessions via EMA on r0.
 */
final class BatteryHeatingModel {
    static final double DEFAULT_R0_C_PER_MIN = 0.72;
    static final double MIN_LEARNED_R0 = 0.45;
    static final double MAX_LEARNED_R0 = 1.00;
    static final double MIN_LIVE_R0 = 0.35;
    static final double MAX_LIVE_R0 = 1.15;
    static final double LOSS_K_PER_MIN = 0.009;
    static final double DEFAULT_OUTSIDE_C = 0.0;
    static final double EMA_ALPHA = 0.20;
    static final double LOOP_COOL_TAU_MIN = 10.0;
    static final double HEATER_NOMINAL_DELTA_C = 20.0;
    static final double MAX_SUBDEGREE_OFFSET_C = 0.85;

    /** Immutable live projection snapshot for the chart and battery status header. */
    static final class Projection {
        final long etaMs;
        final double startTempC;
        final double outsideC;
        final double r0;
        final double loopWarmth;
        final boolean atTarget;

        Projection(long etaMs, double startTempC, double outsideC, double r0, double loopWarmth, boolean atTarget) {
            this.etaMs = Math.max(0L, etaMs);
            this.startTempC = startTempC;
            this.outsideC = outsideC;
            this.r0 = r0;
            this.loopWarmth = loopWarmth;
            this.atTarget = atTarget;
        }
    }

    private BatteryHeatingModel() { }

    static double clamp(double value, double min, double max) {
        return Math.max(min, Math.min(max, value));
    }

    static double sanitizeR0(double r0) {
        return Double.isNaN(r0) || Double.isInfinite(r0) ? DEFAULT_R0_C_PER_MIN
            : clamp(r0, MIN_LEARNED_R0, MAX_LEARNED_R0);
    }

    /** Base cold-loop thermal lag in minutes before the coldest module starts warming. */
    static double baseLagMinutes(double startTempC) {
        return clamp(4.0 - 0.08 * startTempC, 3.0, 5.6);
    }

    /** Coolant loop warmth fraction [0, 1] when an optional PTC heater temperature is known. */
    static double loopWarmthFromHeater(double startTempC, double heaterTempC) {
        return clamp((heaterTempC - startTempC) / HEATER_NOMINAL_DELTA_C, 0.0, 1.0);
    }

    /** Coolant loop warmth fraction [0, 1] from active heating duration and/or recent session end. */
    static double loopWarmthFromTiming(double startTempC, double activeMinutes, double minutesSinceLastHeat) {
        double active = activeMinutes > 0.0 ? clamp(activeMinutes / baseLagMinutes(startTempC), 0.0, 1.0) : 0.0;
        double residual = minutesSinceLastHeat >= 0.0 && !Double.isInfinite(minutesSinceLastHeat)
            ? Math.exp(-minutesSinceLastHeat / LOOP_COOL_TAU_MIN) : 0.0;
        return clamp(Math.max(active, residual), 0.0, 1.0);
    }

    /** Effective remaining thermal dead-time in minutes. */
    static double effectiveLagMinutes(double startTempC, double loopWarmth) {
        return baseLagMinutes(startTempC) * (1.0 - clamp(loopWarmth, 0.0, 1.0));
    }

    /**
     * Exact closed-form heating duration in minutes from startTempC to targetC.
     * Optional heaterTempC overrides loopWarmth when non-null.
     */
    static double estimateMinutes(double startTempC, double outsideC, double targetC,
                                  double r0, double loopWarmth, Double heaterTempC) {
        if (startTempC >= targetC) return 0.0;
        double warmth = heaterTempC != null ? loopWarmthFromHeater(startTempC, heaterTempC) : loopWarmth;
        double lag = effectiveLagMinutes(startTempC, warmth);
        double rate = clamp(r0, MIN_LIVE_R0, MAX_LIVE_R0);
        double tInf = outsideC + rate / LOSS_K_PER_MIN;
        if (tInf <= targetC + 2.0) {
            // Extreme edge fallback: linear slope using midpoint ambient loss, floored at 0.08 °C/min.
            double mid = 0.5 * (startTempC + targetC);
            double slope = Math.max(0.08, rate - LOSS_K_PER_MIN * (mid - outsideC));
            return lag + (targetC - startTempC) / slope;
        }
        double ramp = Math.log((tInf - startTempC) / (tInf - targetC)) / LOSS_K_PER_MIN;
        return lag + Math.max(0.0, ramp);
    }

    static double estimateMinutes(double startTempC, double outsideC, double targetC,
                                  double r0, double loopWarmth) {
        return estimateMinutes(startTempC, outsideC, targetC, r0, loopWarmth, null);
    }

    /** Instantaneous post-lag heating rate in °C/min at temperature tempC. */
    static double instantaneousRateCPerMin(double tempC, double outsideC, double r0) {
        double rate = clamp(r0, MIN_LIVE_R0, MAX_LIVE_R0);
        return Math.max(0.05, rate - LOSS_K_PER_MIN * (tempC - outsideC));
    }

    /** Forward trajectory T(t) in °C at minutesAhead >= 0 from now, for chart projection. */
    static double projectC(double startTempC, double outsideC, double r0, double loopWarmth, double minutesAhead) {
        if (minutesAhead <= 0.0) return startTempC;
        double lag = effectiveLagMinutes(startTempC, loopWarmth);
        double rampMin = minutesAhead - lag;
        if (rampMin <= 0.0) return startTempC;
        double rate = clamp(r0, MIN_LIVE_R0, MAX_LIVE_R0);
        double tInf = outsideC + rate / LOSS_K_PER_MIN;
        return tInf - (tInf - startTempC) * Math.exp(-LOSS_K_PER_MIN * rampMin);
    }

    /** Weather-normalized zero-loss rate implied by an observed post-lag climb. */
    static double impliedR0(double startTempC, double endTempC, double elapsedMin, double avgOutsideC) {
        if (elapsedMin <= 0.0) return DEFAULT_R0_C_PER_MIN;
        double avgTemp = 0.5 * (startTempC + endTempC);
        return (endTempC - startTempC) / elapsedMin + LOSS_K_PER_MIN * (avgTemp - avgOutsideC);
    }

    /** Exponential moving average update for persisted vehicle r0. */
    static double updateLearnedR0(double currentR0, double measuredR0) {
        double cur = sanitizeR0(currentR0);
        double clamped = clamp(measuredR0, MIN_LEARNED_R0, MAX_LEARNED_R0);
        return clamp((1.0 - EMA_ALPHA) * cur + EMA_ALPHA * clamped, MIN_LEARNED_R0, MAX_LEARNED_R0);
    }

    /**
     * Tracks an active heating session to smooth whole-°C staircase steps, blend live slope
     * into the ETA, and emit a weather-normalized learned r0 update when a session completes.
     */
    static final class SessionTracker {
        private boolean heating;
        private long heatingStartedAt = -1L;
        private long lastHeatingEndedAt = -1L;
        private Integer lastTempC;
        private long lastUpStepAt = -1L;
        private int lastUpStepTempC;
        private boolean haveAnchor;
        private long anchorAt = -1L;
        private int anchorTempC;
        private double outsideSumC;
        private int outsideCount;
        private boolean learnedForSession;

        /**
         * Updates session state on each poll/tick. Returns a new persisted r0 when a completed
         * heating session yields a valid calibration measurement, or null otherwise.
         */
        synchronized Double update(long nowElapsedMs, boolean isHeating, Integer minimumC,
                                   Number outsideC, double currentLearnedR0) {
            Double updatedR0 = null;
            if (isHeating && !heating) {
                heating = true;
                heatingStartedAt = nowElapsedMs;
                lastTempC = minimumC;
                lastUpStepAt = -1L;
                haveAnchor = false;
                outsideSumC = 0.0;
                outsideCount = 0;
                learnedForSession = false;
            } else if (!isHeating && heating) {
                updatedR0 = maybeLearn(currentLearnedR0);
                heating = false;
                lastHeatingEndedAt = nowElapsedMs;
                haveAnchor = false;
                lastUpStepAt = -1L;
                return updatedR0;
            }
            if (!heating || minimumC == null) return null;

            double out = outsideC == null ? DEFAULT_OUTSIDE_C : outsideC.doubleValue();
            if (haveAnchor) {
                outsideSumC += out;
                outsideCount++;
            }

            if (lastTempC != null && minimumC > lastTempC) {
                lastUpStepAt = nowElapsedMs;
                lastUpStepTempC = minimumC;
                double activeMin = (nowElapsedMs - heatingStartedAt) / 60_000.0;
                if (!haveAnchor && activeMin >= baseLagMinutes(minimumC) * 0.75) {
                    haveAnchor = true;
                    anchorAt = nowElapsedMs;
                    anchorTempC = minimumC;
                    outsideSumC = out;
                    outsideCount = 1;
                }
            } else if (lastTempC != null && minimumC < lastTempC) {
                // Pack cooled unexpectedly: reset sub-degree tracking.
                lastUpStepAt = -1L;
            }
            lastTempC = minimumC;
            return updatedR0;
        }

        /** Minutes since heating ended, or positive infinity if never heated / currently heating. */
        synchronized double minutesSinceLastHeat(long nowElapsedMs) {
            if (heating || lastHeatingEndedAt < 0L || nowElapsedMs < lastHeatingEndedAt) {
                return Double.POSITIVE_INFINITY;
            }
            return (nowElapsedMs - lastHeatingEndedAt) / 60_000.0;
        }

        /** Computes the live projection while heating, or null when idle or temperature is unavailable. */
        synchronized Projection liveProjection(long nowElapsedMs, Integer minimumC, Number outsideC,
                                               int thresholdC, double learnedR0) {
            if (!heating || minimumC == null) return null;
            double out = outsideC == null ? DEFAULT_OUTSIDE_C : outsideC.doubleValue();
            double baseR0 = sanitizeR0(learnedR0);
            double activeMin = heatingStartedAt >= 0L ? Math.max(0.0, (nowElapsedMs - heatingStartedAt) / 60_000.0) : 0.0;
            double loopWarmth = loopWarmthFromTiming(minimumC, activeMin, Double.POSITIVE_INFINITY);
            double effectiveR0 = blendedLiveR0(baseR0);

            if (minimumC >= thresholdC) {
                return new Projection(0L, minimumC, out, effectiveR0, loopWarmth, true);
            }

            double estTempC = minimumC;
            if (lastUpStepAt >= 0L && lastUpStepTempC == minimumC && nowElapsedMs >= lastUpStepAt) {
                double sinceStepMin = (nowElapsedMs - lastUpStepAt) / 60_000.0;
                double rate = instantaneousRateCPerMin(minimumC, out, effectiveR0);
                estTempC = minimumC + Math.min(MAX_SUBDEGREE_OFFSET_C, sinceStepMin * rate);
                if (estTempC >= thresholdC - 0.1) estTempC = thresholdC - 0.1;
            }

            double etaMin = estimateMinutes(estTempC, out, thresholdC, effectiveR0, loopWarmth);
            long etaMs = Math.max(60_000L, Math.round(etaMin * 60_000.0));
            return new Projection(etaMs, estTempC, out, effectiveR0, loopWarmth, false);
        }

        private double blendedLiveR0(double learnedR0) {
            if (!haveAnchor || lastUpStepAt <= anchorAt) return learnedR0;
            int deltaC = lastUpStepTempC - anchorTempC;
            double elapsedMin = (lastUpStepAt - anchorAt) / 60_000.0;
            if (deltaC < 2 || elapsedMin < 4.0) return learnedR0;
            double avgOut = outsideCount > 0 ? outsideSumC / outsideCount : DEFAULT_OUTSIDE_C;
            double observed = clamp(impliedR0(anchorTempC, lastUpStepTempC, elapsedMin, avgOut), MIN_LIVE_R0, MAX_LIVE_R0);
            double beta = clamp(deltaC / 5.0, 0.0, 0.65);
            return (1.0 - beta) * learnedR0 + beta * observed;
        }

        private Double maybeLearn(double currentLearnedR0) {
            if (learnedForSession || !haveAnchor || lastUpStepAt <= anchorAt) return null;
            int deltaC = lastUpStepTempC - anchorTempC;
            double elapsedMin = (lastUpStepAt - anchorAt) / 60_000.0;
            if (deltaC < 3 || elapsedMin < 5.0) return null;
            double avgOut = outsideCount > 0 ? outsideSumC / outsideCount : DEFAULT_OUTSIDE_C;
            double measured = impliedR0(anchorTempC, lastUpStepTempC, elapsedMin, avgOut);
            if (measured < 0.20 || measured > 1.50) return null; // reject anomalous sensor jumps
            learnedForSession = true;
            return updateLearnedR0(currentLearnedR0, measured);
        }
    }
}
