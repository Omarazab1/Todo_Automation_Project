package com.todo.qacart.testcases;

import com.todo.qacart.base.BaseTest;
import com.todo.qacart.pages.LoginPage;
import com.todo.qacart.utils.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test(description = "Case 1: Verify login with completely valid credentials")
    public void testLoginWithValidCredentials() {
        LoginPage loginPage = new LoginPage(driver);
        boolean isWelcomeDisplayed = loginPage
                .login(ConfigReader.getProperty("valid.email"), ConfigReader.getProperty("valid.password"))
                .isWelcomeMessageDisplayed();

        Assert.assertTrue(isWelcomeDisplayed, "Login Failed: Welcome message is not displayed!");
    }

    @Test(description = "Case 2: Verify login with valid email but incorrect password")
    public void testLoginWithInvalidPassword() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(ConfigReader.getProperty("valid.email"), ConfigReader.getProperty("wrong.password"));
        String actualError = loginPage.getErrorMessageText();
        String expectedError = "The email and password combination is not correct, please fill a correct email and password";
        Assert.assertEquals(actualError, expectedError, "Error message mismatch for invalid password!");
    }

    @Test(description = "Case 3: Verify login with completely unregistered credentials")
    public void testLoginWithUnregisteredUser() {
        LoginPage loginPage = new LoginPage(driver);

        // حالة الحساب مش موجود (زي الصورة الثانية)
        loginPage.login(ConfigReader.getProperty("unregistered.email"), ConfigReader.getProperty("wrong.password"));
        String actualError = loginPage.getErrorMessageText();

        String expectedError = "We could not find the email in the database";
        Assert.assertEquals(actualError, expectedError, "Error message mismatch for unregistered user!");
    }
}
