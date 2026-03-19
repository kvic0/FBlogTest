package StepObject;

import PageObject.LoginPageObject;
import com.codeborne.selenide.SelenideElement;

import java.time.Duration;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.$$;


public class LoginPageStep extends LoginPageObject {
    public LoginPageStep FillName(String NameValue)
    {
        FirstNameField.setValue(NameValue);
        return this;
    }
    public LoginPageStep FillSurName(String SurNameValue)
    {
        SurNameField.setValue(SurNameValue);
        return this;
    }
    public LoginPageStep FillPasswordField(String PasswordValue)
    {
        PasswordField.setValue(PasswordValue);
        return this;
    }
    public LoginPageStep FillPhoneNumberField(String PhoneValue)
    {
        PhoneNumberField.setValue(PhoneValue);
        return this;
    }
    public LoginPageStep FillBday(String DayValue){
        DOFday.shouldBe(visible, Duration.ofSeconds(6)).click();

        $$("[role='option']")
                .findBy(text(DayValue))
                .shouldBe(visible, Duration.ofSeconds(6))
                .click();
        return this;
    }
    public LoginPageStep FillMonth(String MonthValue){
        DOFmonth.shouldBe(visible, Duration.ofSeconds(6)).click();
        $$("[role='option']")
                .findBy(text(MonthValue))
                .shouldBe(visible, Duration.ofSeconds(6))
                .click();
        return this;
    }
    public LoginPageStep FillYear(String YearValue){
        DOFyear.shouldBe(visible, Duration.ofSeconds(6)).click();
        $$("[role='option']")
                .findBy(text(YearValue))
                .shouldBe(visible, Duration.ofSeconds(6))
                .click();
        return this;
    }
    public LoginPageStep FillGender(String GenderValue){
        Gender.shouldBe(visible, Duration.ofSeconds(6)).click();
        $$("[role='option']")
                .findBy(exactText(GenderValue))
                .shouldBe(visible, Duration.ofSeconds(6))
                .click();
        return this;
    }

    public LoginPageStep DayVisibilitiField(){
        VisibilitiFieldDay.shouldNotBe(visible, Duration.ofSeconds(6));
        return this;
    }
    public LoginPageStep MonthVisibilitiField(){
        VisibilitiFieldMonth.shouldNotBe(visible, Duration.ofSeconds(6));
        return this;
    }
    public LoginPageStep YearVisibilitiField(){
        VisibilitiFieldYear.shouldNotBe(visible, Duration.ofSeconds(6));
        return this;
    }
    public LoginPageStep GenderVisibilitiField(){
        VisibilitiFieldGender.shouldNotBe(visible, Duration.ofSeconds(6));
        return this;
    }


}
