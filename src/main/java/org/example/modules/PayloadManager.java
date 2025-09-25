package org.example.modules;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import org.example.pojos.*;

import java.util.ArrayList;
import java.util.List;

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

    public String fullUpdateBookingJsonString(){
        Booking booking = new Booking();
        booking.setFirstname("Azai");
        booking.setLastname("Wenkatesh");
        booking.setTotalprice(890);
        booking.setDepositpaid(false);
        Bookingdates bookingdates = new Bookingdates();
        bookingdates.setCheckin("2018-09-21");
        bookingdates.setCheckout("2019-09-21");
        booking.setBookingdates(bookingdates);
        booking.setAdditionalneeds("breakfast");
        String payloadString = gson.toJson(booking);
        return payloadString;
    }
    //convert json string to java object
    public CreateBookingResponse createBookingResponse(String responseAsString){
        CreateBookingResponse createBookingResponse = gson.fromJson(responseAsString, CreateBookingResponse.class);
        return createBookingResponse;
    }

    public Booking getBookingResponse(String responseAsString){
        Booking bookingResponse = gson.fromJson(responseAsString,Booking.class);
        return bookingResponse;
    }

    public String sendAuthPayload(){
        Auth auth = new Auth();
        auth.setUsername("admin");
        auth.setPassword("password123");
        String authPayloadString=gson.toJson(auth);
        return authPayloadString;
    }

    public String getTokenFromAuthResponse(String authResponseString){
        AuthResponse authResponse = gson.fromJson(authResponseString, AuthResponse.class);
        return authResponse.getToken();
    }

    public List<BookingId> parseBookingIds(String responseAsString){
        List<BookingId> bookingIds = new ArrayList<>();
        JsonArray jsonArray = JsonParser.parseString(responseAsString).getAsJsonArray();
        for (JsonElement element : jsonArray) {
            BookingId id = gson.fromJson(element, BookingId.class);
            bookingIds.add(id);
        }

        return bookingIds;

    }
}
