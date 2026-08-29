package utils;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import requestBuilder.GorestRequestBuilder;

import static io.restassured.RestAssured.given;

public class GorestReusableMethods {


    private final String URL = "https://gorest.co.in/public/v1/users";
    private final String TOKEN = Base.getGorestToken();

    public Response submitDeleteRequest(int recordID) {
        Response respDelete = given()
                .header("Authorization", "Bearer " + Base.getGorestToken())
                .when()
                .delete(URL + "/" + recordID);
        return respDelete;
    }

    public Response submitPutRequest(Object reqUpdater, int recordID) {

        Response respPut = given()
                .contentType(ContentType.JSON)
                .header("Authorization", TOKEN)
                .body(reqUpdater)
                .when()
                .put(URL + "/" + recordID);

        respPut.prettyPrint();

        return respPut;

    }

    /**
     * @author Elman Farziyev
     * @see create new Gorest user with POST method
     */
    public Response submitPostRequest(Object reqBuilder) {

        Response respPost = given()
                .contentType(ContentType.JSON)
                .header("Authorization", TOKEN)
                .body(reqBuilder)
                .when()
                .post(URL);
        respPost.prettyPrint();

        return respPost;
    }

    /**
     * @author Elman Farziyev
     * @see submit GET request and return response object
     */

    public Response getUserByID(int recordID) {

        Response response = given()
                .header("Authorization", TOKEN)
                .when()
                .get(URL + "/" + recordID);

        return response;

    }

    /**
     * @author Elman Farziyev
     * @see create request data from GorestRequestBuilder class
     */

    public GorestRequestBuilder createRequestData(String name, String email, String gender, String status) {
        GorestRequestBuilder reqBuilder = new GorestRequestBuilder();
        reqBuilder.setName(name);
        reqBuilder.setEmail(email);
        reqBuilder.setGender(gender);
        reqBuilder.setStatus(status);
        return reqBuilder;
    }

    /**
     * @param reqBuilder
     * @author Elman Farziyev
     * @see convert Object To String
     */

    public String convertObjectToString(Object reqBuilder) {
        ObjectMapper objMapper = new ObjectMapper();
        String reqData = "";
        try {
            reqData = objMapper.writerWithDefaultPrettyPrinter().writeValueAsString(reqBuilder);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }
        return reqData;
    }
}


