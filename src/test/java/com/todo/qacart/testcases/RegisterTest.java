package com.todo.qacart.testcases;
import com.todo.qacart.base.BaseTest;
import com.todo.qacart.objects.User;
import com.todo.qacart.pages.LoginPage;
import com.todo.qacart.pages.RegisterPage;
import com.todo.qacart.utils.UserUtils;
import org.testng.Assert;
import org.testng.annotations.Test;

public class RegisterTest extends BaseTest {

    @Test(priority = 1, description = "Verify that a new user can register successfully through the UI")
    public void testShouldBeAbleToRegisterUsingUI() {
        User user = UserUtils.generateRandomUtils();
        LoginPage loginPage = new LoginPage(driver);
        boolean isWelcomeDisplayed = loginPage
                .navigateToRegisterPage()
                .register(user.getFirstName(), user.getLastName(), user.getEmail(), user.getPassword())
                .isWelcomeMessageDisplayed();
        Assert.assertTrue(isWelcomeDisplayed, "UI Registration Failed: Welcome message not displayed!");
    }
    @Test(priority = 2, description = "Case 2: Registration with an already existing email")
    public void testShouldNotRegisterWithExistingEmail() {
        LoginPage loginPage = new LoginPage(driver);
        RegisterPage registerPage = loginPage.navigateToRegisterPage();
        registerPage.register(UserUtils.generateRandomUtils().getFirstName(), UserUtils.generateRandomUtils().getLastName(), "az@gmail.com", "Test12345!");
        String actualError = registerPage.getErrorMessageText();
        String expectedError = "Email is already exists in the Database";
        Assert.assertEquals(actualError, expectedError , "Email is already exists in the database");
    }
    @Test(priority = 3, description = "Case 3: Registration with mismatched passwords")
    public void testShouldNotRegisterWithMismatchedPasswords() {
        User user = UserUtils.generateRandomUtils();
        LoginPage loginPage = new LoginPage(driver);
        String actualError = loginPage
                .navigateToRegisterPage()
                .registerWithMismatchedPassword(user.getFirstName(), user.getLastName(), user.getEmail(), user.getPassword(), "WrongPass123!")
                .getValidationErrorMessageText();
        String expectedError = "Second password does not match the first Password";
        Assert.assertEquals(actualError, expectedError , "Email is already exists in the database");
    }
    @Test(priority = 4, description = "Case 4: Registration with missing required fields")
    public void testShouldNotRegisterWithMissingFields() {
        LoginPage loginPage = new LoginPage(driver);
        String actualError = loginPage
                .navigateToRegisterPage()
                .clickSubmitDirectly()
                .getValidationErrorMessageText();
        String expectedError = "First Name is required, and it should be more than 3 characters";
        Assert.assertEquals(actualError, expectedError , "Email is already exists in the database");
    }
}

