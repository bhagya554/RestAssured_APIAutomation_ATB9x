package org.example.tests.crud;
import io.qameta.allure.Description;
import org.example.base.BaseTest;
import org.example.endpoints.APIConstants;
import org.example.pojos.BookingResponse;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.given;
import static io.restassured.RestAssured.when;

public class testCreateBooking extends BaseTest {
    //positive and negative test cases of creating the booking

    @Description("Verify Create Booking")
    @Test(groups = {"qa"})
    public void testVerifyCreateBookingPOST01(){

      response= given()
              .spec(requestSpecification)
                .basePath(APIConstants.CREATE_UPDATE_DELETE_BOOKING_URL)
                .body(payloadManager.BookingPayloadAsString())
                .log().all()
              .when()
                .post();
      vRes=response.then().log().all();

        BookingResponse bookingResponse=payloadManager.BookingResponseAsJavaObj(response.asString());
        assertActions.verifyStringKey("harsha",bookingResponse.getBooking().getFirstname());
    }
}
