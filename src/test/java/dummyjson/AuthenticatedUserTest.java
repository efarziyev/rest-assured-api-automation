package dummyjson;

import static io.restassured.RestAssured.given;
import static org.junit.Assert.assertEquals;

import io.restassured.response.Response;
import org.junit.Test;
import utils.DummyJsonReusableMethods;

public class AuthenticatedUserTest extends DummyJsonReusableMethods {
    private final String authenticatedUserURL = "https://dummyjson.com/auth/me";

    @Test
    public void getAuthenticatedUserData() {
        Response response = given()
                .header("Authorization", "Bearer " + getToken())
                .when()
                .get(authenticatedUserURL);

        response.prettyPrint();
        assertEquals(200, response.getStatusCode());
        submitGETRequest(authenticatedUserURL);
    }
}