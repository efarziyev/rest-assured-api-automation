package dummyjson;

import static io.restassured.RestAssured.given;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;

import com.jayway.jsonpath.JsonPath;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.junit.Test;
import utils.DummyJsonReusableMethods;

public class LoginTest extends DummyJsonReusableMethods {
    private final String loginURL = "https://dummyjson.com/auth/login";

    @Test
    public void getTokenWithMethod() {
        String strReqData = "{\"username\":\"" + getUsername() + "\",\"password\":\"" + getPassword() + "\"}";

        Response resp = given()
                .contentType(ContentType.JSON)
                .body(strReqData)
                .when()
                .post(loginURL);

        assertEquals("DummyJSON login should succeed", 200, resp.getStatusCode());
        String token = JsonPath.read(resp.asString(), "$.accessToken");
        assertNotNull(token);
        System.out.println(token);
    }

    private String getUsername() {
        return getPublicUsername();
    }

    private String getPassword() {
        return getPublicPassword();
    }
}