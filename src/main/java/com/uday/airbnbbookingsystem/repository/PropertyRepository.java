package com.uday.airbnbbookingsystem.repository;

import com.uday.airbnbbookingsystem.entity.Property;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface PropertyRepository
        extends JpaRepository<Property, Long> {

    List<Property> findByLocationContainingIgnoreCase(
            String location);

    @Query("""
SELECT p
FROM Property p
LEFT JOIN Booking b
ON b.property = p
GROUP BY p
ORDER BY COUNT(b) DESC
""")
    List<Property> findPopularProperties();
}