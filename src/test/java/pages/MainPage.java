package pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.DragAndDropOptions.to;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;

public class MainPage {

    private final SelenideElement
            title = $("section[class^='BurgerIngredients'] h1"),
            constructorArea = $("div[class^='constructor']");

    private final ElementsCollection
            headerBtns = $$("p[class^='AppHeader']"),
            accountLinks = $$("a[class^='Account_link']"),
            btns = $$("button[class*='button']"),
            ingridients = $$("p[class^='BurgerIngredient']"),
            ingridientTabs = $$("div[class^='tab'] span[class]"),
            newOrderModalText = $$("p[class^='undefined']");

    public MainPage checkMainPageTitle(String name) {
        title.shouldHave(text(name));
        return this;
    }

    public MainPage addIngridient(String name) {
        ingridients.findBy(text(name)).dragAndDrop(to(constructorArea));
        return this;
    }

    public MainPage checkIngridients(String ... names) {
        for (String name : names) {
            ingridients.findBy(text(name)).shouldBe(visible);
        }
        return this;
    }

    public MainPage checkNewOrderModal() {
        newOrderModalText.findBy(text("Ваш заказ начали готовить")).shouldBe(visible);
        newOrderModalText.findBy(text("Дождитесь готовности на орбитальной станции")).shouldBe(visible);
        return this;
    }

    public MainPage selectTab(String name) {
        ingridientTabs.findBy(text(name)).click();
        return this;
    }

    public MainPage goToPersonalPage() {
        headerBtns.findBy(text("Личный кабинет")).click();
        return this;
    }

    public MainPage isProfilePage() {
        accountLinks.findBy(text("Профиль")).shouldBe(visible);
        accountLinks.findBy(text("История заказов")).shouldBe(visible);
        btns.findBy(text("Выход")).shouldBe(visible);
        return this;
    }

    public MainPage goToConstructorPage() {
        headerBtns.findBy(text("Конструктор")).click();
        return this;
    }

    public MainPage exitAccount() {
        headerBtns.findBy(text("Личный кабинет")).click();
        btns.findBy(text("Выход")).click();
        return this;
    }
}
