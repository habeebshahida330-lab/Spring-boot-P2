
package com.example.demo.DAO;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.example.demo.Model.BookingEntity;
import com.example.demo.Repository.BookingRepository;

@Repository
public class BookingDAO {

    private final BookingRepository repository;

    public BookingDAO(BookingRepository repository) {
        this.repository = repository;
    }

    public BookingEntity save(BookingEntity booking) {
        return repository.save(booking);
    }

    public List<BookingEntity> findAll() {
        return repository.findAll();
    }

    public Optional<BookingEntity> findById(int id) {
        return repository.findById(id);
    }

    public void delete(BookingEntity booking) {
        repository.delete(booking);
    }

    public List<BookingEntity> findByCustomer(String name) {
        return repository.findByCustomerNameContainingIgnoreCase(name);
    }

    public List<BookingEntity> findByStatus(String status) {
        return repository.findByBookingStatusIgnoreCase(status);
    }

    public List<BookingEntity> findByRoom(String roomNumber) {
        return repository.findByRoomNumber(roomNumber);
    }

    public List<BookingEntity> findOverlappingBookings(
            String roomNumber,
            LocalDate checkIn,
            LocalDate checkOut) {

        return repository.findOverlappingBookings(
                roomNumber, checkIn, checkOut);
    }
}
