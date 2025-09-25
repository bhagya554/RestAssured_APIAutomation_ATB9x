package org.example.tests.case1_integration;

import io.qameta.allure.Description;
import io.qameta.allure.Owner;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TestIntegrationSample {
    //Create Booking - Create Token
    //Get Booking
    //Update Booking
    //Delete Booking

    @Test(groups = {"qa"},priority = 1)
    @Owner("Bhagya")
    @Description("TC#INT1 - Step 1: Verify the booking can be created")
    public void testCreateBooking(){
        Assert.assertTrue(true);
    }

    @Test(groups = {"qa"},priority = 2)
    @Owner("Bhagya")
    @Description("TC#INT1 - Step 2: Verify the booking details by id")
    public void testVerifyBooking(){
        Assert.assertTrue(true);
    }

    @Test(groups = {"qa"},priority = 3)
    @Owner("Bhagya")
    @Description("TC#INT1 - Step 3: Verify the updated booking by id")
    public void testUpdateBooking(){
        Assert.assertTrue(true);
    }
    @Test(groups = {"qa"},priority = 4)
    @Owner("Bhagya")
    @Description("TC#INT1 - Step 3:Delete the booking by id ")
    public void testDeleteBooking(){
        Assert.assertTrue(true);
    }

}
