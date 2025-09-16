import com.codeborne.selenide.Selenide;
import com.github.javafaker.Faker;
import config.BrowserFactory;
import config.BrowserType;
import io.qameta.allure.Owner;
import org.example.clients.ApiClient;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;
import testData.RegisterFormBuilder;

import static config.Config.getAuthUri;
import static config.Config.getRegisterUri;
import static io.qameta.allure.Allure.step;

public class RegisterTests extends BaseTest {
    private ApiClient apiClient = new ApiClient();
    Faker faker = new Faker();

    @ParameterizedTest
    @EnumSource(BrowserType.class)
    @Owner("tg - @Mumukisya")
    @DisplayName("Тестирование названий полей регистрации пользователя")
    void testCheckInputNamesOnRegisterPage(BrowserType browserType) {
        BrowserFactory.setupBrowser(browserType);
        currentBrowser = browserType;

        step("Открыть страницу регистрации", () ->
                registerPage.openPage(getRegisterUri())
        );
        step("Проверить названия полей", () ->
                registerPage.checkInputName("Имя")
                        .checkInputName("Email")
                        .checkInputName("Пароль")
        );
    }

    @ParameterizedTest
    @EnumSource(BrowserType.class)
    @Owner("tg - @Mumukisya")
    @DisplayName("Тестирование перехода по ссылке для регистрации пользователя")
    void testCheckRegisterLink(BrowserType browserType) {
        BrowserFactory.setupBrowser(browserType);
        currentBrowser = browserType;

        step("Открыть страницу авторизации и перейти по ссылке регистрации", () ->
                registerPage.openPage(getAuthUri())
                        .clickLink("Зарегистрироваться")
        );
        step("Проверить что открылась страница регистрации", () ->
                registerPage.checkPageUrl(getRegisterUri())
        );
    }

    @ParameterizedTest
    @EnumSource(BrowserType.class)
    @Owner("tg - @Mumukisya")
    @DisplayName("Тестирование регистрации")
    void testRegisterUser(BrowserType browserType) {
        BrowserFactory.setupBrowser(browserType);
        currentBrowser = browserType;

        step("Открыть страницу регистрации", () ->
                registerPage.openPage(getRegisterUri())
        );
        step("Заполнить поля регистрации", () ->
                registerPage.fillRegisterForm(
                        RegisterFormBuilder.builder()
                                .name(faker.name().firstName())
                                .email(faker.internet().safeEmailAddress())
                                .password(faker.internet().password()).build())
        );
        step("Нажать на 'Зарегистрироваться'", () ->
                registerPage.clickBtn("Зарегистрироваться")
        );
        Selenide.sleep(1000);
        step("Проверить, что произошел переход на страницу авторизации'", () ->
                registerPage.checkPageUrl(getAuthUri())
        );
    }

    @ParameterizedTest
    @EnumSource(BrowserType.class)
    @Owner("tg - @Mumukisya")
    @DisplayName("Тестирование регистрации с невалидными данными")
    void testRegisterUserWithFail(BrowserType browserType) {
        BrowserFactory.setupBrowser(browserType);
        currentBrowser = browserType;

        step("Открыть страницу регистрации", () ->
                registerPage.openPage(getRegisterUri())
        );
        step("Заполнить поля регистрации", () ->
                registerPage.fillRegisterForm(
                        RegisterFormBuilder.builder()
                                .name(faker.name().firstName())
                                .email(faker.name().firstName())
                                .password(faker.internet().password()).build())
        );
        step("Нажать на 'Зарегистрироваться'", () ->
                registerPage.clickBtn("Зарегистрироваться")
        );
        Selenide.sleep(1000);
        step("Проверить сообщение об ошибке'",
                registerPage::checkErrorMessage
        );
    }

    @AfterEach
    public void tearDown() {
        try {
            apiClient.delete();
        } catch (Exception e) {
            System.out.println("User not found, nothing to delete: " + e.getMessage());
        }
    }
}
