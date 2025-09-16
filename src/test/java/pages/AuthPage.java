package pages;

import com.codeborne.selenide.ElementsCollection;
import testData.AuthFormBuilder;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.$$;

public class AuthPage {

    private final ElementsCollection
            registerInputs = $$("div.input");


    private void fillEmailInput(String name) {registerInputs.findBy(text("Email")).$("input").setValue(name);}

    private void fillPasswordInput(String email) {
        registerInputs.findBy(text("Пароль")).$("input").setValue(email);
    }

    public AuthPage fillAuthForm(AuthFormBuilder builder) {
        fillEmailInput(builder.email());
        fillPasswordInput(builder.password());
        return this;
    }
}
