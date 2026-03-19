import StepObject.LoginPageStep;
import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import utils.ChromeRunner;


import java.beans.Visibility;
import java.time.Duration;

import static DataObject.LoginPageData.*;
import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selectors.*;
import static com.codeborne.selenide.Selenide.*;


public class LoginPageTest extends ChromeRunner {
    LoginPageStep loginPageStep = new LoginPageStep();

    @Test(description = "test loginpage elements")
   public void FillTextBox()
    {
        loginPageStep.CreateAccButton.click();
        loginPageStep.FillName(Name);
        loginPageStep.FillSurName(Surname);
        loginPageStep.FillPhoneNumberField(Phone);
        loginPageStep.FillPasswordField(Password);


        loginPageStep.FillBday(Day);
        loginPageStep.FillMonth(Month);
        loginPageStep.FillYear(Year);
        loginPageStep.FillGender(Gender);

        loginPageStep.DayVisibilitiField();
        loginPageStep.MonthVisibilitiField();
        loginPageStep.YearVisibilitiField();
        loginPageStep.GenderVisibilitiField();




   }
//   @Test
//    public void FillCheckBox()
//    {
//
//
//        loginPageStep.FillBday(Day);
//        loginPageStep.Fillmonth(Month);
//        loginPageStep.FillYear(Year);
//        loginPageStep.Fillgender(Gender);
//        loginPageStep.DayVisibilitiField();
//        loginPageStep.MonthVisibilitiField();
//        loginPageStep.YearVisibilitiField();
//        loginPageStep.GenderVisibilitiField();
//
//
//    }


}
