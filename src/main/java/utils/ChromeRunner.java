package utils;
import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.AfterTest;


import static com.codeborne.selenide.Selenide.open;
import static com.codeborne.selenide.Selenide.sleep;

public class ChromeRunner {
    @BeforeTest(description = " Browser configuration")
    public void setup() {
        Configuration.browser = "chrome";
//        Configuration.headless = true;
        Configuration.browserSize = "1920x1080";
        open("https://www.facebook.com");

    }
    @AfterTest(description = "Clear Window")
    public void tearDown() {
        Selenide.clearBrowserCookies();
        Selenide.clearBrowserLocalStorage();
        Selenide.closeWindow();
    }
}