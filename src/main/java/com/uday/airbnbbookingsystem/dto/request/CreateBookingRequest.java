package com.uday.airbnbbookingsystem.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;

@Data
public class CreateBookingRequest {

    @NotNull
    private Long propertyId;

    @NotNull
    private Long guestId;

    @NotNull
    private LocalDate startDate;

    @NotNull
    private LocalDate endDate;
}