package com.uday.airbnbbookingsystem.dto.request;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CreateReviewRequest {

    @NotNull
    private Long propertyId;

    @NotNull
    private Long guestId;

    @Min(1)
    @Max(5)
    private Integer rating;

    private String comment;
}