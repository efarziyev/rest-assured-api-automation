package gorestAPI;

import org.junit.Test;
import org.junit.experimental.categories.Category;

import io.restassured.response.Response;
import utils.Base;
import utils.RequiresGorestToken;

import static io.restassured.RestAssured.given;
@Category(RequiresGorestToken.class)
public class DeleteUserTest {

	@Test
	public void deleteUser() {
		
		String url = "https://gorest.co.in/public/v1/users/4819";
		Response resp = given()
	                           .header("Authorization","Bearer " + Base.getGorestToken())
	                        .when()
	                           .delete(url);
		System.out.println(resp.getStatusCode());
	}
}
