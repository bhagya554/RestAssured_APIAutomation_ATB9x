package org.example.modules;
import com.google.gson.Gson;
import org.example.pojos.*;

public class PayloadManager {
    Booking booking=new Booking();
    BookingDates bookingDates=new BookingDates();
    BookingResponse bookingResponse;
    Auth auth = new Auth();
    AuthResponse authResponse;
    Gson gson=new Gson();
    //Converting Java Object to json string
    public String BookingPayloadAsString(){
        booking.setFirstname("harsha");
        booking.setLastname("guthula");
        booking.setDepositpaid(false);
        booking.setTotalprice(700);
        bookingDates.setCheckin("2018-11-21");
        bookingDates.setCheckout("2019-11-21");
        booking.setBookingdates(bookingDates);
        booking.setAdditionalneeds("lunch");
        String payloadString=gson.toJson(booking);
        return payloadString;
    }

    //Converting json string to Java Object
    public BookingResponse BookingResponseAsJavaObj(String responseString){
        bookingResponse=gson.fromJson(responseString, BookingResponse.class);
        return bookingResponse;
    }
}
