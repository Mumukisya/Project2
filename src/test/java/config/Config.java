package config;

public class Config {

    public static final String BASE_URI = "https://stellarburgers.nomoreparties.site/";

    public static String getBaseUri() {
        return BASE_URI;
    }

    public static String getAuthUri() {
        return getBaseUri() + "login";
    }

    public static String getRegisterUri() {
        return getBaseUri() + "register";
    }

    public static String getProfileUri() {
        return getBaseUri() + "account/profile";
    }

}
