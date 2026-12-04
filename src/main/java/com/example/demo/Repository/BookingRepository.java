package com.example.demo.Repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.Model.BookingEntity;

public interface BookingRepository
        extends JpaRepository<BookingEntity, Integer> {

    List<BookingEntity> findByCustomerNameContainingIgnoreCase(
            String customerName);

    List<BookingEntity> findByBookingStatusIgnoreCase(
            String bookingStatus);

    List<BookingEntity> findByRoomNumber(String roomNumber);

    List<BookingEntity>
    findByRoomNumberAndBookingStatusNotIgnoreCaseAndCheckInDateLessThanAndCheckOutDateGreaterThan(
            String roomNumber,
            String bookingStatus,
            LocalDate checkOutDate,
            LocalDate checkInDate);
}