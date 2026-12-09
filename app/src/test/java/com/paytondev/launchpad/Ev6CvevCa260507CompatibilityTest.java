package com.paytondev.launchpad;

import org.junit.Test;
import static org.junit.Assert.*;

public class Ev6CvevCa260507CompatibilityTest {
    private static boolean ca(int sdk, String device, String software, String framework, String service) {
        return PreconditioningProfile.matchesFirmware(sdk, device, software, framework, service);
    }
    @Test public void exactCollectedEv6CvevCa260507FirmwareMatches() {
        assertTrue(PreconditioningProfile.supportsDevice(19, "wp_daudioplus_cvev_ca"));
        assertTrue(ca(19, "wp_daudioplus_cvev_ca", "CVEV.CAN.0000.V015.012.260507",
            "b9e7e02b81e1a8cfcf767c6b8bbb28bcf1d2c411a208fbf6a465e7f0c662774a",
            "8af745b41aa28f490953d61531215cd94e059f104b31f6236a8f6c7af23b8062"));
        // A new device, so the two minutes and 21°C apply.
        assertEquals(2 * 60 * 1000L, PreconditioningProfile.activationTimeoutMs("wp_daudioplus_cvev_ca"));
        assertEquals(21, PreconditioningProfile.warmThresholdC("wp_daudioplus_cvev_ca"));
    }
    @Test public void mismatchedApiDeviceSoftwareOrEitherHashCannotEnableEv6CvevCa260507() {
        String device = PreconditioningProfile.EV6_CVEV_CA_DEVICE,
            software = PreconditioningProfile.EV6_CVEV_CA_260507_SOFTWARE;
        String framework = PreconditioningProfile.EV6_FRAMEWORK_SHA256,
            service = PreconditioningProfile.EV6_SERVICE_SHA256;
        assertFalse(ca(20, device, software, framework, service));
        assertFalse(ca(19, "wp_daudioplus_cvev_ca_knob", software, framework, service));
        assertFalse(ca(19, PreconditioningProfile.EV6_DEVICE, software, framework, service));
        assertFalse(ca(19, PreconditioningProfile.EV6_CVEV_KR_DEVICE, software, framework, service));
        assertFalse(ca(19, PreconditioningProfile.IONIQ5_NEEV_CA_DEVICE, software, framework, service));
        assertFalse(ca(19, PreconditioningProfile.IONIQ5_NEEV23_US_DEVICE, software, framework, service));
        assertFalse(ca(19, PreconditioningProfile.IONIQ6_CEEV_US_DEVICE, software, framework, service));
        assertFalse(ca(19, device, "CVEV.CAN.0000.V015.012.999999", framework, service));
        // The settings screen shows ro.build.product3 (and product2 has S5W_M); the profile needs ro.build.product.
        assertFalse(ca(19, device, "CVEV.CAN.S5W_M.V015.012.260507", framework, service));
        assertFalse(ca(19, device, "CV_E.CAN.S5W_M.V015.012.260507", framework, service));
        assertFalse(ca(19, device, "", framework, service));
        assertFalse(ca(19, device, null, framework, service));
        assertFalse(ca(19, device, software, "unknown", service));
        assertFalse(ca(19, device, software, framework, "unknown"));
        assertFalse(ca(19, device, software, null, null));
        // The hash pair only counts together: no mixing with older EV6 or KR files.
        assertFalse(ca(19, device, software, framework, PreconditioningProfile.EV6_251120_SERVICE_SHA256));
        assertFalse(ca(19, device, software, PreconditioningProfile.EV6_251120_FRAMEWORK_SHA256, service));
        assertFalse(ca(19, device, software,
            PreconditioningProfile.EV6_251120_FRAMEWORK_SHA256, PreconditioningProfile.EV6_251120_SERVICE_SHA256));
        assertFalse(ca(19, device, software,
            PreconditioningProfile.EV6_241120_FRAMEWORK_SHA256, PreconditioningProfile.EV6_241120_SERVICE_SHA256));
        assertFalse(ca(19, device, software,
            PreconditioningProfile.EV6_CVEV_KR_FRAMEWORK_SHA256, PreconditioningProfile.EV6_CVEV_KR_SERVICE_SHA256));
    }
    @Test public void otherIdentitiesCannotUseTheEv6CvevCa260507Software() {
        String framework = PreconditioningProfile.EV6_FRAMEWORK_SHA256,
            service = PreconditioningProfile.EV6_SERVICE_SHA256;
        // The US EV6 device doesn't accept the CAN string, even with the same files.
        assertFalse(ca(19, PreconditioningProfile.EV6_DEVICE, PreconditioningProfile.EV6_CVEV_CA_260507_SOFTWARE,
            framework, service));
        // Nor does EV6 KR.
        assertFalse(ca(19, PreconditioningProfile.EV6_CVEV_KR_DEVICE, PreconditioningProfile.EV6_CVEV_CA_260507_SOFTWARE,
            framework, service));
        // The CA device doesn't accept the US EV6 strings.
        assertFalse(ca(19, PreconditioningProfile.EV6_CVEV_CA_DEVICE, PreconditioningProfile.EV6_SOFTWARE,
            framework, service));
        assertFalse(ca(19, PreconditioningProfile.EV6_CVEV_CA_DEVICE, PreconditioningProfile.EV6_251120_SOFTWARE,
            PreconditioningProfile.EV6_251120_FRAMEWORK_SHA256, PreconditioningProfile.EV6_251120_SERVICE_SHA256));
    }
    @Test public void ev6CvevCa260507DoesNotChangeTheOtherProfiles() {
        assertTrue(ca(19, PreconditioningProfile.EV6_DEVICE, PreconditioningProfile.EV6_SOFTWARE,
            PreconditioningProfile.EV6_FRAMEWORK_SHA256, PreconditioningProfile.EV6_SERVICE_SHA256));
        assertTrue(ca(19, PreconditioningProfile.EV6_DEVICE, PreconditioningProfile.EV6_251120_SOFTWARE,
            PreconditioningProfile.EV6_251120_FRAMEWORK_SHA256, PreconditioningProfile.EV6_251120_SERVICE_SHA256));
        assertTrue(ca(19, PreconditioningProfile.EV6_DEVICE, PreconditioningProfile.EV6_241120_SOFTWARE,
            PreconditioningProfile.EV6_241120_FRAMEWORK_SHA256, PreconditioningProfile.EV6_241120_SERVICE_SHA256));
        assertTrue(ca(19, PreconditioningProfile.EV6_CVEV_KR_DEVICE, PreconditioningProfile.EV6_CVEV_KR_SOFTWARE,
            PreconditioningProfile.EV6_CVEV_KR_FRAMEWORK_SHA256, PreconditioningProfile.EV6_CVEV_KR_SERVICE_SHA256));
        assertTrue(ca(19, PreconditioningProfile.IONIQ5_NEEV_CA_DEVICE, PreconditioningProfile.IONIQ5_NEEV_CA_SOFTWARE,
            PreconditioningProfile.IONIQ5_NEEV23_US_260903_FRAMEWORK_SHA256, PreconditioningProfile.IONIQ5_NEEV23_US_260903_SERVICE_SHA256));
        assertTrue(ca(19, PreconditioningProfile.IONIQ5_NEEV23_US_DEVICE, PreconditioningProfile.IONIQ5_NEEV23_US_SOFTWARE,
            PreconditioningProfile.IONIQ5_NEEV23_US_FRAMEWORK_SHA256, PreconditioningProfile.IONIQ5_NEEV23_US_SERVICE_SHA256));
        assertTrue(ca(19, PreconditioningProfile.IONIQ6_CEEV_US_DEVICE, PreconditioningProfile.IONIQ6_CEEV_US_SOFTWARE,
            PreconditioningProfile.IONIQ6_CEEV_US_FRAMEWORK_SHA256, PreconditioningProfile.IONIQ6_CEEV_US_SERVICE_SHA256));
    }
}
