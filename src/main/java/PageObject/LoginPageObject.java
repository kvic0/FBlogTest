package PageObject;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.By;

import static com.codeborne.selenide.Selectors.*;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;

public class LoginPageObject  {
    public SelenideElement CreateAccButton = $(byText("Create new account"));
    public SelenideElement FirstNameField = $(By.id("_R_1cl2p4jikacppb6amH1_"));
    public SelenideElement SurNameField = $(By.id("_R_1kl2p4jikacppb6amH1_"));
    public SelenideElement PasswordField = $(By.id("_R_clap4jikacppb6amH1_"));
    public SelenideElement PhoneNumberField = $(By.id("_R_6ad8p4jikacppb6amH1_"));

    public SelenideElement DOFday   = $$("[role='combobox']").get(0);
    public SelenideElement DOFmonth = $$("[role='combobox']").get(1);
    public SelenideElement DOFyear  = $$("[role='combobox']").get(2);
    public SelenideElement Gender   = $$("[role='combobox']").get(3);

    public SelenideElement VisibilitiFieldDay   = $$(byClassName("xnalus7")).get(0);
    public SelenideElement VisibilitiFieldMonth   = $$(byClassName("xnalus7")).get(0);
    public SelenideElement VisibilitiFieldYear   = $$(byClassName("xnalus7")).get(0);
    public SelenideElement VisibilitiFieldGender = $$(byClassName("xnalus7")).get(0);


}
