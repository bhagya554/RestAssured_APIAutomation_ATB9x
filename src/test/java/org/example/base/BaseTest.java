package org.example.base;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSpecification;
import org.example.asserts.AssertActions;
import org.example.endpoints.APIConstants;
import org.example.modules.PayloadManager;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import static io.restassured.RestAssured.given;
public class BaseTest {
    //common to all testcases
    //BaseURL and content-type are common

    public RequestSpecification requestSpecification;
    public Response response;
    public ValidatableResponse vRes;
    public PayloadManager payloadManager;
    public AssertActions assertActions;

    @BeforeMethod(alwaysRun = true)
    public void setUp(){
        payloadManager =new PayloadManager();
        assertActions=new AssertActions();
        //Setup BaseURL and content-type as they are common
//        requestSpecification=
//              given()
//                .baseUri(APIConstants.BASE_URL)
//                .contentType("application/json")
//                .log().all();

        requestSpecification=new RequestSpecBuilder()
                    .setBaseUri(APIConstants.BASE_URL)
                    .addHeader("Content-Type","application/json")
                    .build();

    }

//    public String getToken()
//    {
//        requestSpecification=given().baseUri(APIConstants.BASE_URL)
//                .basePath(APIConstants.AUTH_URL)
//                .contentType(ContentType.JSON)
//                .body(payloadManager.sendAuthPayload());
//
//        response=requestSpecification.log().all().when().post();
//
//        vRes=response.then().log().all();
//
//        vRes.statusCode(200);
//        String token= payloadManager.getTokenFromAuthResponse(response.asString());
//        return  token;
//    }
}
