package org.example.modules;

import com.google.gson.Gson;
import org.example.pojos.Booking;
import org.example.pojos.BookingResponse;
import org.example.pojos.Bookingdates;

public class PayloadManager {
    static Gson gson=new Gson();
    //convert java object to json string
    public String getJsonString(){
        Booking booking = new Booking();
        booking.setFirstname("Jaasritha");
        booking.setLastname("Guthula");
        booking.setTotalprice(678);
        booking.setDepositpaid(true);
        Bookingdates bookingdates = new Bookingdates();
        bookingdates.setCheckin("2018-11-21");
        bookingdates.setCheckout("2019-11-21");
        booking.setBookingdates(bookingdates);
        booking.setAdditionalneeds("lunch");
        String payloadString = gson.toJson(booking);
        return payloadString;
    }
    //convert json string to java object
    public BookingResponse getBookingResponse(String responseAsString){
        BookingResponse bookingResponse = gson.fromJson(responseAsString,BookingResponse.class);
        return bookingResponse;
    }
}
