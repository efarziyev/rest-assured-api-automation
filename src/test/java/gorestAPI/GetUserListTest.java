package gorestAPI;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.junit.Test;

import static io.restassured.RestAssured.given;
import static org.junit.Assert.*;

public class GetUserListTest {

    @Test
    public void TestGorestList() {
        RestAssured.baseURI = "https://gorest.co.in/public/v1/users";

        Response resp = given()
                .param("gender", "male")
                .param("status", "active")
                .when()
                .get();

        System.out.println(resp.asString());

        //validate/assert status code
        int expectedStatusCode = 200;
        resp.then().statusCode(expectedStatusCode);

        //retrieve value from response by path
        int totalNum = resp.then().extract().path("meta.pagination.total");
        System.out.println(totalNum);

        totalNum = resp.then().extract().path("meta.pagination.limit");
        System.out.println(totalNum);

        // validate content type of response
        resp.then().contentType(ContentType.JSON);


        resp.prettyPrint();
    }

    @Test
    public void getGorestList() {
        String url = "https://gorest.co.in/public/v1/users";
        Response resp = given()
                .param("gender", "male")
                .param("status", "active")
                .when()
                .get(url);

        // convert response to string and print it
        String strResp = resp.asString();
        assertNotNull(strResp);
        assertFalse(strResp.isEmpty());

        int actualStatusCode = resp.getStatusCode();
        System.out.println(resp.getStatusCode());
        assertEquals(200, actualStatusCode);
    }
}
