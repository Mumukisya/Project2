package pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.Selenide;
import testData.RegisterFormBuilder;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$$;
import static com.codeborne.selenide.WebDriverRunner.url;
import static org.assertj.core.api.Assertions.assertThat;

public class RegisterPage {

    private final ElementsCollection
            registerInputLabels = $$("div[class^='input'] label[class*='text']"),
            registerInputs = $$("div.input"),
            links = $$("div[class^='input'] label[class*='text']"),
            btns = $$("button[class^='button']"),
            errorMessage = $$("p[class^='input__error']");

    public RegisterPage openPage(String url) {
        Selenide.open(url);
        return this;
    }

    public RegisterPage clickLink(String name) {
        links.findBy(text(name)).click();
        return this;
    }

    public RegisterPage clickBtn(String name) {
        btns.findBy(text(name)).click();
        return this;
    }

    public RegisterPage checkInputName(String name) {
        registerInputLabels.findBy(text(name)).shouldBe(visible);
        return this;
    }

    public RegisterPage checkErrorMessage() {
        errorMessage.findBy(text("Такой пользователь уже существует")).shouldBe(visible);
        return this;
    }

    public RegisterPage checkPageUrl(String url) {
        assertThat(url()).isEqualTo(url);
        return this;
    }

    private void fillNameInput(String name) {
        registerInputs.findBy(text("Имя")).$("input").setValue(name);
    }

    private void fillEmailInput(String email) {
        registerInputs.findBy(text("Email")).$("input").setValue(email);
    }

    private void fillPasswordInput(String password) {
        registerInputs.findBy(text("Пароль")).$("input").setValue(password);
    }

    public RegisterPage fillRegisterForm(RegisterFormBuilder builder) {
        fillNameInput(builder.name());
        fillEmailInput(builder.email());
        fillPasswordInput(builder.password());
        return this;
    }


}
