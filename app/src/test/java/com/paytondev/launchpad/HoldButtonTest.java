package com.paytondev.launchpad;

import org.junit.Test;
import static org.junit.Assert.*;

public class HoldButtonTest {
    @Test public void progressSweepsFromZeroToOneOverThreeSeconds() {
        assertEquals(0f, HoldButton.progress(-1, 5000), 0f);
        assertEquals(0f, HoldButton.progress(1000, 1000), 0f);
        assertEquals(0f, HoldButton.progress(1000, 500), 0f);
        assertEquals(0.5f, HoldButton.progress(1000, 2500), 1e-6f);
        assertEquals(1f, HoldButton.progress(1000, 4000), 0f);
        assertEquals(1f, HoldButton.progress(1000, 9999), 0f);
    }

    @Test public void remainingSecondsCountsDownCleanlyFromThreeToZero() {
        assertEquals(3, HoldButton.remainingSeconds(-1, 5000));
        assertEquals(3, HoldButton.remainingSeconds(1000, 1000));
        assertEquals(3, HoldButton.remainingSeconds(1000, 1001));
        assertEquals(2, HoldButton.remainingSeconds(1000, 2001));
        assertEquals(1, HoldButton.remainingSeconds(1000, 3001));
        assertEquals(1, HoldButton.remainingSeconds(1000, 3999));
        assertEquals(0, HoldButton.remainingSeconds(1000, 4000));
        assertEquals(0, HoldButton.remainingSeconds(1000, 7000));
    }
}
