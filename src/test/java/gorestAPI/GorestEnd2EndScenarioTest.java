package gorestAPI;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.jayway.jsonpath.JsonPath;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.apache.commons.io.FileUtils;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import requestBuilder.GorestRequestBuilder;
import utils.Base;
import utils.GorestReusableMethods;
import utils.RequiresGorestToken;

import java.io.File;
import java.io.IOException;

import static io.restassured.RestAssured.given;
import static org.junit.Assert.assertEquals;

@Category(RequiresGorestToken.class)
public class GorestEnd2EndScenarioTest extends GorestReusableMethods {
    private String url = "https://gorest.co.in/public/v1/users";

    @Test
    public void end2End() throws IOException {

        //1.Create request data from java object (by using Encapsulation concept)

        // first option
        GorestRequestBuilder reqBuilder = new GorestRequestBuilder();
        reqBuilder.setName("API cohort");
        reqBuilder.setEmail("aapi@yootevtll.io");
        reqBuilder.setGender("male");
        reqBuilder.setStatus("active");

        // second option
        reqBuilder = createRequestData("API cohort", "iok@y.io", "male", "active");

        //2. Convert the 'reqBuilder' object to a JSON string with pretty-print formatting

        // first option
        ObjectMapper objMapper = new ObjectMapper();
        String reqData = objMapper.writerWithDefaultPrettyPrinter().writeValueAsString(reqBuilder);
        System.out.println(reqData);

        // second option
        reqData = convertObjectToString(reqBuilder);

        //	3. Submit POST request to create a new user

        // first option
        String url = "https://gorest.co.in/public/v1/users";
        Response respPost = given()
                .contentType(ContentType.JSON)
                .header("Authorization", "Bearer " + Base.getGorestToken())
                .body(reqBuilder)
                .when()
                .post(url);
        respPost.prettyPrint();

        // second option
        respPost = submitPostRequest(reqBuilder);

        //	4. Validate status code is 201
        assertEquals(201, respPost.getStatusCode());

        // 5. Write response to an external file
        String filePath = "./src/test/resources/testData/ResponseData";
        File file = new File(filePath);
        FileUtils.writeStringToFile(file, respPost.asPrettyString());

        //  6. Get unique id from response
        int recordID = JsonPath.read(respPost.asString(), "$.data.id");
        System.out.println("recordID:  " + recordID);

        //	7. Use GetUserByID method to validate if data is created
        Response getResponse = given()
                .header("Authorization", "Bearer " + Base.getGorestToken())
                .when()
                .get(url + "/" + recordID);

        getResponse = getUserByID(recordID);

        //	8. Validate the status code is 200
        assertEquals(200, getResponse.getStatusCode());

        //	9. Update name and status of that record with PUT method

        // first option
        GorestRequestBuilder reqUpdater = new GorestRequestBuilder();
        reqUpdater.setName("Selenium cohort");
        reqUpdater.setEmail("aapi@yootevtll.io");
        reqUpdater.setGender("male");
        reqUpdater.setStatus("inactive");

        // second option
        reqUpdater = createRequestData("Selenium cohort", "upi@yasfl.io", "male", "inactive");

        Response respPut = given()
                .contentType(ContentType.JSON)
                .header("Authorization", "Bearer " + Base.getGorestToken())
                .body(reqUpdater)
                .when()
                .put(url + "/" + recordID);

        respPut.prettyPrint();

        respPut = submitPutRequest(reqUpdater, recordID);

        //	10.Validate the status code is 200
        assertEquals(200, respPut.getStatusCode());

        //	11.Use GetUserByID method to validate if data is updated (Validate if you see updated values in response)
        Response getResponse2 = given()
                .header("Authorization", "Bearer " + Base.getGorestToken())
                .when()
                .get(url + "/" + recordID);

        getResponse2 = getUserByID(recordID);
        assertEquals(200, getResponse2.getStatusCode());

        // validation of updated values
        String name = JsonPath.read(getResponse2.asString(), "$.data.name");
        assertEquals("Selenium cohort", name);

        String status = JsonPath.read(getResponse2.asString(), "$.data.status");
        assertEquals("inactive", status);

        //	12.  Delete record by using DELETE method
        Response respDelete = given()
                .header("Authorization", "Bearer " + Base.getGorestToken())
                .when()
                .delete(url + "/" + recordID);

        respDelete = submitDeleteRequest(recordID);

        assertEquals(204, respDelete.getStatusCode());

        //	13. Use GetUserByID method to validate if data is deleted (Validate status code is 404 and error message is "Resource not found" )
        Response getResponse3 = given()
                .header("Authorization", "Bearer " + Base.getGorestToken())
                .when()
                .get(url + "/" + recordID);

        getResponse3 = getUserByID(recordID);
        assertEquals(404, getResponse3.getStatusCode());

        String errorMessage = JsonPath.read(getResponse3.asString(), "$.data.message");
        System.out.println(errorMessage);
        assertEquals("Resource not found", errorMessage);
    }


}