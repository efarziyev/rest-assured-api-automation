package dummyjson;

import io.restassured.response.Response;
import org.junit.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.notNullValue;

public class InvalidLoginTest {

    @Test
    public void invalidLoginShouldReturnError() {

        String requestBody = """
                {
                    "username": "invalid_user",
                    "password": "invalid_password"
                }
                """;

        Response response =
                given()
                    .contentType("application/json")
                    .body(requestBody)
                .when()
                    .post("https://dummyjson.com/auth/login");

        response.then()
                .statusCode(400)
                .body("message", notNullValue());
    }
}
