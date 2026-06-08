package com.uday.airbnbbookingsystem.service;

import com.uday.airbnbbookingsystem.dto.request.CreateBookingRequest;
import com.uday.airbnbbookingsystem.dto.response.BookingResponse;

import java.util.List;

public interface BookingService {

    BookingResponse createBooking(
            CreateBookingRequest request);

    List<BookingResponse> getBookingsByGuest(
            Long guestId);

    void cancelBooking(Long bookingId);

    List<BookingResponse> getBookingsByProperty(
            Long propertyId);


}