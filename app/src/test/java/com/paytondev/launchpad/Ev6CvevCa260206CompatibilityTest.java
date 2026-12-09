package com.paytondev.launchpad;

import org.junit.Test;
import static org.junit.Assert.*;

public class Ev6CvevCa260206CompatibilityTest {
    private static boolean ev6CvevCa(int sdk, String device, String software, String framework, String service) {
        return PreconditioningProfile.matchesFirmware(sdk, device, software, framework, service);
    }
    @Test public void exactCollectedEv6CvevCa260206FirmwareMatches() {
        assertTrue(PreconditioningProfile.supportsDevice(19, "wp_daudioplus_cvev_ca"));
        assertTrue(ev6CvevCa(19, "wp_daudioplus_cvev_ca", "CVEV.CAN.0000.V015.011.260206",
            "347d05034e6b25e38f8d0446a6e9f02f4c8f5b786c09e583a500235613514c18",
            "80bc04d04822464cfedb8878592f04eab8b16351be7aef6c70ff1ec9aa14d021"));
        // Its own device, outside the EV6 US branches: the two minutes every new port uses, and 21°C.
        assertEquals(2 * 60 * 1000L, PreconditioningProfile.activationTimeoutMs("wp_daudioplus_cvev_ca"));
        assertEquals(21, PreconditioningProfile.warmThresholdC("wp_daudioplus_cvev_ca"));
    }
    @Test public void mismatchedApiDeviceSoftwareOrEitherHashCannotEnableEv6CvevCa260206() {
        String device = PreconditioningProfile.EV6_CVEV_CA_DEVICE, software = PreconditioningProfile.EV6_CVEV_CA_260206_SOFTWARE;
        String framework = PreconditioningProfile.EV6_CVEV_CA_260206_FRAMEWORK_SHA256,
            service = PreconditioningProfile.EV6_CVEV_CA_260206_SERVICE_SHA256;
        assertFalse(PreconditioningProfile.supportsDevice(20, device));
        assertFalse(ev6CvevCa(20, device, software, framework, service));
        assertFalse(ev6CvevCa(19, "wp_daudioplus_cvev_ca_knob", software, framework, service));
        assertFalse(ev6CvevCa(19, "wp_daudioplus_ecokmc_us", software, framework, service));
        assertFalse(ev6CvevCa(19, PreconditioningProfile.EV6_DEVICE, software, framework, service));
        assertFalse(ev6CvevCa(19, PreconditioningProfile.EV6_CVEV_KR_DEVICE, software, framework, service));
        assertFalse(ev6CvevCa(19, PreconditioningProfile.IONIQ5_NEEV_CA_DEVICE, software, framework, service));
        assertFalse(ev6CvevCa(19, null, software, framework, service));
        assertFalse(ev6CvevCa(19, device, "CVEV.CAN.0000.V015.011.999999", framework, service));
        // The displayed versions (ro.build.product2 and ro.build.product3) are not the checked property.
        assertFalse(ev6CvevCa(19, device, "CVEV.CAN.S5W_M.V015.011.260206", framework, service));
        assertFalse(ev6CvevCa(19, device, "CV_E.CAN.S5W_M.V015.011.260206", framework, service));
        assertFalse(ev6CvevCa(19, device, PreconditioningProfile.EV6_SOFTWARE, framework, service));
        assertFalse(ev6CvevCa(19, device, PreconditioningProfile.EV6_CVEV_KR_SOFTWARE, framework, service));
        assertFalse(ev6CvevCa(19, device, "", framework, service));
        assertFalse(ev6CvevCa(19, device, null, framework, service));
        assertFalse(ev6CvevCa(19, device, software,
            PreconditioningProfile.EV6_FRAMEWORK_SHA256, PreconditioningProfile.EV6_SERVICE_SHA256));
        assertFalse(ev6CvevCa(19, device, software,
            PreconditioningProfile.EV6_251120_FRAMEWORK_SHA256, PreconditioningProfile.EV6_251120_SERVICE_SHA256));
        assertFalse(ev6CvevCa(19, device, software,
            PreconditioningProfile.EV6_CVEV_KR_FRAMEWORK_SHA256, PreconditioningProfile.EV6_CVEV_KR_SERVICE_SHA256));
        assertFalse(ev6CvevCa(19, device, software, "unknown", service));
        assertFalse(ev6CvevCa(19, device, software, framework, "unknown"));
        assertFalse(ev6CvevCa(19, device, software, null, null));
        // Each hash pair only counts together: no mixing with another profile's files.
        assertFalse(ev6CvevCa(19, device, software, framework, PreconditioningProfile.EV6_SERVICE_SHA256));
        assertFalse(ev6CvevCa(19, device, software, PreconditioningProfile.EV6_FRAMEWORK_SHA256, service));
        assertFalse(ev6CvevCa(19, device, software, framework, PreconditioningProfile.EV6_CVEV_KR_SERVICE_SHA256));
        assertFalse(ev6CvevCa(19, device, software, PreconditioningProfile.EV6_CVEV_KR_FRAMEWORK_SHA256, service));
    }
    @Test public void ev6CvevCa260206FirmwareDoesNotChangeTheOtherProfiles() {
        String software = PreconditioningProfile.EV6_CVEV_CA_260206_SOFTWARE;
        String framework = PreconditioningProfile.EV6_CVEV_CA_260206_FRAMEWORK_SHA256,
            service = PreconditioningProfile.EV6_CVEV_CA_260206_SERVICE_SHA256;
        // Other head units can't use the EV6 CVEV CA files, with its software or their own.
        assertFalse(ev6CvevCa(19, PreconditioningProfile.EV6_DEVICE, PreconditioningProfile.EV6_SOFTWARE, framework, service));
        assertFalse(ev6CvevCa(19, PreconditioningProfile.EV6_DEVICE, PreconditioningProfile.EV6_251120_SOFTWARE, framework, service));
        assertFalse(ev6CvevCa(19, PreconditioningProfile.EV6_DEVICE, PreconditioningProfile.EV6_241120_SOFTWARE, framework, service));
        assertFalse(ev6CvevCa(19, PreconditioningProfile.EV6_CVEV_KR_DEVICE, software, framework, service));
        assertFalse(ev6CvevCa(19, PreconditioningProfile.EV6_CVEV_KR_DEVICE, PreconditioningProfile.EV6_CVEV_KR_SOFTWARE,
            framework, service));
        assertFalse(ev6CvevCa(19, PreconditioningProfile.IONIQ5_NEEV_CA_DEVICE, software, framework, service));
        assertFalse(ev6CvevCa(19, PreconditioningProfile.IONIQ5_NEEV23_US_DEVICE, software, framework, service));
        assertFalse(ev6CvevCa(19, PreconditioningProfile.IONIQ5_NEEV_US_DEVICE, software, framework, service));
        assertFalse(ev6CvevCa(19, PreconditioningProfile.IONIQ6_CEEV_US_DEVICE, software, framework, service));
        // The existing profiles still match their own identities.
        assertTrue(ev6CvevCa(19, PreconditioningProfile.EV6_DEVICE, PreconditioningProfile.EV6_SOFTWARE,
            PreconditioningProfile.EV6_FRAMEWORK_SHA256, PreconditioningProfile.EV6_SERVICE_SHA256));
        assertTrue(ev6CvevCa(19, PreconditioningProfile.EV6_DEVICE, PreconditioningProfile.EV6_251120_SOFTWARE,
            PreconditioningProfile.EV6_251120_FRAMEWORK_SHA256, PreconditioningProfile.EV6_251120_SERVICE_SHA256));
        assertTrue(ev6CvevCa(19, PreconditioningProfile.EV6_DEVICE, PreconditioningProfile.EV6_241120_SOFTWARE,
            PreconditioningProfile.EV6_241120_FRAMEWORK_SHA256, PreconditioningProfile.EV6_241120_SERVICE_SHA256));
        assertTrue(ev6CvevCa(19, PreconditioningProfile.EV6_CVEV_KR_DEVICE, PreconditioningProfile.EV6_CVEV_KR_SOFTWARE,
            PreconditioningProfile.EV6_CVEV_KR_FRAMEWORK_SHA256, PreconditioningProfile.EV6_CVEV_KR_SERVICE_SHA256));
        assertTrue(ev6CvevCa(19, PreconditioningProfile.IONIQ5_NEEV_CA_DEVICE, PreconditioningProfile.IONIQ5_NEEV_CA_SOFTWARE,
            PreconditioningProfile.IONIQ5_NEEV23_US_260903_FRAMEWORK_SHA256, PreconditioningProfile.IONIQ5_NEEV23_US_260903_SERVICE_SHA256));
        assertTrue(ev6CvevCa(19, PreconditioningProfile.IONIQ5_NEEV_KR_DEVICE, PreconditioningProfile.IONIQ5_NEEV_KR_SOFTWARE,
            PreconditioningProfile.IONIQ5_NEEV_KR_FRAMEWORK_SHA256, PreconditioningProfile.IONIQ5_NEEV_KR_SERVICE_SHA256));
        assertTrue(ev6CvevCa(19, PreconditioningProfile.IONIQ5_NEEV_US_DEVICE, PreconditioningProfile.IONIQ5_NEEV_US_SOFTWARE,
            PreconditioningProfile.IONIQ5_NEEV23_US_FRAMEWORK_SHA256, PreconditioningProfile.IONIQ5_NEEV23_US_SERVICE_SHA256));
        assertTrue(ev6CvevCa(19, PreconditioningProfile.IONIQ5_NEEV23_US_DEVICE, PreconditioningProfile.IONIQ5_NEEV23_US_SOFTWARE,
            PreconditioningProfile.IONIQ5_NEEV23_US_FRAMEWORK_SHA256, PreconditioningProfile.IONIQ5_NEEV23_US_SERVICE_SHA256));
        assertTrue(ev6CvevCa(19, PreconditioningProfile.IONIQ6_CEEV_US_DEVICE, PreconditioningProfile.IONIQ6_CEEV_US_SOFTWARE,
            PreconditioningProfile.IONIQ6_CEEV_US_FRAMEWORK_SHA256, PreconditioningProfile.IONIQ6_CEEV_US_SERVICE_SHA256));
        // The EV6 US device keeps its five minutes and 20°C.
        assertEquals(5 * 60 * 1000L, PreconditioningProfile.activationTimeoutMs(PreconditioningProfile.EV6_DEVICE));
        assertEquals(20, PreconditioningProfile.warmThresholdC(PreconditioningProfile.EV6_DEVICE));
    }
}
