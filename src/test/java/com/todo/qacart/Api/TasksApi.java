package com.todo.qacart.Api;
import com.todo.qacart.config.EndPoints;
import com.todo.qacart.objects.Task;
import io.restassured.response.Response;
import static io.restassured.RestAssured.given;
public class TasksApi {
    public Response addTask(String token , Task task) {
        Response response = given()
                .baseUri("https://todo.qacart.com")
                .header("Content-Type", "application/json")
                .body(task)
                .auth().oauth2(token)
                .when()
                .post(EndPoints.API_ADD_TASK_ENDPOINT)
                .then()
                .log().all().extract().response();
        if (response.statusCode() != 201) {
            throw new RuntimeException("something went wrong in adding todo");
        }

        return response;
    }

    public Response deleteTask(String taskId, String token) {
        Response response = given()
                .baseUri("https://todo.qacart.com")
                .auth().oauth2(token)
                .when()
                .delete("/api/v1/tasks/" + taskId)
                .then()
                .log().all()
                .extract().response();

        if (response.statusCode() != 200) {
            throw new RuntimeException("Something went wrong while deleting task");
        }

        return response;
    }
}