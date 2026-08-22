package org.example.tests.sample;

import io.qameta.allure.Description;
import io.qameta.allure.Owner;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TestIntegrationSample {

    //Create Booking,Token
    //Get Booking
    //Update Booking
    //Delete Booking

    @Test(groups="qa",priority = 1)
    @Owner("Bhagya")
    @Description("TCINT#1 - Step 1. Verify that Booking can be Created")
    public void createBooking(){
        Assert.assertTrue(true);
    }

    @Test(groups="qa",priority = 2)
    @Owner("Bhagya")
    @Description("TCINT#1 - Step 2. Test Verify Booking")
    public void testVerifyBookingId(){
        Assert.assertTrue(true);
    }

    @Test(groups="qa",priority = 3)
    @Owner("Bhagya")
    @Description("TCINT#1 - Step 3. Verify Updated Booking by ID")
    public void updateBooking(){
        Assert.assertTrue(true);
    }

    @Test(groups="qa",priority = 4)
    @Owner("Bhagya")
    @Description("TCINT#1 - Step 4. Verify Delete Booking by id")
    public void deleteBooking(){
        Assert.assertTrue(true);
    }



}
