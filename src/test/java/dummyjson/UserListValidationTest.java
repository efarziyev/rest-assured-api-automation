package dummyjson;

import static io.restassured.RestAssured.given;
import static org.junit.Assert.assertEquals;

import io.restassured.response.Response;
import org.junit.Test;
import utils.DummyJsonReusableMethods;

public class UserListValidationTest extends DummyJsonReusableMethods {
    private final String userListURL = "https://dummyjson.com/users";

    @Test
    public void validateUserList() {
        Response response = given()
                .header("Authorization", "Bearer " + getToken())
                .when()
                .get(userListURL);
        response.prettyPrint();

        assertEquals(200, response.getStatusCode());
        submitGETRequest(userListURL);
    }
}