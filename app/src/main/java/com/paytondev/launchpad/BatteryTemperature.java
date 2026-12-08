package com.paytondev.launchpad;

/** Native cluster minimum pack temperature; unknown values must not cause a warm skip. */
final class BatteryTemperature {
    // Default and EV6 cutoff; profiles may set their own (PreconditioningProfile.warmThresholdC).
    static final int EXPECTED_HEATING_THRESHOLD_C = 20;
    static Integer decode(int[] values) {
        if (values == null || values.length != 8) return null;
        // Plausibility envelope, not a calibration claim. Reject reserved byte
        // values and malformed SOC (index 0, XEV_SOCDIS). Exact profiles only.
        if (values[0] < 0 || values[0] > 200 || values[1] < -40 || values[1] > 60) return null;
        return values[1];
    }
    /**
     * DATC_OUT_TEMP_SNSR, index 4 of the same array: the car's outside-air sensor.
     * raw / 2 − 40 is the usual Hyundai DATC scaling (fixtures: 108 → 14 °C, 113 → 16.5 °C).
     * UNVERIFIED against the car's own display; the scheduler shows it so owners can compare.
     * Only read from an array whose battery fields already decode.
     */
    static Integer decodeOutside(int[] values) {
        Float precise = decodeOutsidePrecise(values);
        return precise == null ? null : Math.round(precise);
    }
    /** Half-degree °C outside-air temperature from index 4 (DATC_OUT_TEMP_SNSR). */
    static Float decodeOutsidePrecise(int[] values) {
        if (decode(values) == null) return null;
        int raw = values[4];
        if (raw <= 0 || raw >= 255) return null;
        float celsius = raw / 2f - 40f;
        return celsius < -40f || celsius > 60f ? null : celsius;
    }
    /** Display SoC percentage (0.0–100.0%) from index 0 (XEV_SOCDIS, 0.5% steps). */
    static Float decodeSocPercent(int[] values) {
        if (decode(values) == null) return null;
        return values[0] / 2f;
    }
    /** Cluster conditioning indicator (0 or 1) from index 5 (VCU_BATT_COND_IND_STA). */
    static Integer decodeClusterIndicator(int[] values) {
        if (decode(values) == null) return null;
        int raw = values[5];
        return raw == 0 || raw == 1 ? raw : null;
    }
    /** One cluster reply: pack minimum, optional pack maximum, outside air, SoC, indicator. Any may be null. */
    static final class Sample {
        static final Sample EMPTY = new Sample(null, null, null, null, null, null);
        final Integer minimumC, maximumC, outsideC;
        final Float outsidePreciseC, socPercent;
        final Integer clusterIndicator;
        Sample(Integer minimumC, Integer maximumC, Integer outsideC) {
            this(minimumC, maximumC, outsideC, outsideC == null ? null : outsideC.floatValue(), null, null);
        }
        Sample(Integer minimumC, Integer maximumC, Integer outsideC,
               Float outsidePreciseC, Float socPercent, Integer clusterIndicator) {
            this.minimumC = minimumC; this.maximumC = maximumC; this.outsideC = outsideC;
            this.outsidePreciseC = outsidePreciseC != null ? outsidePreciseC
                : (outsideC == null ? null : outsideC.floatValue());
            this.socPercent = socPercent;
            this.clusterIndicator = clusterIndicator;
        }
    }
    static boolean isWarm(Integer celsius, int thresholdC) {
        return celsius != null && celsius >= thresholdC && celsius <= 60;
    }
}
