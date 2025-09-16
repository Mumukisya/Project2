import com.codeborne.selenide.Selenide;
import config.BrowserFactory;
import config.BrowserType;
import io.qameta.allure.Owner;
import org.example.clients.ApiClient;
import org.example.models.RegisterRequest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;
import testData.AuthFormBuilder;

import static config.Config.*;
import static io.qameta.allure.Allure.step;
import static org.example.generators.UserGenerator.randomUser;

public class MainPageTest extends BaseTest {
    private ApiClient apiClient = new ApiClient();

    @ParameterizedTest
    @EnumSource(BrowserType.class)
    @Owner("tg - @Mumukisya")
    @DisplayName("Тестирование перехода в личный кабинет")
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
        step("Перейти в личный кабинет",
                mainPage::goToPersonalPage
        );
        Selenide.sleep(1000);
        step("Проверить переход в личный кабинет пользователя", () -> {
                    registerPage.checkPageUrl(getProfileUri());
                    mainPage.isProfilePage();
        });
    }

    @ParameterizedTest
    @EnumSource(BrowserType.class)
    @Owner("tg - @Mumukisya")
    @DisplayName("Тестирование перехода в конструктор")
    void testConstructorTab(BrowserType browserType) {
        BrowserFactory.setupBrowser(browserType);
        currentBrowser = browserType;

        step("Открыть страницу авторизации", () ->
                registerPage.openPage(getAuthUri())
        );
        step("Перейти в конструктор",
                mainPage::goToConstructorPage
        );
        Selenide.sleep(1000);
        step("Проверить, что мы на странице конструктор", () -> {
            registerPage.checkPageUrl(getBaseUri());
            mainPage.checkMainPageTitle("Соберите бургер");
        });
    }

    @ParameterizedTest
    @EnumSource(BrowserType.class)
    @Owner("tg - @Mumukisya")
    @DisplayName("Тестирование сбора бургера")
    void testCreateBurger(BrowserType browserType) {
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
        step("Перейти в конструктор",
                mainPage::goToConstructorPage
        );
        step("Собрать бургер", () -> {
            mainPage.addIngridient("Краторная булка");
            mainPage.selectTab("Соусы");
            mainPage.addIngridient("Соус фирменный");
            mainPage.selectTab("Начинки");
            mainPage.addIngridient("Говяжий метеорит");
            registerPage.clickBtn("Оформить заказ");
        });
        step("Проверить, что заказ создан", () -> {
            mainPage.checkNewOrderModal();
        });
    }

    @ParameterizedTest
    @EnumSource(BrowserType.class)
    @Owner("tg - @Mumukisya")
    @DisplayName("Тестирование перехода на вкладку булки")
    void testBunTab(BrowserType browserType) {
        BrowserFactory.setupBrowser(browserType);
        currentBrowser = browserType;

        step("Открыть страницу авторизации", () ->
                registerPage.openPage(getBaseUri())
        );
        step("Перейти на вкладку соусы и вернуться в булки", () -> {
            mainPage.selectTab("Соусы");
            mainPage.selectTab("Булки");
        });
        step("Проверить, что отображаются булки", () -> {
            mainPage.checkIngridients("Флюоресцентная булка R2-D3", "Краторная булка");
        });
    }

    @ParameterizedTest
    @EnumSource(BrowserType.class)
    @Owner("tg - @Mumukisya")
    @DisplayName("Тестирование перехода на вкладку соусы")
    void testSauceTab(BrowserType browserType) {
        BrowserFactory.setupBrowser(browserType);
        currentBrowser = browserType;

        step("Открыть страницу авторизации", () ->
                registerPage.openPage(getBaseUri())
        );
        step("Перейти на вкладку соусы и вернуться в булки", () -> {
            mainPage.selectTab("Соусы");
        });
        step("Проверить, что отображаются булки", () -> {
            mainPage.checkIngridients("Соус Spicy-X", "Соус фирменный Space Sauce",
                    "Соус с шипами Антарианского плоскоходца", "Соус традиционный галактический");
        });
    }

    @ParameterizedTest
    @EnumSource(BrowserType.class)
    @Owner("tg - @Mumukisya")
    @DisplayName("Тестирование перехода на вкладку соусы")
    void testFillingTab(BrowserType browserType) {
        BrowserFactory.setupBrowser(browserType);
        currentBrowser = browserType;

        step("Открыть страницу авторизации", () ->
                registerPage.openPage(getBaseUri())
        );
        step("Перейти на вкладку соусы и вернуться в булки", () -> {
            mainPage.selectTab("Начинки");
        });
        step("Проверить, что отображаются булки", () -> {
            mainPage.checkIngridients("Мясо бессмертных моллюсков Protostomia", "Говяжий метеорит (отбивная)",
                    "Биокотлета из марсианской Магнолии", "Филе Люминесцентного тетраодонтимформа",
                    "Хрустящие минеральные кольца", "Плоды Фалленианского дерева",
                    "Кристаллы марсианских альфа-сахаридов", "Мини-салат Экзо-Плантаго", "Сыр с астероидной плесенью");
        });
    }
}
