package com.uday.airbnbbookingsystem.service;

import com.uday.airbnbbookingsystem.dto.request.CreateReviewRequest;
import com.uday.airbnbbookingsystem.dto.response.ReviewResponse;

import java.util.List;

public interface ReviewService {

    ReviewResponse createReview(
            CreateReviewRequest request);

    List<ReviewResponse> getReviewsByProperty(
            Long propertyId);
}