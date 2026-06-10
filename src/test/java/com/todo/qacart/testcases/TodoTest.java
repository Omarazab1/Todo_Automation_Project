package com.todo.qacart.testcases;
import com.todo.qacart.Api.RegisterApi;
import com.todo.qacart.Api.TasksApi;
import com.todo.qacart.base.BaseTest;
import com.todo.qacart.objects.Task;
import com.todo.qacart.pages.TodoPage;
import org.testng.Assert;
import org.testng.annotations.Test;


public class TodoTest extends BaseTest {

    @Test
    public void shouldBeAbleToAddNewTodo() {
        RegisterApi registerApi = new RegisterApi();
        registerApi.register();
        injectCookiesToBrowser(registerApi);
        TodoPage todoPage = new TodoPage(driver);
        String taskName = "Learn Automation with Java and Selenium";
        todoPage.addTask(taskName);
        String actualTaskName = todoPage.getTodoText();
        Assert.assertEquals(actualTaskName, taskName, "todo is incorrect");
    }
    @Test(description = "Should be able to delete a todo successfully")
    public void testDeleteTodo() {
       RegisterApi registerApi = new RegisterApi();
       registerApi.register();
        Task task = new Task("Learn Selenium" , false);
        TasksApi tasksApi = new TasksApi();
        tasksApi.addTask(registerApi.getAccessToken() , task);
       injectCookiesToBrowser(registerApi);
       TodoPage todoPage = new TodoPage(driver);
       todoPage.clickOnDeleteButton();
       boolean isNoTodos = todoPage.isNoTodoMessageDisplayed();
       Assert.assertTrue(isNoTodos, "Assertion Failed: 'No Todos' message is missing!");
    }
}