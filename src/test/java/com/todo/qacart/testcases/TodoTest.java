package com.todo.qacart.testcases;

import com.todo.qacart.base.BaseTest;
import com.todo.qacart.pages.LoginPage;
import com.todo.qacart.pages.TodoPage;
import com.todo.qacart.utils.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TodoTest extends BaseTest {

    @Test
    public void shouldBeAbleToAddNewTodo() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(ConfigReader.getProperty("email"), ConfigReader.getProperty("password"));
        TodoPage todoPage = new TodoPage(driver);
        String taskName = "Learn Automation with Java and Selenium";
        todoPage.addTask(taskName);
        String actualTaskName = todoPage.getTodoText();
        Assert.assertEquals(actualTaskName, taskName, "todo is incorrect");
    }

    @Test(description = "Should be able to delete a todo successfully")
    public void testDeleteTodo() {
        LoginPage loginPage = new LoginPage(driver);
        TodoPage todoPage = loginPage
                .login(ConfigReader.getProperty("valid.email"), ConfigReader.getProperty("valid.password"))
                .addTask("Selenium").clickOnDeleteButton();
        boolean isNoTodos = todoPage.isNoTodoMessageDisplayed();
        Assert.assertTrue(isNoTodos, "Assertion Failed: 'No Todos' message is missing!");
    }
}