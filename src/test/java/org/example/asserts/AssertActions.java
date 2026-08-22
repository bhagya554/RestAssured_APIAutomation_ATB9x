package org.example.asserts;
import io.restassured.response.Response;
import static org.testng.Assert.assertEquals;
import static org.assertj.core.api.Assertions.*;
public class AssertActions {
    //Common Assertions which can be reused

    public void verifyResponseBody(String actual,String expected,String description){
        assertEquals(actual,expected,description);
    }

    public void verifyResponseBody(int actual,int expected,String description){
        assertEquals(actual,expected,description);
    }

    public void verifyStatusCode(Response response, Integer expectedStatusCode){
        assertEquals(response.getStatusCode(),expectedStatusCode);
    }

    public void verifyStringKey(String keyExpect,String keyActual){
        assertThat(keyActual).isEqualTo(keyExpect).isNotBlank().isNotNull().isNotEmpty();
    }
}
