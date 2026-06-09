package com.todo.qacart.pages;

import com.todo.qacart.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class RegisterPage extends BasePage {

    private final By firstNameInput = By.cssSelector("[data-testid='first-name']");
    private final By lastNameInput = By.cssSelector("[data-testid='last-name']");
    private final By emailInput = By.cssSelector("[data-testid='email']");
    private final By passwordInput = By.cssSelector("[data-testid='password']");
    private final By confirmPasswordInput = By.cssSelector("[data-testid='confirm-password']");
    private final By submitButton = By.cssSelector("[data-testid='submit']");
    private final By errorBanner = By.cssSelector("[data-testid='error']");
    private final By validationErrorMessage =
            By.cssSelector("p.MuiFormHelperText-root");


    public RegisterPage(WebDriver driver) {
        super(driver);
    }

    public TodoPage register(String firstName, String lastName, String email, String password) {
        type(firstNameInput, firstName);
        type(lastNameInput, lastName);
        type(emailInput, email);
        type(passwordInput, password);
        type(confirmPasswordInput, password);
        click(submitButton);
        return new TodoPage(driver);
    }
    public RegisterPage registerWithMismatchedPassword(String firstName, String lastName, String email, String password, String wrongConfirmPassword) {
        type(firstNameInput, firstName);
        type(lastNameInput, lastName);
        type(emailInput, email);
        type(passwordInput, password);
        type(confirmPasswordInput, wrongConfirmPassword);
        click(submitButton);
        return this;
    }
    public RegisterPage clickSubmitDirectly() {
        click(submitButton);
        return this;
    }
    public String getErrorMessageText() {
        return wait.until(driver -> driver.findElement(errorBanner).getText());
    }
    public String getValidationErrorMessageText() {
        return wait.until(ExpectedConditions
                        .visibilityOfElementLocated(validationErrorMessage))
                .getText();
    }
}
