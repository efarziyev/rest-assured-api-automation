package gorestAPI;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import utils.Base;
import utils.RequiresGorestToken;

import static io.restassured.RestAssured.given;

@Category(RequiresGorestToken.class)
public class CreateUserTest {

    @Test
    public void createNewUser() {
        String url = "https://gorest.co.in/public/v1/users";
        String requestBody = "{\r\n"
                + "      \"id\": 2642,\r\n"
                + "            \"name\": \"qiqe Kapoor\",\r\n"
                + "            \"email\": \"r_cda@schmeler.org\",\r\n"
                + "            \"gender\": \"female\",\r\n"
                + "            \"status\": \"active\"\r\n"
                + "}";

        Response resp = given()
                //.header("Content-Type","application/json")
                .contentType(ContentType.JSON)
                .header("Authorization", "Bearer " + Base.getGorestToken())
                .body(requestBody)
                .when()
                .post(url);

        resp.prettyPrint();
    }
}
