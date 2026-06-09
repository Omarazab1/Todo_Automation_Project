package com.todo.qacart.utils;
import com.github.javafaker.Faker;
import com.todo.qacart.objects.User;


public class UserUtils {

    public static User generateRandomUtils() {
        Faker faker = new Faker();
        String firstName = faker.name().firstName();
        String lastName = faker.name().lastName();
        String email = firstName.toLowerCase() + System.currentTimeMillis() + "@example.com";
        String password = "Test12345!";
        return new User(firstName, lastName, email, password);
    }
}
