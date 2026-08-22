package org.example.tests.case1_integration;

import io.qameta.allure.Description;
import io.qameta.allure.Owner;
import org.example.base.BaseTest;
import org.example.endpoints.APIEndpoints;
import org.example.pojos.Booking;
import org.example.pojos.CreateBookingResponse;
import org.testng.ITestContext;
import org.testng.annotations.Test;

public class TestIntegrationScenario1 extends BaseTest {
    //Test Integration Scenario 1
    //1.Create Booking
    //2.Create Token
    //3.Verify Create booking works by making - Get Booking
    //4.Update Booking(booking id,token)
    //5.Delete Booking(booking id,token)

    @Test(groups = {"qa"},priority = 1)
    @Owner("Bhagya")
    @Description("TC#INT1 - Step 1: Verify the booking can be created")
    public void testCreateBooking(ITestContext iTestContext){
        requestSpecification.basePath(APIEndpoints.create_update_deleteURl)
                .body(payloadManager.getJsonString());
        response=requestSpecification.when().post();
        validatableResponse=response.then().log().all().statusCode(200);

        CreateBookingResponse bookingResponse = payloadManager.createBookingResponse(response.asString());
        assertActions.verifyStringKey(bookingResponse.getBooking().getFirstname(),"Jaasritha");
        System.out.println(bookingResponse.getBookingid());
        iTestContext.setAttribute("bookingId",bookingResponse.getBookingid());
    }

    @Test(groups = {"qa"},priority = 2)
    @Owner("Bhagya")
    @Description("TC#INT1 - Step 2: Verify the booking details by id")
    public void testVerifyBooking(ITestContext iTestContext){
        //System.out.println(iTestContext.getAttribute("bookingId"));
        Integer bookingId=(Integer)iTestContext.getAttribute("bookingId");
        String getBasePath=APIEndpoints.create_update_deleteURl+"/"+bookingId;
        requestSpecification.basePath(getBasePath);
        response=requestSpecification.when().get();
        validatableResponse=response.then().log().all().statusCode(200);
        assertActions.verifyStatusCode(response,200);
        Booking booking = payloadManager.getBookingResponse(response.asString());
        assertActions.verifyStringKey(booking.getFirstname(),"Jaasritha");
    }

    @Test(groups = {"qa"},priority = 3)
    @Owner("Bhagya")
    @Description("TC#INT1 - Step 3: Verify the updated booking by id")
    public void testUpdateBooking(ITestContext iTestContext){
        Integer bookingid=(Integer) iTestContext.getAttribute("bookingId");
        String token=getToken();
        iTestContext.setAttribute("tokenValue",token);
        String putPatchUrl=APIEndpoints.create_update_deleteURl+"/"+bookingid;
        requestSpecification
                .basePath(putPatchUrl)
                .cookie("token",token)
                .body(payloadManager.fullUpdateBookingJsonString());

        response=requestSpecification.when().put();
        validatableResponse=response.then().log().all().statusCode(200);
        Booking booking = payloadManager.getBookingResponse(response.asString());
        assertActions.verifyStringKey(booking.getFirstname(),"Azai");
        assertActions.verifyStringKey(booking.getLastname(),"Wenkatesh");

    }
    @Test(groups = {"qa"},priority = 4)
    @Owner("Bhagya")
    @Description("TC#INT1 - Step 3:Delete the booking by id ")
    public void testDeleteBooking(ITestContext iTestContext){
        Integer bookingid=(Integer) iTestContext.getAttribute("bookingId");
        String token=(String)iTestContext.getAttribute("tokenValue") ;

        String deleteURL=APIEndpoints.create_update_deleteURl+"/"+bookingid;
        requestSpecification
                .basePath(deleteURL)
                .cookie("token",token);
        response=requestSpecification.delete();
        validatableResponse=response.then().log().all();
        assertActions.verifyStatusCode(response,201);

    }

}
