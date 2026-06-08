package com.uday.airbnbbookingsystem.repository;

import com.uday.airbnbbookingsystem.entity.Property;
import com.uday.airbnbbookingsystem.entity.Review;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ReviewRepository
        extends JpaRepository<Review, Long> {

    List<Review> findByProperty(Property property);
}