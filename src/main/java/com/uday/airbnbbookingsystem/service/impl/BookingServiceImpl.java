package com.uday.airbnbbookingsystem.service.impl;

import com.uday.airbnbbookingsystem.dto.request.CreateBookingRequest;
import com.uday.airbnbbookingsystem.dto.response.BookingResponse;
import com.uday.airbnbbookingsystem.entity.Booking;
import com.uday.airbnbbookingsystem.entity.Property;
import com.uday.airbnbbookingsystem.entity.User;
import com.uday.airbnbbookingsystem.enums.BookingStatus;
import com.uday.airbnbbookingsystem.repository.BookingRepository;
import com.uday.airbnbbookingsystem.repository.PropertyRepository;
import com.uday.airbnbbookingsystem.repository.UserRepository;
import com.uday.airbnbbookingsystem.service.BookingService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.temporal.ChronoUnit;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class BookingServiceImpl implements BookingService {

    private final BookingRepository bookingRepository;
    private final PropertyRepository propertyRepository;
    private final UserRepository userRepository;


    @Transactional
    @Override
    public BookingResponse createBooking(
            CreateBookingRequest request){

        Property property = propertyRepository.findById(
                        request.getPropertyId())
                .orElseThrow(() ->
                        new RuntimeException("Property not found"));

        User guest = userRepository.findById(
                        request.getGuestId())
                .orElseThrow(() ->
                        new RuntimeException("Guest not found"));

        boolean alreadyBooked =
                !bookingRepository
                        .findByPropertyAndStartDateLessThanEqualAndEndDateGreaterThanEqual(
                                property,
                                request.getEndDate(),
                                request.getStartDate()
                        )
                        .isEmpty();

        if (alreadyBooked) {
            throw new RuntimeException(
                    "Property already booked for selected dates");
        }

        long nights = ChronoUnit.DAYS.between(
                request.getStartDate(),
                request.getEndDate()
        );

        double totalPrice =
                nights * property.getPricePerNight();

        Booking booking = Booking.builder()
                .property(property)
                .guest(guest)
                .startDate(request.getStartDate())
                .endDate(request.getEndDate())
                .totalPrice(totalPrice)
                .status(BookingStatus.CONFIRMED)
                .build();

        Booking saved = bookingRepository.save(booking);

        log.info(
                "Booking Created - ID: {}",
                saved.getId()
        );

        return mapToResponse(saved);
    }

    @Override
    public List<BookingResponse> getBookingsByGuest(
            Long guestId) {

        User guest = userRepository.findById(guestId)
                .orElseThrow(() ->
                        new RuntimeException("Guest not found"));

        return bookingRepository.findByGuest(guest)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    private BookingResponse mapToResponse(
            Booking booking) {

        return BookingResponse.builder()
                .id(booking.getId())
                .propertyId(booking.getProperty().getId())
                .guestId(booking.getGuest().getId())
                .totalPrice(booking.getTotalPrice())
                .status(booking.getStatus())
                .build();
    }
    @Override
    public void cancelBooking(
            Long bookingId) {

        Booking booking =
                bookingRepository.findById(
                                bookingId)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Booking not found"));

        booking.setStatus(
                BookingStatus.CANCELLED);

        bookingRepository.save(booking);

        log.info(
                "Booking Cancelled - ID: {}",
                bookingId);
    }
    @Override
    public List<BookingResponse> getBookingsByProperty(
            Long propertyId) {

        Property property =
                propertyRepository.findById(propertyId)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Property not found"));

        return bookingRepository
                .findByProperty(property)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

}