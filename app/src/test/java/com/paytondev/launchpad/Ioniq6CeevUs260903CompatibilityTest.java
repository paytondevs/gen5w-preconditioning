package com.paytondev.launchpad;

import org.junit.Test;
import static org.junit.Assert.*;

public class Ioniq6CeevUs260903CompatibilityTest {
    private static boolean ioniq6Ceev(int sdk, String device, String software, String framework, String service) {
        return PreconditioningProfile.matchesFirmware(sdk, device, software, framework, service);
    }
    @Test public void exactCollectedIoniq6CeevUs260903FirmwareMatches() {
        assertTrue(PreconditioningProfile.supportsDevice(19, "wp_daudioplus_ceev_us"));
        assertTrue(ioniq6Ceev(19, "wp_daudioplus_ceev_us", "CEEV.USA.0000.V016.010.260903",
            "c2d3ae2375ed96f951f4eb4f29f15424d58779c18148a6ab08e491703ea96f2e",
            "c06c9dc292371a7614ff037755b8e62d9fe4afa05141f1f6688f9c37bc722664"));
        // Same device as CEEV US 260507, so two minutes and 20°C apply.
        assertEquals(2 * 60 * 1000L, PreconditioningProfile.activationTimeoutMs("wp_daudioplus_ceev_us"));
        assertEquals(20, PreconditioningProfile.warmThresholdC("wp_daudioplus_ceev_us"));
    }
    @Test public void mismatchedApiDeviceSoftwareOrEitherHashCannotEnableIoniq6CeevUs260903() {
        String device = PreconditioningProfile.IONIQ6_CEEV_US_DEVICE;
        String software = PreconditioningProfile.IONIQ6_CEEV_US_260903_SOFTWARE;
        String framework = PreconditioningProfile.IONIQ6_CEEV_US_260903_FRAMEWORK_SHA256;
        String service = PreconditioningProfile.IONIQ6_CEEV_US_260903_SERVICE_SHA256;
        assertFalse(ioniq6Ceev(20, device, software, framework, service));
        assertFalse(ioniq6Ceev(19, "wp_daudioplus_ceev_us_can", software, framework, service));
        assertFalse(ioniq6Ceev(19, PreconditioningProfile.IONIQ5_NEEV23_US_DEVICE, software, framework, service));
        assertFalse(ioniq6Ceev(19, PreconditioningProfile.IONIQ5_NEEV_US_DEVICE, software, framework, service));
        assertFalse(ioniq6Ceev(19, PreconditioningProfile.IONIQ5_NEEV_CA_DEVICE, software, framework, service));
        assertFalse(ioniq6Ceev(19, PreconditioningProfile.EV6_DEVICE, software, framework, service));
        assertFalse(ioniq6Ceev(19, PreconditioningProfile.IONIQ5_NEEV_KR_DEVICE, software, framework, service));
        assertFalse(ioniq6Ceev(19, PreconditioningProfile.EV6_CVEV_KR_DEVICE, software, framework, service));
        assertFalse(ioniq6Ceev(19, device, "CEEV.USA.0000.V016.010.999999", framework, service));
        // The displayed version (ro.build.product2 / ro.build.product3) is not the checked property.
        assertFalse(ioniq6Ceev(19, device, "CEEV.USA.S5W_M.V016.010.260903", framework, service));
        assertFalse(ioniq6Ceev(19, device, "", framework, service));
        assertFalse(ioniq6Ceev(19, device, null, framework, service));
        assertFalse(ioniq6Ceev(19, device, software, "unknown", service));
        assertFalse(ioniq6Ceev(19, device, software, framework, "unknown"));
        assertFalse(ioniq6Ceev(19, device, software, null, null));
        // Each hash pair only counts together: no mixing with CEEV US 260507 or Ioniq 5 260903 files.
        assertFalse(ioniq6Ceev(19, device, software, framework, PreconditioningProfile.IONIQ6_CEEV_US_SERVICE_SHA256));
        assertFalse(ioniq6Ceev(19, device, software, PreconditioningProfile.IONIQ6_CEEV_US_FRAMEWORK_SHA256, service));
        assertFalse(ioniq6Ceev(19, device, software,
            PreconditioningProfile.IONIQ6_CEEV_US_FRAMEWORK_SHA256, PreconditioningProfile.IONIQ6_CEEV_US_SERVICE_SHA256));
        assertFalse(ioniq6Ceev(19, device, software,
            PreconditioningProfile.IONIQ5_NEEV23_US_260903_FRAMEWORK_SHA256, PreconditioningProfile.IONIQ5_NEEV23_US_260903_SERVICE_SHA256));
    }
    @Test public void otherIdentitiesCannotUseTheIoniq6CeevUs260903Files() {
        String framework = PreconditioningProfile.IONIQ6_CEEV_US_260903_FRAMEWORK_SHA256;
        String service = PreconditioningProfile.IONIQ6_CEEV_US_260903_SERVICE_SHA256;
        // Same device on its 260507 release.
        assertFalse(ioniq6Ceev(19, PreconditioningProfile.IONIQ6_CEEV_US_DEVICE, PreconditioningProfile.IONIQ6_CEEV_US_SOFTWARE,
            framework, service));
        // Other head units on their own exact identities.
        assertFalse(ioniq6Ceev(19, PreconditioningProfile.IONIQ5_NEEV23_US_DEVICE, PreconditioningProfile.IONIQ5_NEEV23_US_260903_SOFTWARE,
            framework, service));
        assertFalse(ioniq6Ceev(19, PreconditioningProfile.IONIQ5_NEEV_US_DEVICE, PreconditioningProfile.IONIQ5_NEEV_US_260903_SOFTWARE,
            framework, service));
        assertFalse(ioniq6Ceev(19, PreconditioningProfile.IONIQ5_NEEV_CA_DEVICE, PreconditioningProfile.IONIQ5_NEEV_CA_SOFTWARE,
            framework, service));
        assertFalse(ioniq6Ceev(19, PreconditioningProfile.EV6_DEVICE, PreconditioningProfile.EV6_SOFTWARE, framework, service));
    }
    @Test public void ioniq6CeevUs260903DoesNotChangeTheOtherProfiles() {
        // CEEV US 260507 still matches its own software and hashes.
        assertTrue(ioniq6Ceev(19, PreconditioningProfile.IONIQ6_CEEV_US_DEVICE, PreconditioningProfile.IONIQ6_CEEV_US_SOFTWARE,
            PreconditioningProfile.IONIQ6_CEEV_US_FRAMEWORK_SHA256, PreconditioningProfile.IONIQ6_CEEV_US_SERVICE_SHA256));
        assertTrue(ioniq6Ceev(19, PreconditioningProfile.IONIQ5_NEEV23_US_DEVICE, PreconditioningProfile.IONIQ5_NEEV23_US_260903_SOFTWARE,
            PreconditioningProfile.IONIQ5_NEEV23_US_260903_FRAMEWORK_SHA256, PreconditioningProfile.IONIQ5_NEEV23_US_260903_SERVICE_SHA256));
        assertTrue(ioniq6Ceev(19, PreconditioningProfile.IONIQ5_NEEV_US_DEVICE, PreconditioningProfile.IONIQ5_NEEV_US_260903_SOFTWARE,
            PreconditioningProfile.IONIQ5_NEEV23_US_260903_FRAMEWORK_SHA256, PreconditioningProfile.IONIQ5_NEEV23_US_260903_SERVICE_SHA256));
        assertTrue(ioniq6Ceev(19, PreconditioningProfile.IONIQ5_NEEV_CA_DEVICE, PreconditioningProfile.IONIQ5_NEEV_CA_SOFTWARE,
            PreconditioningProfile.IONIQ5_NEEV23_US_260903_FRAMEWORK_SHA256, PreconditioningProfile.IONIQ5_NEEV23_US_260903_SERVICE_SHA256));
        assertTrue(ioniq6Ceev(19, PreconditioningProfile.EV6_DEVICE, PreconditioningProfile.EV6_SOFTWARE,
            PreconditioningProfile.EV6_FRAMEWORK_SHA256, PreconditioningProfile.EV6_SERVICE_SHA256));
        assertTrue(ioniq6Ceev(19, PreconditioningProfile.IONIQ5_NEEV_KR_DEVICE, PreconditioningProfile.IONIQ5_NEEV_KR_SOFTWARE,
            PreconditioningProfile.IONIQ5_NEEV_KR_FRAMEWORK_SHA256, PreconditioningProfile.IONIQ5_NEEV_KR_SERVICE_SHA256));
        assertTrue(ioniq6Ceev(19, PreconditioningProfile.EV6_CVEV_KR_DEVICE, PreconditioningProfile.EV6_CVEV_KR_SOFTWARE,
            PreconditioningProfile.EV6_CVEV_KR_FRAMEWORK_SHA256, PreconditioningProfile.EV6_CVEV_KR_SERVICE_SHA256));
    }
}
