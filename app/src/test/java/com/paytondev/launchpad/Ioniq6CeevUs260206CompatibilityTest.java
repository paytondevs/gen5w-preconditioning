package com.paytondev.launchpad;

import org.junit.Test;
import static org.junit.Assert.*;

public class Ioniq6CeevUs260206CompatibilityTest {
    private static boolean ioniq6(int sdk, String device, String software, String framework, String service) {
        return PreconditioningProfile.matchesFirmware(sdk, device, software, framework, service);
    }
    @Test public void exactCollectedIoniq6CeevUs260206FirmwareMatches() {
        assertTrue(PreconditioningProfile.supportsDevice(19, "wp_daudioplus_ceev_us"));
        assertTrue(ioniq6(19, "wp_daudioplus_ceev_us", "CEEV.USA.0000.V015.011.260206",
            "0eee07a43891c97ee87721965014d22611b5f49785a2e959b891a7e6f8c70681",
            "f2d869607dae1440607e5b5b12f77077d4dc747838adf93ed31e9b1c741e07ed"));
        // Same device as CEEV US 260507, so two minutes and 20°C apply.
        assertEquals(2 * 60 * 1000L, PreconditioningProfile.activationTimeoutMs("wp_daudioplus_ceev_us"));
        assertEquals(20, PreconditioningProfile.warmThresholdC("wp_daudioplus_ceev_us"));
    }
    @Test public void mismatchedApiDeviceSoftwareOrEitherHashCannotEnableIoniq6CeevUs260206() {
        String device = PreconditioningProfile.IONIQ6_CEEV_US_DEVICE;
        String software = PreconditioningProfile.IONIQ6_CEEV_US_260206_SOFTWARE;
        String framework = PreconditioningProfile.IONIQ6_CEEV_US_260206_FRAMEWORK_SHA256;
        String service = PreconditioningProfile.IONIQ6_CEEV_US_260206_SERVICE_SHA256;
        assertFalse(ioniq6(20, device, software, framework, service));
        assertFalse(ioniq6(19, "wp_daudioplus_ceev_us_can", software, framework, service));
        assertFalse(ioniq6(19, "wp_daudioplus_ceev_us_knob", software, framework, service));
        assertFalse(ioniq6(19, PreconditioningProfile.EV6_DEVICE, software, framework, service));
        assertFalse(ioniq6(19, PreconditioningProfile.IONIQ5_NEEV23_US_DEVICE, software, framework, service));
        assertFalse(ioniq6(19, PreconditioningProfile.IONIQ5_NEEV_US_DEVICE, software, framework, service));
        assertFalse(ioniq6(19, PreconditioningProfile.IONIQ5_NEEV_CA_DEVICE, software, framework, service));
        assertFalse(ioniq6(19, PreconditioningProfile.IONIQ5_NEEV_KR_DEVICE, software, framework, service));
        assertFalse(ioniq6(19, PreconditioningProfile.EV6_CVEV_KR_DEVICE, software, framework, service));
        assertFalse(ioniq6(19, null, software, framework, service));
        assertFalse(ioniq6(19, device, "CEEV.USA.0000.V015.011.999999", framework, service));
        // The displayed version (ro.build.product2 / ro.build.product3) is not the checked property.
        assertFalse(ioniq6(19, device, "CEEV.USA.S5W_M.V015.011.260206", framework, service));
        assertFalse(ioniq6(19, device, "", framework, service));
        assertFalse(ioniq6(19, device, null, framework, service));
        assertFalse(ioniq6(19, device, software, "unknown", service));
        assertFalse(ioniq6(19, device, software, framework, "unknown"));
        assertFalse(ioniq6(19, device, software, null, null));
        // Each hash pair only counts together: no mixing with CEEV US 260507 files.
        assertFalse(ioniq6(19, device, software, framework, PreconditioningProfile.IONIQ6_CEEV_US_SERVICE_SHA256));
        assertFalse(ioniq6(19, device, software, PreconditioningProfile.IONIQ6_CEEV_US_FRAMEWORK_SHA256, service));
        // The 260206 software doesn't unlock the 260507 or other profiles' files either.
        assertFalse(ioniq6(19, device, software,
            PreconditioningProfile.IONIQ6_CEEV_US_FRAMEWORK_SHA256, PreconditioningProfile.IONIQ6_CEEV_US_SERVICE_SHA256));
        assertFalse(ioniq6(19, device, software,
            PreconditioningProfile.IONIQ5_NEEV23_US_260206_FRAMEWORK_SHA256, PreconditioningProfile.IONIQ5_NEEV23_US_260206_SERVICE_SHA256));
        assertFalse(ioniq6(19, device, software,
            PreconditioningProfile.EV6_FRAMEWORK_SHA256, PreconditioningProfile.EV6_SERVICE_SHA256));
    }
    @Test public void otherIdentitiesCannotUseTheIoniq6CeevUs260206Files() {
        String framework = PreconditioningProfile.IONIQ6_CEEV_US_260206_FRAMEWORK_SHA256;
        String service = PreconditioningProfile.IONIQ6_CEEV_US_260206_SERVICE_SHA256;
        // Same device on its 260507 release or another software string.
        assertFalse(ioniq6(19, PreconditioningProfile.IONIQ6_CEEV_US_DEVICE, PreconditioningProfile.IONIQ6_CEEV_US_SOFTWARE,
            framework, service));
        assertFalse(ioniq6(19, PreconditioningProfile.IONIQ6_CEEV_US_DEVICE, PreconditioningProfile.IONIQ5_NEEV23_US_260206_SOFTWARE,
            framework, service));
        // Other head units on their own exact identities.
        assertFalse(ioniq6(19, PreconditioningProfile.EV6_DEVICE, PreconditioningProfile.EV6_SOFTWARE,
            framework, service));
        assertFalse(ioniq6(19, PreconditioningProfile.IONIQ5_NEEV23_US_DEVICE, PreconditioningProfile.IONIQ5_NEEV23_US_260206_SOFTWARE,
            framework, service));
        assertFalse(ioniq6(19, PreconditioningProfile.IONIQ5_NEEV_US_DEVICE, PreconditioningProfile.IONIQ5_NEEV_US_SOFTWARE,
            framework, service));
        assertFalse(ioniq6(19, PreconditioningProfile.IONIQ5_NEEV_CA_DEVICE, PreconditioningProfile.IONIQ5_NEEV_CA_SOFTWARE,
            framework, service));
        assertFalse(ioniq6(19, PreconditioningProfile.IONIQ5_NEEV_KR_DEVICE, PreconditioningProfile.IONIQ5_NEEV_KR_SOFTWARE,
            framework, service));
        assertFalse(ioniq6(19, PreconditioningProfile.EV6_CVEV_KR_DEVICE, PreconditioningProfile.EV6_CVEV_KR_SOFTWARE,
            framework, service));
    }
    @Test public void ioniq6CeevUs260206DoesNotChangeTheOtherProfiles() {
        assertTrue(ioniq6(19, PreconditioningProfile.IONIQ6_CEEV_US_DEVICE, PreconditioningProfile.IONIQ6_CEEV_US_SOFTWARE,
            PreconditioningProfile.IONIQ6_CEEV_US_FRAMEWORK_SHA256, PreconditioningProfile.IONIQ6_CEEV_US_SERVICE_SHA256));
        assertTrue(ioniq6(19, PreconditioningProfile.EV6_DEVICE, PreconditioningProfile.EV6_SOFTWARE,
            PreconditioningProfile.EV6_FRAMEWORK_SHA256, PreconditioningProfile.EV6_SERVICE_SHA256));
        assertTrue(ioniq6(19, PreconditioningProfile.IONIQ5_NEEV23_US_DEVICE, PreconditioningProfile.IONIQ5_NEEV23_US_SOFTWARE,
            PreconditioningProfile.IONIQ5_NEEV23_US_FRAMEWORK_SHA256, PreconditioningProfile.IONIQ5_NEEV23_US_SERVICE_SHA256));
        assertTrue(ioniq6(19, PreconditioningProfile.IONIQ5_NEEV_US_DEVICE, PreconditioningProfile.IONIQ5_NEEV_US_SOFTWARE,
            PreconditioningProfile.IONIQ5_NEEV23_US_FRAMEWORK_SHA256, PreconditioningProfile.IONIQ5_NEEV23_US_SERVICE_SHA256));
        assertTrue(ioniq6(19, PreconditioningProfile.IONIQ5_NEEV_CA_DEVICE, PreconditioningProfile.IONIQ5_NEEV_CA_SOFTWARE,
            PreconditioningProfile.IONIQ5_NEEV23_US_260903_FRAMEWORK_SHA256, PreconditioningProfile.IONIQ5_NEEV23_US_260903_SERVICE_SHA256));
        assertTrue(ioniq6(19, PreconditioningProfile.IONIQ5_NEEV_KR_DEVICE, PreconditioningProfile.IONIQ5_NEEV_KR_SOFTWARE,
            PreconditioningProfile.IONIQ5_NEEV_KR_FRAMEWORK_SHA256, PreconditioningProfile.IONIQ5_NEEV_KR_SERVICE_SHA256));
        assertTrue(ioniq6(19, PreconditioningProfile.EV6_CVEV_KR_DEVICE, PreconditioningProfile.EV6_CVEV_KR_SOFTWARE,
            PreconditioningProfile.EV6_CVEV_KR_FRAMEWORK_SHA256, PreconditioningProfile.EV6_CVEV_KR_SERVICE_SHA256));
    }
}
