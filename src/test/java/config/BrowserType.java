package config;

public enum BrowserType {
    CHROME("chrome"),
    FIREFOX("firefox");
    private final String value;

    BrowserType(String value) {
        this.value = value;
    }
}