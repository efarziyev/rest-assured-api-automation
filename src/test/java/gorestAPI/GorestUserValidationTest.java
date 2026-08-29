package gorestAPI;

import com.jayway.jsonpath.JsonPath;
import io.restassured.response.Response;
import org.junit.Test;

import java.util.List;

import static io.restassured.RestAssured.given;
import static org.junit.Assert.assertEquals;

public class GorestUserValidationTest {

    @Test
    public void validateDataCount() {
        String url = "https://gorest.co.in/public/v1/users";

        Response resp = given()
                .param("status", "inactive")
                .when()
                .get(url);

        resp.prettyPrint();

        // validate if default page is page 1

        int page = JsonPath.read(resp.asString(), "$.meta.pagination.page");
        System.out.println(page);
        assertEquals(1, page);

        // current public GoRest default limit is 10
        int limit = JsonPath.read(resp.asString(), "$.meta.pagination.limit");
        System.out.println(limit);
        assertEquals(10, limit);

        // validate if user receives 10 records on page one
        List<?> dataObjList = JsonPath.read(resp.asString(), "$.data[*]");
        assertEquals(10, dataObjList.size());
    }

    @Test
    public void validateStatus() {
        String url = "https://gorest.co.in/public/v1/users";

        Response resp = given()
                .param("status", "inactive")
                .when()
                .get(url);

        resp.prettyPrint();

        List<String> statusList = JsonPath.read(resp.asString(), "$.data[*].status");

        System.out.println(statusList);

        for (String eachValue : statusList) {
            System.out.println("Actual Value: " + eachValue);
            assertEquals("inactive", eachValue);
        }
    }

    @Test
    public void validateGender() {
        String url = "https://gorest.co.in/public/v1/users";

        Response resp = given()
                .param("gender", "male")
                .when()
                .get(url);

        resp.prettyPrint();

        // get all gender values in page one and validate them
        List<String> genderList = JsonPath.read(resp.asString(), "$.data[*].gender");

        System.out.println(genderList);
        for (String eachValue : genderList) {
            System.out.println("Actual Value: " + eachValue);
            assertEquals("male", eachValue);
        }
    }
}