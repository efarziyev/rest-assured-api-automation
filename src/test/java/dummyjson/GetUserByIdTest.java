package dummyjson;

import static io.restassured.RestAssured.given;
import static org.junit.Assert.assertEquals;

import com.jayway.jsonpath.JsonPath;
import io.restassured.response.Response;
import org.junit.Test;
import utils.DummyJsonReusableMethods;

public class GetUserByIdTest extends DummyJsonReusableMethods {
    String userByIdURL = "https://dummyjson.com/users/1";

    @Test
    public void getUserById() {
        Response response = given()
                .header("Authorization", "Bearer " + getToken())
                .when()
                .get(userByIdURL);
        response.prettyPrint();

        response = submitGETRequest(userByIdURL);
        assertEquals(200, response.getStatusCode());

        String username = JsonPath.read(response.asString(), "$.username");
        System.out.println(username);
        assertEquals("emilys", username);
    }
}