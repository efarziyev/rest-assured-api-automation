package utils;

import static io.restassured.RestAssured.given;
import static org.junit.Assert.assertEquals;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.jayway.jsonpath.JsonPath;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import requestBuilder.ProductRequestBuilder;
import requestBuilder.TokenRequestBuilder;

public class DummyJsonReusableMethods {
    final String tokenURL = "https://dummyjson.com/auth/login";
    final String baseURL = "https://dummyjson.com";
    protected static final String DUMMYJSON_PUBLIC_USERNAME = "emilys";
    protected static final String DUMMYJSON_PUBLIC_PASSWORD = "emilyspass";
    private final String userName = DUMMYJSON_PUBLIC_USERNAME;
    private final String password = DUMMYJSON_PUBLIC_PASSWORD;

    public DummyJsonReusableMethods() {
        validateCredential("DummyJSON public demo credentials", userName);
        validateCredential("DummyJSON public demo credentials", password);
    }

    public static String getPublicUsername() {
        return DUMMYJSON_PUBLIC_USERNAME;
    }

    public static String getPublicPassword() {
        return DUMMYJSON_PUBLIC_PASSWORD;
    }

    private static void validateCredential(String label, String value) {
        if (value == null || value.isBlank()) {
            throw new IllegalStateException(
                    label + " are not configured."
            );
        }
    }

    public String buildProductBody(String name, double amount, String dataTime) {
        ProductRequestBuilder reqBuilder = new ProductRequestBuilder();
        reqBuilder.setName(name);
        reqBuilder.setAmount(amount);
        reqBuilder.setProductDateTime(dataTime);
        reqBuilder.setProductType("Travel");
        return convertObjectToString(reqBuilder);
    }

    public Response submitGETRequest(String url) {
        Response response = given()
                .header("Authorization", "Bearer " + getToken())
                .when()
                .get(url);
        response.prettyPrint();
        return response;
    }

    public Response submitTokenRequest(String reqData) {
        return given()
                .contentType(ContentType.JSON)
                .body(reqData)
                .when()
                .post(tokenURL);
    }

    public String convertObjectToString(Object obj) {
        try {
            ObjectMapper objMapper = new ObjectMapper();
            return objMapper.writerWithDefaultPrettyPrinter().writeValueAsString(obj);
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Unable to serialize request object", e);
        }
    }

    public TokenRequestBuilder createTokenRequestData(String userName, String password) {
        TokenRequestBuilder reqBuilder = new TokenRequestBuilder();
        reqBuilder.setUsernameOrEmailAddress(userName);
        reqBuilder.setPassword(password);
        return reqBuilder;
    }

    public String getToken(String userName, String password) {
        String reqData = "{\"username\":\"" + userName + "\",\"password\":\"" + password + "\"}";
        Response resp = submitTokenRequest(reqData);
        assertEquals("DummyJSON login failed", 200, resp.getStatusCode());
        return JsonPath.read(resp.asString(), "$.accessToken");
    }

    public String getToken() {
        return getToken(userName, password);
    }
}