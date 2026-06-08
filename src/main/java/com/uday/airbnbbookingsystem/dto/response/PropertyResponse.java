package com.uday.airbnbbookingsystem.dto.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class PropertyResponse {

    private Long id;
    private String title;
    private String description;
    private String location;
    private Double pricePerNight;
    private Long hostId;
}