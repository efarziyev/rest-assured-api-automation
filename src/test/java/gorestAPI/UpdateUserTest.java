package gorestAPI;

import static io.restassured.RestAssured.given;

import org.junit.Test;
import org.junit.experimental.categories.Category;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.jayway.jsonpath.JsonPath;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

import requestBuilder.GorestRequestBuilder;
import utils.Base;
import utils.RequiresGorestToken;

@Category(RequiresGorestToken.class)
public class UpdateUserTest {

    @Test
    public void updateUser() throws JsonProcessingException {

        // 1.Create request data object
        GorestRequestBuilder reqBuilder = new GorestRequestBuilder();
        reqBuilder.setName("API teacher");
        reqBuilder.setEmail("aadpi@yooll.io");
        reqBuilder.setGender("male");
        reqBuilder.setStatus("active");

        // 2. Convert Java Object to string
        ObjectMapper objMapper = new ObjectMapper();
        String strReqData = objMapper.writerWithDefaultPrettyPrinter().writeValueAsString(reqBuilder);
        System.out.println(strReqData);

        // 3. Submit Post request to create a new Gorest user
        String url = "https://gorest.co.in/public/v1/users";
        Response resp = given()
                .contentType(ContentType.JSON)
                .header("Authorization", "Bearer " + Base.getGorestToken())
                .body(reqBuilder)
                .when()
                .post(url);

        resp.prettyPrint();

        // 4. get unique id of new user
        int id = JsonPath.read(resp.asString(), "$.data.id");
        System.out.println(id);

        //5. Update data with put method
        GorestRequestBuilder updateReqBuilder = new GorestRequestBuilder();
        updateReqBuilder.setName("Selenium teacher");
        updateReqBuilder.setEmail("addddssapi@yooueell.io");
        updateReqBuilder.setGender("male");
        updateReqBuilder.setStatus("inactive");

        //6.Submit PUT request to update record

        Response updateResp = given()
                .contentType(ContentType.JSON)
                .header("Authorization", "Bearer " + Base.getGorestToken())
                .body(updateReqBuilder)
                .when()
                .put(url + "/" + id);
        System.out.println("******* After update*******");
        updateResp.prettyPrint();
    }
}
