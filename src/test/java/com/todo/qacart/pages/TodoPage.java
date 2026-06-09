package com.todo.qacart.pages;

import com.todo.qacart.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
public class TodoPage extends BasePage {

    private final By welcomeMessage = By.cssSelector("[data-testid='welcome']");
    private final By plusButton = By.cssSelector("[data-testid='add']");
    private final By todoInput = By.cssSelector("[data-testid='new-todo']");
    private final By submitTodoButton = By.cssSelector("[data-testid='submit-newTask']");
    private final By todoItemText = By.cssSelector("[data-testid='todo-item']");
    private final By noTodosMessage = By.cssSelector("[data-testid='no-todos']");
    private final By deleteButton = By.cssSelector("[data-testid='delete']");
    public TodoPage(WebDriver driver) {
        super(driver);
    }
    public boolean isWelcomeMessageDisplayed() {
        return wait.until(driver -> driver.findElement(welcomeMessage).isDisplayed());
    }

    public TodoPage addTask(String taskName) {
        click(plusButton);
        type(todoInput, taskName);
        click(submitTodoButton);
        return this;
    }
    public TodoPage clickOnDeleteButton() {
        click(deleteButton);
        return this;
    }
    public boolean isNoTodoMessageDisplayed() {

        return wait.until(driver -> driver.findElement(noTodosMessage).isDisplayed());
    }

    public String getTodoText() {
        return getText(todoItemText);
    }


}
