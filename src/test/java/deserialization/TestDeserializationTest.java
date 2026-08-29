package deserialization;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.restassured.response.Response;
import org.junit.Test;
import utils.DummyJsonReusableMethods;

import static utils.Base.property;

public class TestDeserializationTest extends DummyJsonReusableMethods {

    DummyJsonReusableMethods dummyJsonReusableMethods = new DummyJsonReusableMethods();

    @Test
    public void test() throws JsonProcessingException {
//		submit GET request to Personal Info API
        Response resp = submitGETRequest(property.getProperty("PersonalInfo_URL"));

//		deserialization >> Convert response (Json) to Java Object
        ObjectMapper objMapper = new ObjectMapper();
        PersonalInfoResponse apiResponse = objMapper.readValue(resp.asString(), PersonalInfoResponse.class);
    }
}
