package com.uday.airbnbbookingsystem.service.impl;

import com.uday.airbnbbookingsystem.dto.request.CreatePropertyRequest;
import com.uday.airbnbbookingsystem.dto.response.PropertyResponse;
import com.uday.airbnbbookingsystem.dto.response.PropertyStatsResponse;
import com.uday.airbnbbookingsystem.entity.Property;
import com.uday.airbnbbookingsystem.entity.Review;
import com.uday.airbnbbookingsystem.entity.User;
import com.uday.airbnbbookingsystem.repository.BookingRepository;
import com.uday.airbnbbookingsystem.repository.PropertyRepository;
import com.uday.airbnbbookingsystem.repository.ReviewRepository;
import com.uday.airbnbbookingsystem.repository.UserRepository;
import com.uday.airbnbbookingsystem.service.PropertyService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class PropertyServiceImpl implements PropertyService {

    private final PropertyRepository propertyRepository;
    private final UserRepository userRepository;
    private final BookingRepository bookingRepository;
    private final ReviewRepository reviewRepository;

    @Override
    public PropertyResponse createProperty(
            CreatePropertyRequest request) {

        User host = userRepository.findById(request.getHostId())
                .orElseThrow(() ->
                        new RuntimeException("Host not found"));

        Property property = Property.builder()
                .title(request.getTitle())
                .description(request.getDescription())
                .location(request.getLocation())
                .pricePerNight(request.getPricePerNight())
                .host(host)
                .build();

        Property saved = propertyRepository.save(property);

        log.info("Property Created : {}", saved.getId());

        return mapToResponse(saved);
    }

    @Override
    public List<PropertyResponse> getAllProperties() {

        return propertyRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public PropertyResponse getPropertyById(Long id) {

        Property property = propertyRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Property not found"));

        return mapToResponse(property);
    }

    private PropertyResponse mapToResponse(
            Property property) {

        return PropertyResponse.builder()
                .id(property.getId())
                .title(property.getTitle())
                .description(property.getDescription())
                .location(property.getLocation())
                .pricePerNight(property.getPricePerNight())
                .hostId(property.getHost().getId())
                .build();
    }
    @Override
    public List<PropertyResponse> searchProperties(
            String location) {

        return propertyRepository
                .findByLocationContainingIgnoreCase(location)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }
    @Override
    public PropertyResponse updateProperty(
            Long id,
            CreatePropertyRequest request) {

        Property property =
                propertyRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Property not found"));

        property.setTitle(request.getTitle());
        property.setDescription(request.getDescription());
        property.setLocation(request.getLocation());
        property.setPricePerNight(
                request.getPricePerNight());

        Property updated =
                propertyRepository.save(property);

        log.info(
                "Property Updated - ID: {}",
                updated.getId());

        return mapToResponse(updated);
    }
    @Override
    public List<PropertyResponse>
    getPopularProperties() {

        return propertyRepository
                .findPopularProperties()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }
    @Override
    public PropertyStatsResponse

    getPropertyStatistics(
            Long propertyId) {

        Property property =
                propertyRepository.findById(propertyId)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Property not found"));

        long bookingCount =
                bookingRepository
                        .findByProperty(property)
                        .size();

        List<Review> reviews =
                reviewRepository
                        .findByProperty(property);

        long reviewCount = reviews.size();

        double averageRating =
                reviews.stream()
                        .mapToInt(Review::getRating)
                        .average()
                        .orElse(0.0);

        return PropertyStatsResponse.builder()
                .propertyId(propertyId)
                .totalBookings(bookingCount)
                .totalReviews(reviewCount)
                .averageRating(averageRating)
                .build();
    }

}