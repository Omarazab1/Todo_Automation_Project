package com.todo.qacart.pages;

import com.todo.qacart.base.BasePage;
import com.todo.qacart.utils.ConfigReader;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

    private final By emailInput = By.cssSelector("[data-testid='email']");
    private final By passwordInput = By.cssSelector("[data-testid='password']");
    private final By submitButton = By.cssSelector("[data-testid='submit']");
    private final By errorBanner = By.cssSelector("[data-testid='error-alert']");
    private final By signupLink = By.cssSelector("[data-testid='signup']");

    public LoginPage(WebDriver driver) {
        super(driver);
    }


    @Step
    public LoginPage load(){
        driver.get(ConfigReader.getProperty("url") + "/login");
        return this;
    }
    public RegisterPage navigateToRegisterPage() {
        click(signupLink);
        return new RegisterPage(driver);
    }
    public void enterUsername(String username) {
        type(emailInput, username);
    }

    public void enterPassword(String password) {
        type(passwordInput, password);
    }

    public void clickLogin() {
        click(submitButton);
    }
    public TodoPage login(String email, String password) {
        enterUsername(email);
        enterPassword(password);
        clickLogin();
        return new TodoPage(driver);
    }
    public String getErrorMessageText() {
        return wait.until(driver -> driver.findElement(errorBanner).getText());
    }

}
