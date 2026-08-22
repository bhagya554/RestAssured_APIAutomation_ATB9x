package org.example.tests.case1_integration;

import io.qameta.allure.Description;
import io.qameta.allure.Owner;
import org.example.base.BaseTest;
import org.example.endpoints.APIEndpoints;
import org.example.pojos.Booking;
import org.example.pojos.CreateBookingResponse;
import org.testng.ITestContext;
import org.testng.annotations.Test;

public class TestIntegrationScenario2 extends BaseTest {
    //Test Integration Scenario 2
    //1.Create Booking
    //2.Delete Booking(booking id,token)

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

    @Test(groups = {"qa"},priority = 4)
    @Owner("Bhagya")
    @Description("TC#INT1 - Step 3:Delete the booking by id ")
    public void testDeleteBooking(ITestContext iTestContext){
        Integer bookingid=(Integer) iTestContext.getAttribute("bookingId");
        String token=getToken();

        String deleteURL=APIEndpoints.create_update_deleteURl+"/"+bookingid;
        requestSpecification
                .basePath(deleteURL)
                .cookie("token",token);
        response=requestSpecification.delete();
        validatableResponse=response.then().log().all();
        assertActions.verifyStatusCode(response,201);

    }

}
