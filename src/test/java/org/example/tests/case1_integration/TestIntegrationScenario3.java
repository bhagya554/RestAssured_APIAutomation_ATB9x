package org.example.tests.case1_integration;

import io.qameta.allure.Description;
import io.qameta.allure.Owner;
import org.example.base.BaseTest;
import org.example.endpoints.APIEndpoints;
import org.example.pojos.Booking;
import org.example.pojos.BookingId;
import org.testng.ITestContext;
import org.testng.annotations.Test;

import java.util.List;

public class TestIntegrationScenario3 extends BaseTest {
    //Test Integration Scenario 1
    //1.Get a Booking from Get All
    //2.Try to Delete that booking

    @Test(groups = {"qa"},priority = 1)
    @Owner("Bhagya")
    @Description("TC#INT1 - Step 1: Verify the get all bookings")
    public void testGetAllBookings(ITestContext iTestContext){
        requestSpecification.basePath(APIEndpoints.create_update_deleteURl);

        response=requestSpecification.when().get();
        validatableResponse=response.then().log().all().statusCode(200);

        List<BookingId> allBookingId=payloadManager.parseBookingIds(response.asString());
        iTestContext.setAttribute("bookingid",allBookingId.get(1).getBookingid());
       }

    @Test(groups = {"qa"},priority = 2)
    @Owner("Bhagya")
    @Description("TC#INT1 - Step 2: Verify the booking details by id")
    public void testVerifyBooking(ITestContext iTestContext){
        //System.out.println(iTestContext.getAttribute("bookingId"));
        Integer bookingId=(Integer)iTestContext.getAttribute("bookingid");
        String getBasePath=APIEndpoints.create_update_deleteURl+"/"+bookingId;
        requestSpecification.basePath(getBasePath);
        response=requestSpecification.when().get();
        validatableResponse=response.then().log().all().statusCode(200);
        }


    @Test(groups = {"qa"},priority = 4)
    @Owner("Bhagya")
    @Description("TC#INT1 - Step 3:Delete the booking by id ")
    public void testDeleteBooking(ITestContext iTestContext){
        Integer bookingid=(Integer) iTestContext.getAttribute("bookingid");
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
