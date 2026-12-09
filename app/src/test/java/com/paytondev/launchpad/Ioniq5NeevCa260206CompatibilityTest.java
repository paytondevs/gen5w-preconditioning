package com.paytondev.launchpad;

import org.junit.Test;
import static org.junit.Assert.*;

public class Ioniq5NeevCa260206CompatibilityTest {
    private static boolean ca(int sdk, String device, String software, String framework, String service) {
        return PreconditioningProfile.matchesFirmware(sdk, device, software, framework, service);
    }
    @Test public void exactCollectedIoniq5NeevCa260206FirmwareMatches() {
        assertTrue(PreconditioningProfile.supportsDevice(19, "wp_daudioplus_neev_ca"));
        assertTrue(ca(19, "wp_daudioplus_neev_ca", "NEEV.CAN.0000.V015.011.260206",
            "301b134d231b1ca1d0aa75ae090d219ac963fc935c3f3bc0b3b1393c6614703e",
            "efb949ec92fff388cbbb78e5bf4e16df3cc8d417dbf5cb5e87e62fb46d542549"));
        // Same NEEV CA device, so the Ioniq 5 two minutes and 21°C apply.
        assertEquals(2 * 60 * 1000L, PreconditioningProfile.activationTimeoutMs("wp_daudioplus_neev_ca"));
        assertEquals(21, PreconditioningProfile.warmThresholdC("wp_daudioplus_neev_ca"));
    }
    @Test public void mismatchedApiDeviceSoftwareOrEitherHashCannotEnableIoniq5NeevCa260206() {
        String device = PreconditioningProfile.IONIQ5_NEEV_CA_DEVICE,
            software = PreconditioningProfile.IONIQ5_NEEV_CA_260206_SOFTWARE;
        String framework = PreconditioningProfile.IONIQ5_NEEV23_US_260206_FRAMEWORK_SHA256,
            service = PreconditioningProfile.IONIQ5_NEEV23_US_260206_SERVICE_SHA256;
        assertFalse(ca(20, device, software, framework, service));
        assertFalse(ca(19, "wp_daudioplus_neev_ca_knob", software, framework, service));
        assertFalse(ca(19, PreconditioningProfile.IONIQ5_NEEV_US_DEVICE, software, framework, service));
        assertFalse(ca(19, PreconditioningProfile.IONIQ5_NEEV23_US_DEVICE, software, framework, service));
        assertFalse(ca(19, PreconditioningProfile.IONIQ5_NEEV_KR_DEVICE, software, framework, service));
        assertFalse(ca(19, PreconditioningProfile.EV6_DEVICE, software, framework, service));
        assertFalse(ca(19, device, "NEEV.CAN.0000.V015.011.999999", framework, service));
        assertFalse(ca(19, device, "NEEV.CAN.0000.V015.011.260226", framework, service));
        // The settings screen shows ro.build.product2; the profile needs ro.build.product.
        assertFalse(ca(19, device, "NEEV.CAN.S5W_M.V015.011.260206", framework, service));
        assertFalse(ca(19, device, "", framework, service));
        assertFalse(ca(19, device, null, framework, service));
        assertFalse(ca(19, device, software, "unknown", service));
        assertFalse(ca(19, device, software, framework, "unknown"));
        assertFalse(ca(19, device, software, null, null));
        // The hash pair only counts together: no mixing with the 260903 or 260507 files.
        assertFalse(ca(19, device, software, framework, PreconditioningProfile.IONIQ5_NEEV23_US_260903_SERVICE_SHA256));
        assertFalse(ca(19, device, software, PreconditioningProfile.IONIQ5_NEEV23_US_260903_FRAMEWORK_SHA256, service));
        assertFalse(ca(19, device, software, framework, PreconditioningProfile.IONIQ5_NEEV23_US_SERVICE_SHA256));
        assertFalse(ca(19, device, software, PreconditioningProfile.IONIQ5_NEEV23_US_FRAMEWORK_SHA256, service));
        // The 260206 software doesn't unlock the 260903 or 260507 files either.
        assertFalse(ca(19, device, software,
            PreconditioningProfile.IONIQ5_NEEV23_US_260903_FRAMEWORK_SHA256,
            PreconditioningProfile.IONIQ5_NEEV23_US_260903_SERVICE_SHA256));
        assertFalse(ca(19, device, software,
            PreconditioningProfile.IONIQ5_NEEV23_US_FRAMEWORK_SHA256,
            PreconditioningProfile.IONIQ5_NEEV23_US_SERVICE_SHA256));
        // Nor does the 260903 software unlock the 260206 files.
        assertFalse(ca(19, device, PreconditioningProfile.IONIQ5_NEEV_CA_SOFTWARE, framework, service));
    }
    @Test public void otherIdentitiesCannotUseTheIoniq5NeevCa260206Software() {
        String framework = PreconditioningProfile.IONIQ5_NEEV23_US_260206_FRAMEWORK_SHA256,
            service = PreconditioningProfile.IONIQ5_NEEV23_US_260206_SERVICE_SHA256;
        // The US NEEV device doesn't accept the CAN string, even with the same files.
        assertFalse(ca(19, PreconditioningProfile.IONIQ5_NEEV_US_DEVICE, PreconditioningProfile.IONIQ5_NEEV_CA_260206_SOFTWARE,
            framework, service));
        // Nor does NEEV23 US.
        assertFalse(ca(19, PreconditioningProfile.IONIQ5_NEEV23_US_DEVICE, PreconditioningProfile.IONIQ5_NEEV_CA_260206_SOFTWARE,
            framework, service));
        // The CA device doesn't accept the US 260206 string.
        assertFalse(ca(19, PreconditioningProfile.IONIQ5_NEEV_CA_DEVICE, PreconditioningProfile.IONIQ5_NEEV23_US_260206_SOFTWARE,
            framework, service));
    }
    @Test public void ioniq5NeevCa260206DoesNotChangeTheOtherProfiles() {
        assertTrue(ca(19, PreconditioningProfile.IONIQ5_NEEV_CA_DEVICE, PreconditioningProfile.IONIQ5_NEEV_CA_SOFTWARE,
            PreconditioningProfile.IONIQ5_NEEV23_US_260903_FRAMEWORK_SHA256, PreconditioningProfile.IONIQ5_NEEV23_US_260903_SERVICE_SHA256));
        assertTrue(ca(19, PreconditioningProfile.IONIQ5_NEEV23_US_DEVICE, PreconditioningProfile.IONIQ5_NEEV23_US_260206_SOFTWARE,
            PreconditioningProfile.IONIQ5_NEEV23_US_260206_FRAMEWORK_SHA256, PreconditioningProfile.IONIQ5_NEEV23_US_260206_SERVICE_SHA256));
        assertTrue(ca(19, PreconditioningProfile.IONIQ5_NEEV_US_DEVICE, PreconditioningProfile.IONIQ5_NEEV_US_SOFTWARE,
            PreconditioningProfile.IONIQ5_NEEV23_US_FRAMEWORK_SHA256, PreconditioningProfile.IONIQ5_NEEV23_US_SERVICE_SHA256));
        assertTrue(ca(19, PreconditioningProfile.IONIQ5_NEEV_US_DEVICE, PreconditioningProfile.IONIQ5_NEEV_US_260903_SOFTWARE,
            PreconditioningProfile.IONIQ5_NEEV23_US_260903_FRAMEWORK_SHA256, PreconditioningProfile.IONIQ5_NEEV23_US_260903_SERVICE_SHA256));
        assertTrue(ca(19, PreconditioningProfile.EV6_DEVICE, PreconditioningProfile.EV6_SOFTWARE,
            PreconditioningProfile.EV6_FRAMEWORK_SHA256, PreconditioningProfile.EV6_SERVICE_SHA256));
        assertTrue(ca(19, PreconditioningProfile.IONIQ6_CEEV_US_DEVICE, PreconditioningProfile.IONIQ6_CEEV_US_SOFTWARE,
            PreconditioningProfile.IONIQ6_CEEV_US_FRAMEWORK_SHA256, PreconditioningProfile.IONIQ6_CEEV_US_SERVICE_SHA256));
        assertTrue(ca(19, PreconditioningProfile.IONIQ5_NEEV_KR_DEVICE, PreconditioningProfile.IONIQ5_NEEV_KR_SOFTWARE,
            PreconditioningProfile.IONIQ5_NEEV_KR_FRAMEWORK_SHA256, PreconditioningProfile.IONIQ5_NEEV_KR_SERVICE_SHA256));
    }
}
