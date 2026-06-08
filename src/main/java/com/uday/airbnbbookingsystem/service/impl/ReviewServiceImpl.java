package com.uday.airbnbbookingsystem.service.impl;

import com.uday.airbnbbookingsystem.dto.request.CreateReviewRequest;
import com.uday.airbnbbookingsystem.dto.response.ReviewResponse;
import com.uday.airbnbbookingsystem.entity.Property;
import com.uday.airbnbbookingsystem.entity.Review;
import com.uday.airbnbbookingsystem.entity.User;
import com.uday.airbnbbookingsystem.repository.PropertyRepository;
import com.uday.airbnbbookingsystem.repository.ReviewRepository;
import com.uday.airbnbbookingsystem.repository.UserRepository;
import com.uday.airbnbbookingsystem.service.ReviewService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class ReviewServiceImpl implements ReviewService {

    private final ReviewRepository reviewRepository;
    private final PropertyRepository propertyRepository;
    private final UserRepository userRepository;

    @Override
    public ReviewResponse createReview(
            CreateReviewRequest request) {

        Property property = propertyRepository.findById(
                        request.getPropertyId())
                .orElseThrow(() ->
                        new RuntimeException("Property not found"));

        User guest = userRepository.findById(
                        request.getGuestId())
                .orElseThrow(() ->
                        new RuntimeException("Guest not found"));

        Review review = Review.builder()
                .property(property)
                .guest(guest)
                .rating(request.getRating())
                .comment(request.getComment())
                .createdAt(LocalDateTime.now())
                .build();

        Review saved = reviewRepository.save(review);

        log.info(
                "Review Created - ID: {}",
                saved.getId()
        );

        return mapToResponse(saved);
    }

    @Override
    public List<ReviewResponse> getReviewsByProperty(
            Long propertyId) {

        Property property = propertyRepository.findById(propertyId)
                .orElseThrow(() ->
                        new RuntimeException("Property not found"));

        return reviewRepository.findByProperty(property)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    private ReviewResponse mapToResponse(
            Review review) {

        return ReviewResponse.builder()
                .id(review.getId())
                .propertyId(review.getProperty().getId())
                .guestId(review.getGuest().getId())
                .rating(review.getRating())
                .comment(review.getComment())
                .build();
    }
}