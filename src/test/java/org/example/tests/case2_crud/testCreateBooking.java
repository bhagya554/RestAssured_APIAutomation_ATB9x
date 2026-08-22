package org.example.tests.case2_crud;

import io.qameta.allure.Description;
import org.example.base.BaseTest;
import org.example.endpoints.APIEndpoints;
import org.example.pojos.CreateBookingResponse;
import org.testng.annotations.Test;

public class testCreateBooking extends BaseTest {
    //positive and negative test cases of creating the booking

    @Description("Verify Create Booking")
    @Test(groups = {"qa"})
    public void testVerifyCreateBookingPOST01(){
        requestSpecification.basePath(APIEndpoints.create_update_deleteURl)
                .body(payloadManager.getJsonString());
        System.out.println("requestSpecification is null? " + (requestSpecification == null));

        response = requestSpecification.when().post();
        validatableResponse = response.then().log().all().statusCode(200);

        CreateBookingResponse bookingResponse = payloadManager.createBookingResponse(response.asString());
        assertActions.verifyStringKey(bookingResponse.getBooking().getFirstname(),"Jaasritha");

    }
}
