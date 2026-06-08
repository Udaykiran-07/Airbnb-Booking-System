package com.uday.airbnbbookingsystem.dto.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class PropertyStatsResponse {

    private Long propertyId;

    private Long totalBookings;

    private Long totalReviews;

    private Double averageRating;
}