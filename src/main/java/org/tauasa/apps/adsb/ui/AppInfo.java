package org.tauasa.apps.adsb.ui;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/** The app's name, version, license and project link. The version comes from pom.xml, written into app.properties at build time. */
final class AppInfo {
    static final String NAME = "adsb-fx";
    static final String DESCRIPTION = "1090 MHz ADS-B receiver";
    static final String LICENSE = "MIT License";
    static final String COPYRIGHT = "\u00A9 2026 Tauasa Timoteo";
    static final String AUTHOR_URL = "https://tauasa.org/";
    static final String REPO_URL = "https://github.com/Samoan-Radio-Shack/adsb-fx-java";
    static final String VERSION = loadVersion();

    private AppInfo() {
    }

    private static String loadVersion() {
        Properties properties = new Properties();
        try (InputStream in = AppInfo.class.getResourceAsStream("/org/tauasa/apps/adsb/app.properties")) {
            if (in != null) {
                properties.load(in);
            }
        } catch (IOException e) {
            // Fall through to the default.
        }
        return properties.getProperty("version", "dev");
    }
}
