package dummyjson;

import static io.restassured.RestAssured.given;
import static org.junit.Assert.assertEquals;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.junit.Test;
import utils.DummyJsonReusableMethods;

public class CreateProductTest extends DummyJsonReusableMethods {
    String createProductURL = "https://dummyjson.com/products/add";

    @Test
    public void submitProductCreation() {
        String requestData = buildProductBody("Train ticket to Boston", 600.99, "02/28/2022 00:00:00");

        Response response = given()
                .header("Authorization", "Bearer " + getToken())
                .contentType(ContentType.JSON)
                .body(requestData)
                .when()
                .post(createProductURL);

        response.prettyPrint();
        assertEquals(201, response.getStatusCode());
    }
}