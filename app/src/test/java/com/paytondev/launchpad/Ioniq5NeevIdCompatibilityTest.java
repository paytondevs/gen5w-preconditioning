package com.paytondev.launchpad;

import org.junit.Test;
import static org.junit.Assert.*;

public class Ioniq5NeevIdCompatibilityTest {
    private static boolean ioniq5NeevId(int sdk, String device, String software, String framework, String service) {
        return PreconditioningProfile.matchesFirmware(sdk, device, software, framework, service);
    }
    @Test public void exactCollectedIoniq5NeevIdFirmwareMatches() {
        assertTrue(PreconditioningProfile.supportsDevice(19, "wp_daudioplus_neev_id"));
        assertTrue(ioniq5NeevId(19, "wp_daudioplus_neev_id", "NEEV.IDN.0000.V005.001.260907",
            "be4d928adc245c16f43c6585ee9c83366beee492b75bf80d688384d474bc67fe",
            "e771c1830a8ffa73b9f3fddc7535e585509cda2ab9735ab0570ab79a658b172d"));
        // A new device, so the Ioniq 5 two minutes and 21°C apply.
        assertEquals(2 * 60 * 1000L, PreconditioningProfile.activationTimeoutMs("wp_daudioplus_neev_id"));
        assertEquals(21, PreconditioningProfile.warmThresholdC("wp_daudioplus_neev_id"));
    }
    @Test public void mismatchedApiDeviceSoftwareOrEitherHashCannotEnableIoniq5NeevId() {
        String device = PreconditioningProfile.IONIQ5_NEEV_ID_DEVICE, software = PreconditioningProfile.IONIQ5_NEEV_ID_SOFTWARE;
        String framework = PreconditioningProfile.IONIQ5_NEEV_ID_FRAMEWORK_SHA256, service = PreconditioningProfile.IONIQ5_NEEV_ID_SERVICE_SHA256;
        assertFalse(PreconditioningProfile.supportsDevice(20, device));
        assertFalse(ioniq5NeevId(20, device, software, framework, service));
        assertFalse(ioniq5NeevId(19, "wp_daudioplus_neev_id_can", software, framework, service));
        assertFalse(ioniq5NeevId(19, "wp_daudioplus_neev_id_knob", software, framework, service));
        assertFalse(ioniq5NeevId(19, "wp_daudioplus_ecohmc_id", software, framework, service));
        assertFalse(ioniq5NeevId(19, device, "NEEV.IDN.0000.V005.001.999999", framework, service));
        // The displayed version (ro.build.product2) is not the checked property.
        assertFalse(ioniq5NeevId(19, device, "NEEV.IDN.S5W_M.V005.001.260907", framework, service));
        assertFalse(ioniq5NeevId(19, device, PreconditioningProfile.IONIQ5_NEEV_US_SOFTWARE, framework, service));
        assertFalse(ioniq5NeevId(19, device, "", framework, service));
        assertFalse(ioniq5NeevId(19, device, null, framework, service));
        assertFalse(ioniq5NeevId(19, device, software,
            PreconditioningProfile.IONIQ5_NEEV23_US_FRAMEWORK_SHA256, PreconditioningProfile.IONIQ5_NEEV23_US_SERVICE_SHA256));
        assertFalse(ioniq5NeevId(19, device, software,
            PreconditioningProfile.IONIQ5_NEEV_KR_FRAMEWORK_SHA256, PreconditioningProfile.IONIQ5_NEEV_KR_SERVICE_SHA256));
        assertFalse(ioniq5NeevId(19, device, software,
            PreconditioningProfile.EV6_FRAMEWORK_SHA256, PreconditioningProfile.EV6_SERVICE_SHA256));
        assertFalse(ioniq5NeevId(19, device, software, "unknown", service));
        assertFalse(ioniq5NeevId(19, device, software, framework, "unknown"));
        assertFalse(ioniq5NeevId(19, device, software, null, null));
        // Each hash pair only counts together: no mixing with another profile's files.
        assertFalse(ioniq5NeevId(19, device, software, framework, PreconditioningProfile.IONIQ5_NEEV_KR_SERVICE_SHA256));
        assertFalse(ioniq5NeevId(19, device, software, PreconditioningProfile.IONIQ5_NEEV_KR_FRAMEWORK_SHA256, service));
    }
    @Test public void ioniq5NeevIdFirmwareDoesNotChangeTheOtherProfiles() {
        String software = PreconditioningProfile.IONIQ5_NEEV_ID_SOFTWARE;
        String framework = PreconditioningProfile.IONIQ5_NEEV_ID_FRAMEWORK_SHA256, service = PreconditioningProfile.IONIQ5_NEEV_ID_SERVICE_SHA256;
        assertFalse(ioniq5NeevId(19, PreconditioningProfile.IONIQ5_NEEV_US_DEVICE, software, framework, service));
        assertFalse(ioniq5NeevId(19, PreconditioningProfile.IONIQ5_NEEV_US_DEVICE, PreconditioningProfile.IONIQ5_NEEV_US_SOFTWARE,
            framework, service));
        assertFalse(ioniq5NeevId(19, PreconditioningProfile.IONIQ5_NEEV23_US_DEVICE, software, framework, service));
        assertFalse(ioniq5NeevId(19, PreconditioningProfile.IONIQ5_NEEV_CA_DEVICE, software, framework, service));
        assertFalse(ioniq5NeevId(19, PreconditioningProfile.IONIQ5_NEEV_KR_DEVICE, software, framework, service));
        assertFalse(ioniq5NeevId(19, PreconditioningProfile.EV6_DEVICE, software, framework, service));
        assertFalse(ioniq5NeevId(19, PreconditioningProfile.IONIQ6_CEEV_US_DEVICE, software, framework, service));
        assertTrue(ioniq5NeevId(19, PreconditioningProfile.IONIQ5_NEEV_US_DEVICE, PreconditioningProfile.IONIQ5_NEEV_US_SOFTWARE,
            PreconditioningProfile.IONIQ5_NEEV23_US_FRAMEWORK_SHA256, PreconditioningProfile.IONIQ5_NEEV23_US_SERVICE_SHA256));
        assertTrue(ioniq5NeevId(19, PreconditioningProfile.IONIQ5_NEEV23_US_DEVICE, PreconditioningProfile.IONIQ5_NEEV23_US_260903_SOFTWARE,
            PreconditioningProfile.IONIQ5_NEEV23_US_260903_FRAMEWORK_SHA256, PreconditioningProfile.IONIQ5_NEEV23_US_260903_SERVICE_SHA256));
        assertTrue(ioniq5NeevId(19, PreconditioningProfile.IONIQ5_NEEV_CA_DEVICE, PreconditioningProfile.IONIQ5_NEEV_CA_SOFTWARE,
            PreconditioningProfile.IONIQ5_NEEV23_US_260903_FRAMEWORK_SHA256, PreconditioningProfile.IONIQ5_NEEV23_US_260903_SERVICE_SHA256));
        assertTrue(ioniq5NeevId(19, PreconditioningProfile.IONIQ5_NEEV_KR_DEVICE, PreconditioningProfile.IONIQ5_NEEV_KR_SOFTWARE,
            PreconditioningProfile.IONIQ5_NEEV_KR_FRAMEWORK_SHA256, PreconditioningProfile.IONIQ5_NEEV_KR_SERVICE_SHA256));
        assertTrue(ioniq5NeevId(19, PreconditioningProfile.EV6_DEVICE, PreconditioningProfile.EV6_SOFTWARE,
            PreconditioningProfile.EV6_FRAMEWORK_SHA256, PreconditioningProfile.EV6_SERVICE_SHA256));
        assertTrue(ioniq5NeevId(19, PreconditioningProfile.IONIQ6_CEEV_US_DEVICE, PreconditioningProfile.IONIQ6_CEEV_US_SOFTWARE,
            PreconditioningProfile.IONIQ6_CEEV_US_FRAMEWORK_SHA256, PreconditioningProfile.IONIQ6_CEEV_US_SERVICE_SHA256));
    }
}
