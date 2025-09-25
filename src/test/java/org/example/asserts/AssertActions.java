package org.example.asserts;
import static org.assertj.core.api.Assertions.*;
import io.restassured.response.Response;
import static org.testng.Assert.assertEquals;

public class AssertActions {
    //common assertionds - which can be reused
    public void verifyResponseBody(String actual,String expected,String description){
        assertEquals(actual,expected,description);
    }
    public void verifyResponseBody(int actual,int expected,String description){
        assertEquals(actual,expected,description);
    }
    public void verifyStatusCode(Response response, int expected){
        assertEquals(response.getStatusCode(),expected);
    }

    public void verifyStringKey(String keyExpect,String keyActual){
        //assertJ
        assertThat(keyActual).isNotBlank().isNotNull();
        assertThat(keyActual).isEqualTo(keyExpect);
    }

}
