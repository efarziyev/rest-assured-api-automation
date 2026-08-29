package dummyjson;

import static io.restassured.RestAssured.given;
import static org.junit.Assert.assertEquals;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.junit.Test;
import utils.DummyJsonReusableMethods;

public class CreateAnotherProductTest extends DummyJsonReusableMethods {

    @Test
    public void createProductWithValidPayload() {
        String requestData = buildProductBody("Pizza", 88.99, "01/28/2021 00:00:00");

        Response response = given()
                .header("Authorization", "Bearer " + getToken())
                .contentType(ContentType.JSON)
                .body(requestData)
                .when()
                .post("https://dummyjson.com/products/add");

        response.prettyPrint();
        assertEquals(201, response.getStatusCode());
    }
}