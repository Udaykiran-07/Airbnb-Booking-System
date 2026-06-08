package com.uday.airbnbbookingsystem.repository;

import com.uday.airbnbbookingsystem.entity.Property;
import com.uday.airbnbbookingsystem.entity.PropertyAvailability;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PropertyAvailabilityRepository
        extends JpaRepository<PropertyAvailability, Long> {

    List<PropertyAvailability>
    findByProperty(Property property);
}