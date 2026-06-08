package com.uday.airbnbbookingsystem.repository;

import com.uday.airbnbbookingsystem.entity.Booking;
import com.uday.airbnbbookingsystem.entity.Property;
import com.uday.airbnbbookingsystem.entity.User;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;

import java.time.LocalDate;
import java.util.List;

public interface BookingRepository
        extends JpaRepository<Booking, Long> {

    List<Booking> findByGuest(User guest);

    List<Booking> findByProperty(Property property);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    List<Booking>
    findByPropertyAndStartDateLessThanEqualAndEndDateGreaterThanEqual(
            Property property,
            LocalDate endDate,
            LocalDate startDate
    );


}