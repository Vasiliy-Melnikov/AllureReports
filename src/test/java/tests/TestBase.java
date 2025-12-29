package tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import org.junit.jupiter.api.*;

import static com.codeborne.selenide.Selenide.closeWebDriver;

public class TestBase {

    protected static final String OWNER = "Vasiliy-Melnikov";
    protected static final String REPO = "Operations";
    protected static final int ISSUE_NUMBER = 1;
    protected static final String EXPECTED_TITLE = "Issue for test";

    @BeforeAll
    static void addListener() {
        Configuration.browserSize = "1920x1080";
        Configuration.baseUrl = "https://github.com";
        Configuration.pageLoadStrategy = "eager";
        SelenideLogger.addListener("allure", new AllureSelenide()
                .screenshots(true)
                .savePageSource(true));
    }

    @AfterEach
    void tearDown() {
        closeWebDriver();
    }
}