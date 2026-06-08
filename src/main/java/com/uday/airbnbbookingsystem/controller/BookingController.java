package com.uday.airbnbbookingsystem.controller;

import com.uday.airbnbbookingsystem.dto.request.CreateBookingRequest;
import com.uday.airbnbbookingsystem.dto.response.BookingResponse;
import com.uday.airbnbbookingsystem.service.BookingService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/bookings")
@RequiredArgsConstructor
public class BookingController {

    private final BookingService bookingService;

    @PostMapping
    public ResponseEntity<BookingResponse> createBooking(
            @Valid @RequestBody CreateBookingRequest request) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(
                        bookingService.createBooking(request)
                );
    }

    @GetMapping("/guest/{guestId}")
    public ResponseEntity<List<BookingResponse>> getBookingsByGuest(
            @PathVariable Long guestId) {

        return ResponseEntity.ok(
                bookingService.getBookingsByGuest(guestId)
        );
    }
    @PutMapping("/{id}/cancel")
    public ResponseEntity<String>
    cancelBooking(
            @PathVariable Long id) {

        bookingService.cancelBooking(id);

        return ResponseEntity.ok(
                "Booking Cancelled Successfully");
    }
    @GetMapping("/property/{propertyId}")
    public ResponseEntity<List<BookingResponse>>
    getBookingsByProperty(
            @PathVariable Long propertyId) {

        return ResponseEntity.ok(
                bookingService.getBookingsByProperty(
                        propertyId));
    }
    
}