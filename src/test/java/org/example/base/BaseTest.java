package org.example.base;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSpecification;
import org.example.endpoints.APIEndpoints;
import org.example.modules.PayloadManager;
import org.example.asserts.*;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import static io.restassured.RestAssured.given;


public class BaseTest {

    public RequestSpecification requestSpecification;
    public Response response;
    public ValidatableResponse validatableResponse;
    public PayloadManager payloadManager;
    public APIEndpoints apiEndpoints;
    public AssertActions assertActions;

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        System.out.println("BaseTest setup is running...");

        requestSpecification = given()
                .spec(new RequestSpecBuilder()
                        .setBaseUri(APIEndpoints.baseURL)
                        .addHeader("Content-Type", "application/json")
                        .build())
                .log().all();

        payloadManager = new PayloadManager();
        apiEndpoints = new APIEndpoints();
        assertActions = new AssertActions();
    }

    public String getToken()
    {
        requestSpecification=given().baseUri(APIEndpoints.baseURL)
                .basePath(APIEndpoints.Auth_URL)
                .contentType(ContentType.JSON)
                .body(payloadManager.sendAuthPayload());
        response=requestSpecification.log().all().when().post();
        validatableResponse=response.then().log().all();
        validatableResponse.statusCode(200);
        String token= payloadManager.getTokenFromAuthResponse(response.asString());
        return  token;
    }




}
