package com.uday.airbnbbookingsystem.controller;

import com.uday.airbnbbookingsystem.dto.request.CreateReviewRequest;
import com.uday.airbnbbookingsystem.dto.response.ReviewResponse;
import com.uday.airbnbbookingsystem.service.ReviewService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/reviews")
@RequiredArgsConstructor
public class ReviewController {

    private final ReviewService reviewService;

    @PostMapping
    public ResponseEntity<ReviewResponse> createReview(
            @Valid @RequestBody CreateReviewRequest request) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(reviewService.createReview(request));
    }

    @GetMapping("/property/{propertyId}")
    public ResponseEntity<List<ReviewResponse>> getReviewsByProperty(
            @PathVariable Long propertyId) {

        return ResponseEntity.ok(
                reviewService.getReviewsByProperty(propertyId)
        );
    }
}