import com.codeborne.selenide.Selenide;
import com.github.javafaker.Faker;
import config.BrowserFactory;
import config.BrowserType;
import io.qameta.allure.Owner;
import org.example.clients.ApiClient;
import org.example.models.RegisterRequest;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;
import testData.AuthFormBuilder;

import static config.Config.getAuthUri;
import static config.Config.getBaseUri;
import static io.qameta.allure.Allure.step;
import static org.example.generators.UserGenerator.randomUser;

public class AuthTests extends BaseTest {

    private ApiClient apiClient = new ApiClient();
    Faker faker = new Faker();

    @ParameterizedTest
    @EnumSource(BrowserType.class)
    @Owner("tg - @Mumukisya")
    @DisplayName("Тестирование названий полей авторизации пользователя")
    void testCheckInputNamesOnAuthPage(BrowserType browserType) {
        BrowserFactory.setupBrowser(browserType);
        currentBrowser = browserType;

        step("Открыть страницу регистрации", () ->
                registerPage.openPage(getAuthUri())
        );
        step("Проверить названия полей", () ->
                registerPage.checkInputName("Email")
                        .checkInputName("Пароль")
        );
    }

    @ParameterizedTest
    @EnumSource(BrowserType.class)
    @Owner("tg - @Mumukisya")
    @DisplayName("Тестирование авторизации пользователя")
    void testUserAuth(BrowserType browserType) {
        BrowserFactory.setupBrowser(browserType);
        currentBrowser = browserType;
        RegisterRequest randomUser = randomUser();
        apiClient.register(randomUser);

        step("Открыть страницу авторизации", () ->
                registerPage.openPage(getAuthUri())
        );
        step("Заполнить поля авторизации", () ->
                authPage.fillAuthForm(
                        AuthFormBuilder.builder()
                                .email(randomUser.getEmail())
                                .password(randomUser.getPassword()).build())
        );
        step("Нажать на 'Войти'", () ->
                registerPage.clickBtn("Войти")
        );
        Selenide.sleep(1000);
        step("Проверить, что произошел переход на главную страницу'", () -> {
            registerPage.checkPageUrl(getBaseUri());
            mainPage.checkMainPageTitle("Соберите бургер");
        });
    }

    @ParameterizedTest
    @EnumSource(BrowserType.class)
    @Owner("tg - @Mumukisya")
    @DisplayName("Тестирование авторизации пользователя с невалиднымим данными")
    void testUserAuthWithFail(BrowserType browserType) {
        BrowserFactory.setupBrowser(browserType);
        currentBrowser = browserType;

        step("Открыть страницу авторизации", () ->
                registerPage.openPage(getAuthUri())
        );
        step("Заполнить поля авторизации", () ->
                authPage.fillAuthForm(
                        AuthFormBuilder.builder()
                                .email(faker.internet().safeEmailAddress())
                                .password(faker.internet().password()).build())
        );
        step("Нажать на 'Войти'", () ->
                registerPage.clickBtn("Войти")
        );
        Selenide.sleep(1000);
        step("Проверить, что переход на главную страницу не произошел", () -> {
            registerPage.checkPageUrl(getAuthUri());
        });
    }

    @ParameterizedTest
    @EnumSource(BrowserType.class)
    @Owner("tg - @Mumukisya")
    @DisplayName("Тестирование выхода пользователя")
    void testUserExit(BrowserType browserType) {
        BrowserFactory.setupBrowser(browserType);
        currentBrowser = browserType;
        RegisterRequest randomUser = randomUser();
        apiClient.register(randomUser);

        step("Открыть страницу авторизации", () ->
                registerPage.openPage(getAuthUri())
        );
        step("Заполнить поля авторизации", () ->
                authPage.fillAuthForm(
                        AuthFormBuilder.builder()
                                .email(randomUser.getEmail())
                                .password(randomUser.getPassword()).build())
        );
        step("Нажать на 'Войти'", () ->
                registerPage.clickBtn("Войти")
        );
        step("Выйти из аккаунта", () -> {
            mainPage.exitAccount();
        });
        Selenide.sleep(1000);
        step("Проверить, что произошел переход на страницу авторизации'", () ->
                registerPage.checkPageUrl(getAuthUri())
        );
    }

    @AfterEach
    public void tearDown() {
        apiClient.delete();
    }
}
