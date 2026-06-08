package com.uday.airbnbbookingsystem.dto.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ReviewResponse {

    private Long id;
    private Long propertyId;
    private Long guestId;
    private Integer rating;
    private String comment;
}