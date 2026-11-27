package com.mihdur.homework;

public class BrowserConfig {

    private BrowserType browser;
    private String version;
    private boolean isHeadless;

    // Constructor principal
    public BrowserConfig(BrowserType browser, String version, boolean isHeadless) {
        this.browser = browser;
        this.version = version;
        this.isHeadless = isHeadless;
    }

    // Constructor cu browser si version
    public BrowserConfig(BrowserType browser, String version) {
        this(browser, version, false);
    }

    // Constructor doar cu browser
    public BrowserConfig(BrowserType browser) {
        this(browser, "latest");
    }

    // Factory method
    public static BrowserConfig createDefaultChromeConfig() {
        return new BrowserConfig(BrowserType.CHROME, "latest", true);
    }

    // Afisare configuratie
    public void afiseazaConfig() {
        System.out.println(
                "Browser: " + browser +
                ", Version: " + version +
                ", Headless: " + isHeadless);
    }
}