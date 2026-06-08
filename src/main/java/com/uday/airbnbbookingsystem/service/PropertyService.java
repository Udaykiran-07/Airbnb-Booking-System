package com.uday.airbnbbookingsystem.service;

import com.uday.airbnbbookingsystem.dto.request.CreatePropertyRequest;
import com.uday.airbnbbookingsystem.dto.response.PropertyResponse;
import com.uday.airbnbbookingsystem.dto.response.PropertyStatsResponse;

import java.util.List;

public interface PropertyService {

    PropertyResponse createProperty(
            CreatePropertyRequest request);

    List<PropertyResponse> getAllProperties();

    PropertyResponse getPropertyById(Long id);

    List<PropertyResponse> searchProperties(
            String location);

    PropertyResponse updateProperty(
            Long id,
            CreatePropertyRequest request);

    List<PropertyResponse> getPopularProperties();

    PropertyStatsResponse
    getPropertyStatistics(Long propertyId);
}