package com.todo.qacart.Api;

import com.todo.qacart.config.EndPoints;
import com.todo.qacart.objects.User;
import com.todo.qacart.utils.UserUtils;
import io.restassured.http.Cookie;
import io.restassured.response.Response;

import java.util.List;

import static io.restassured.RestAssured.given;

public class RegisterApi {
    private String accessToken;
    private List<Cookie> cookies;
    private String userID;
    private String firstName;

    public String getAccessToken(){ return this.accessToken; }
    public List<Cookie> getCookie(){ return this.cookies; }
    public String getUserId(){ return this.userID; }
    public String getFirstName(){ return this.firstName; }

    public void register(){
        User user = UserUtils.generateRandomUtils();
        Response response = given()
                .baseUri("https://todo.qacart.com")
                .header("Content-Type" , "application/json")
                .body(user)
                .when()
                .post(EndPoints.API_REGISTER_ENDPOINT)
                .then()
                .log().all() // كافية جداً لطباعة كل شيء
                .extract().response();

        if (response.statusCode() != 201) {
            System.out.println("Registration Failed! Status Code: " + response.statusCode());
            System.out.println("Response Body: " + response.asString());
            throw new RuntimeException("Registration Failed due to unstable environment or invalid payload");
        }

        // سحب البيانات بأمان
        cookies = response.detailedCookies().asList();
        accessToken = response.path("access_token");
        userID = response.path("userID");
        firstName = response.path("firstName");
    }
}