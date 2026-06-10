package com.todo.qacart.base;
import com.todo.qacart.Api.RegisterApi;
import com.todo.qacart.factory.DriverFactory;
import com.todo.qacart.utils.ConfigReader;
import io.qameta.allure.Step;
import org.openqa.selenium.Cookie;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {

    protected WebDriver driver;

    @BeforeMethod
    public void setUp() {
        driver = new DriverFactory().initializeDriver();
        driver.get(ConfigReader.getProperty("url"));
    }
    @AfterMethod
    public void tearDown() {
            if (driver != null) {
                driver.quit();
            }
        }

    @Step
    public void injectCookiesToBrowser(RegisterApi registerApi) {
        driver.get("https://todo.qacart.com");
        driver.manage().addCookie(new Cookie("access_token", registerApi.getAccessToken()));
        driver.manage().addCookie(new Cookie("firstName", registerApi.getFirstName()));
        driver.manage().addCookie(new Cookie("userID", registerApi.getUserId()));
        driver.get("https://todo.qacart.com/todo");
    }
}

