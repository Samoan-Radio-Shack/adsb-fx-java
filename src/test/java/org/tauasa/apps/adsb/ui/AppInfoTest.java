package org.tauasa.apps.adsb.ui;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AppInfoTest {

    @Test
    void versionComesFromTheBuild() {
        // A dotted number means Maven filled in app.properties; "dev" or "${...}" means it didn't.
        assertTrue(AppInfo.VERSION.matches("\\d+\\.\\d+\\.\\d+.*"), "version was " + AppInfo.VERSION);
    }
}
