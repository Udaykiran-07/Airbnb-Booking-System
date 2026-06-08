package com.uday.airbnbbookingsystem.dto.response;

import com.uday.airbnbbookingsystem.enums.BookingStatus;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class BookingResponse {

    private Long id;
    private Long propertyId;
    private Long guestId;
    private Double totalPrice;
    private BookingStatus status;
}