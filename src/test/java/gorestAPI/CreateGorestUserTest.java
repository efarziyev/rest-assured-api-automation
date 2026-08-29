package gorestAPI;

import static io.restassured.RestAssured.given;
import static org.junit.Assert.assertEquals;

import org.junit.Test;
import org.junit.experimental.categories.Category;

import utils.RequiresGorestToken;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.jayway.jsonpath.JsonPath;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import requestBuilder.GorestRequestBuilder;
import utils.Base;

@Category(RequiresGorestToken.class)
public class CreateGorestUserTest {

    private static final String BASE_URL =
            "https://gorest.co.in/public/v1/users";

    private static final String TOKEN = Base.getGorestToken();

    @Test
    public void createAndDeleteUser() throws JsonProcessingException {

        GorestRequestBuilder requestBuilder = new GorestRequestBuilder();
        requestBuilder.setName("API Test User");
        requestBuilder.setEmail(
                "api.test." + System.currentTimeMillis() + "@example.com"
        );
        requestBuilder.setGender("male");
        requestBuilder.setStatus("active");

        ObjectMapper objectMapper = new ObjectMapper();

        String requestData = objectMapper
                .writerWithDefaultPrettyPrinter()
                .writeValueAsString(requestBuilder);

        System.out.println(requestData);

        Response createResponse = given()
                .contentType(ContentType.JSON)
                .header("Authorization", "Bearer " + Base.getGorestToken())
                .body(requestBuilder)
                .when()
                .post(BASE_URL);

        int userId = JsonPath.read(
                createResponse.asString(),
                "$.data.id"
        );

        Response deleteResponse = given()
                .header("Authorization", "Bearer " + Base.getGorestToken())
                .when()
                .delete(BASE_URL + "/" + userId);

        assertEquals(204, deleteResponse.getStatusCode());
    }
}
