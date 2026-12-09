package com.paytondev.launchpad;

import org.junit.Test;
import static org.junit.Assert.*;

public class Ioniq5NeevUs251120CompatibilityTest {
    private static boolean neev(int sdk, String device, String software, String framework, String service) {
        return PreconditioningProfile.matchesFirmware(sdk, device, software, framework, service);
    }
    @Test public void exactCollectedIoniq5NeevUs251120FirmwareMatches() {
        assertTrue(PreconditioningProfile.supportsDevice(19, "wp_daudioplus_neev_us"));
        assertTrue(neev(19, "wp_daudioplus_neev_us", "NEEV.USA.0000.V014.011.251120",
            "adf81f0967b6ea400bea54b70ea0bba65bce98b10da19f9765ee8fe80efe17c1",
            "f6dd0c443217ac2f15437d9843f4cff53b63d9aa74e88b28ca0f934dd68d22ab"));
        // Same device as NEEV US 260507, so the Ioniq 5 two minutes and 21°C apply.
        assertEquals(2 * 60 * 1000L, PreconditioningProfile.activationTimeoutMs("wp_daudioplus_neev_us"));
        assertEquals(21, PreconditioningProfile.warmThresholdC("wp_daudioplus_neev_us"));
    }
    @Test public void mismatchedApiDeviceSoftwareOrEitherHashCannotEnableIoniq5NeevUs251120() {
        String device = PreconditioningProfile.IONIQ5_NEEV_US_DEVICE, software = PreconditioningProfile.IONIQ5_NEEV_US_251120_SOFTWARE;
        String framework = PreconditioningProfile.IONIQ5_NEEV23_US_251120_FRAMEWORK_SHA256,
            service = PreconditioningProfile.IONIQ5_NEEV23_US_251120_SERVICE_SHA256;
        assertFalse(neev(20, device, software, framework, service));
        assertFalse(neev(19, "wp_daudioplus_neev_us_can", software, framework, service));
        assertFalse(neev(19, PreconditioningProfile.IONIQ5_NEEV23_US_DEVICE, software, framework, service));
        assertFalse(neev(19, PreconditioningProfile.IONIQ5_NEEV_CA_DEVICE, software, framework, service));
        assertFalse(neev(19, PreconditioningProfile.IONIQ5_NEEV_KR_DEVICE, software, framework, service));
        assertFalse(neev(19, PreconditioningProfile.EV6_DEVICE, software, framework, service));
        assertFalse(neev(19, device, "NEEV.USA.0000.V014.011.999999", framework, service));
        assertFalse(neev(19, device, "NEEV.USA.S5W_M.V014.011.251120", framework, service));
        assertFalse(neev(19, device, "", framework, service));
        assertFalse(neev(19, device, null, framework, service));
        assertFalse(neev(19, device, software, "unknown", service));
        assertFalse(neev(19, device, software, framework, "unknown"));
        assertFalse(neev(19, device, software, null, null));
        // The hash pair only counts together: no mixing with the 260507 or 260903 files.
        assertFalse(neev(19, device, software, framework, PreconditioningProfile.IONIQ5_NEEV23_US_SERVICE_SHA256));
        assertFalse(neev(19, device, software, PreconditioningProfile.IONIQ5_NEEV23_US_FRAMEWORK_SHA256, service));
        assertFalse(neev(19, device, software, framework, PreconditioningProfile.IONIQ5_NEEV23_US_260903_SERVICE_SHA256));
        assertFalse(neev(19, device, software, PreconditioningProfile.IONIQ5_NEEV23_US_260903_FRAMEWORK_SHA256, service));
        // The 251120 software doesn't unlock the 260507, 260903 or 240822 files either.
        assertFalse(neev(19, device, software,
            PreconditioningProfile.IONIQ5_NEEV23_US_FRAMEWORK_SHA256, PreconditioningProfile.IONIQ5_NEEV23_US_SERVICE_SHA256));
        assertFalse(neev(19, device, software,
            PreconditioningProfile.IONIQ5_NEEV23_US_260903_FRAMEWORK_SHA256, PreconditioningProfile.IONIQ5_NEEV23_US_260903_SERVICE_SHA256));
        assertFalse(neev(19, device, software,
            PreconditioningProfile.IONIQ5_NEEV_US_240822_FRAMEWORK_SHA256, PreconditioningProfile.IONIQ5_NEEV_US_240822_SERVICE_SHA256));
    }
    @Test public void otherIdentitiesCannotUseTheIoniq5NeevUs251120Software() {
        String framework = PreconditioningProfile.IONIQ5_NEEV23_US_251120_FRAMEWORK_SHA256,
            service = PreconditioningProfile.IONIQ5_NEEV23_US_251120_SERVICE_SHA256;
        // The NEEV US 260507, 260903 and 240822 software strings still need their own files.
        assertFalse(neev(19, PreconditioningProfile.IONIQ5_NEEV_US_DEVICE, PreconditioningProfile.IONIQ5_NEEV_US_SOFTWARE,
            framework, service));
        assertFalse(neev(19, PreconditioningProfile.IONIQ5_NEEV_US_DEVICE, PreconditioningProfile.IONIQ5_NEEV_US_260903_SOFTWARE,
            framework, service));
        assertFalse(neev(19, PreconditioningProfile.IONIQ5_NEEV_US_DEVICE, PreconditioningProfile.IONIQ5_NEEV_US_240822_SOFTWARE,
            framework, service));
        // NEEV23 US doesn't accept the NEEV US string, even with the same files.
        assertFalse(neev(19, PreconditioningProfile.IONIQ5_NEEV23_US_DEVICE, PreconditioningProfile.IONIQ5_NEEV_US_251120_SOFTWARE,
            framework, service));
    }
    @Test public void ioniq5NeevUs251120DoesNotChangeTheOtherProfiles() {
        assertTrue(neev(19, PreconditioningProfile.IONIQ5_NEEV_US_DEVICE, PreconditioningProfile.IONIQ5_NEEV_US_SOFTWARE,
            PreconditioningProfile.IONIQ5_NEEV23_US_FRAMEWORK_SHA256, PreconditioningProfile.IONIQ5_NEEV23_US_SERVICE_SHA256));
        assertTrue(neev(19, PreconditioningProfile.IONIQ5_NEEV_US_DEVICE, PreconditioningProfile.IONIQ5_NEEV_US_260903_SOFTWARE,
            PreconditioningProfile.IONIQ5_NEEV23_US_260903_FRAMEWORK_SHA256, PreconditioningProfile.IONIQ5_NEEV23_US_260903_SERVICE_SHA256));
        assertTrue(neev(19, PreconditioningProfile.IONIQ5_NEEV_US_DEVICE, PreconditioningProfile.IONIQ5_NEEV_US_240822_SOFTWARE,
            PreconditioningProfile.IONIQ5_NEEV_US_240822_FRAMEWORK_SHA256, PreconditioningProfile.IONIQ5_NEEV_US_240822_SERVICE_SHA256));
        assertTrue(neev(19, PreconditioningProfile.IONIQ5_NEEV23_US_DEVICE, PreconditioningProfile.IONIQ5_NEEV23_US_251120_SOFTWARE,
            PreconditioningProfile.IONIQ5_NEEV23_US_251120_FRAMEWORK_SHA256, PreconditioningProfile.IONIQ5_NEEV23_US_251120_SERVICE_SHA256));
        assertTrue(neev(19, PreconditioningProfile.IONIQ5_NEEV23_US_DEVICE, PreconditioningProfile.IONIQ5_NEEV23_US_260903_SOFTWARE,
            PreconditioningProfile.IONIQ5_NEEV23_US_260903_FRAMEWORK_SHA256, PreconditioningProfile.IONIQ5_NEEV23_US_260903_SERVICE_SHA256));
        assertTrue(neev(19, PreconditioningProfile.IONIQ5_NEEV23_US_DEVICE, PreconditioningProfile.IONIQ5_NEEV23_US_SOFTWARE,
            PreconditioningProfile.IONIQ5_NEEV23_US_FRAMEWORK_SHA256, PreconditioningProfile.IONIQ5_NEEV23_US_SERVICE_SHA256));
        assertTrue(neev(19, PreconditioningProfile.IONIQ5_NEEV_CA_DEVICE, PreconditioningProfile.IONIQ5_NEEV_CA_SOFTWARE,
            PreconditioningProfile.IONIQ5_NEEV23_US_260903_FRAMEWORK_SHA256, PreconditioningProfile.IONIQ5_NEEV23_US_260903_SERVICE_SHA256));
        assertTrue(neev(19, PreconditioningProfile.EV6_DEVICE, PreconditioningProfile.EV6_SOFTWARE,
            PreconditioningProfile.EV6_FRAMEWORK_SHA256, PreconditioningProfile.EV6_SERVICE_SHA256));
        assertTrue(neev(19, PreconditioningProfile.IONIQ6_CEEV_US_DEVICE, PreconditioningProfile.IONIQ6_CEEV_US_SOFTWARE,
            PreconditioningProfile.IONIQ6_CEEV_US_FRAMEWORK_SHA256, PreconditioningProfile.IONIQ6_CEEV_US_SERVICE_SHA256));
        assertTrue(neev(19, PreconditioningProfile.IONIQ5_NEEV_KR_DEVICE, PreconditioningProfile.IONIQ5_NEEV_KR_SOFTWARE,
            PreconditioningProfile.IONIQ5_NEEV_KR_FRAMEWORK_SHA256, PreconditioningProfile.IONIQ5_NEEV_KR_SERVICE_SHA256));
    }
}
