package com.paytondev.launchpad;

/** Only the firmware profile may translate these operations into OEM commands. */
interface VehiclePort {
    final class Reading {
        final int enabled, indicator, ready, failureRaw;
        Reading(int enabled, int indicator, int ready, int failureRaw) {
            this.enabled = enabled; this.indicator = indicator;
            this.ready = ready; this.failureRaw = failureRaw;
        }
    }
    String unavailableReason();
    /** True when the vehicle/firmware matches an inspected port in PreconditioningProfile. */
    default boolean isProfileVerified() { return true; }
    /** Stable identity of the current vehicle/firmware, used to re-prompt on firmware changes. */
    default String firmwareIdentity() { return ""; }
    Reading read() throws Exception;
    /** Optional one-shot precheck. Unknown never prevents a manual request. */
    default Integer readMinimumBatteryTemperatureC() { return null; }
    /** Display-only; never used for the warm advisory. */
    default Integer readMaximumBatteryTemperatureC() { return null; }
    /** One telemetry round trip for the display poll and the scheduler; outside air may be null. */
    default BatteryTemperature.Sample readTemperatures() {
        Integer minimum = readMinimumBatteryTemperatureC();
        return new BatteryTemperature.Sample(minimum, minimum == null ? null : readMaximumBatteryTemperatureC(), null);
    }
    void beginManual() throws Exception;
    void maintainManual() throws Exception;
    void stopAndRelease() throws Exception;
    long maintenanceIntervalMs();
    /** Cancel a request the car has not reported Active within this time. */
    default long activationTimeoutMs() { return PreconditioningController.ACTIVATION_TIMEOUT_MS; }
    /** Lowest minimum-temperature reading that shows the warm notice. */
    default int warmThresholdC() { return BatteryTemperature.EXPECTED_HEATING_THRESHOLD_C; }
}
