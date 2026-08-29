package dummyjson;

import static io.restassured.RestAssured.given;

import com.jayway.jsonpath.JsonPath;
import io.restassured.response.Response;
import java.util.List;
import org.junit.Test;
import utils.DummyJsonReusableMethods;

public class GetUsersTest extends DummyJsonReusableMethods {

    String usersUrl = "https://dummyjson.com/users";

    @Test
    public void getUserList() {
        Response response = given()
                .header("Authorization", "Bearer " + getToken())
                .when()
                .get(usersUrl);

        response.prettyPrint();
        response = submitGETRequest(usersUrl);

        List<String> userList = JsonPath.read(response.asString(), "$.users[*].id");
        System.out.println(userList.size());
    }
}