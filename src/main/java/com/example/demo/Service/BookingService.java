
package com.example.demo.Service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.example.demo.DAO.BookingDAO;
import com.example.demo.Model.BookingEntity;

@Service
public class BookingService {

    private final BookingDAO dao;

    public BookingService(BookingDAO dao) {
        this.dao = dao;
    }

    private void validate(BookingEntity booking) {

        if (booking.getCustomerName() == null ||
                booking.getCustomerName().isBlank()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Customer name required");
        }

        if (booking.getPhoneNumber() == null ||
                booking.getPhoneNumber().isBlank()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Phone number required");
        }

        if (booking.getRoomNumber() == null ||
                booking.getRoomNumber().isBlank()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Room number required");
        }

        if (booking.getCheckInDate() == null ||
                booking.getCheckOutDate() == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Booking dates required");
        }

        if (!booking.getCheckOutDate().isAfter(booking.getCheckInDate())) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Check-out date must be after check-in date");
        }

        if (booking.getNumberOfGuests() <= 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Number of guests must be greater than zero");
        }
    }

    private void checkAvailability(BookingEntity booking) {

        if ("CANCELLED".equalsIgnoreCase(booking.getBookingStatus())) {
            return;
        }

        List<BookingEntity> existing =
                dao.findOverlappingBookings(
                        booking.getRoomNumber(),
                        booking.getCheckInDate(),
                        booking.getCheckOutDate());

        for (BookingEntity item : existing) {
            if (item.getId() != booking.getId()) {
                throw new ResponseStatusException(
                        HttpStatus.CONFLICT,
                        "Room already booked for these dates");
            }
        }
    }

    public BookingEntity addBooking(BookingEntity booking) {

        validate(booking);

        if (booking.getBookingStatus() == null ||
                booking.getBookingStatus().isBlank()) {
            booking.setBookingStatus("CONFIRMED");
        }

        checkAvailability(booking);

        return dao.save(booking);
    }

    public List<BookingEntity> getAllBookings() {
        return dao.findAll();
    }

    public BookingEntity getBookingById(int id) {

        return dao.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Booking not found"));
    }

    public BookingEntity updateBooking(
            int id, BookingEntity booking) {

        BookingEntity oldBooking = getBookingById(id);

        booking.setId(id);

        if (booking.getBookingStatus() == null ||
                booking.getBookingStatus().isBlank()) {
            booking.setBookingStatus(oldBooking.getBookingStatus());
        }

        validate(booking);
        checkAvailability(booking);

        return dao.save(booking);
    }

    public BookingEntity cancelBooking(int id) {

        BookingEntity booking = getBookingById(id);

        booking.setBookingStatus("CANCELLED");

        return dao.save(booking);
    }

    public String deleteBooking(int id) {

        BookingEntity booking = getBookingById(id);

        dao.delete(booking);

        return "Booking deleted successfully";
    }

    public List<BookingEntity> getByCustomer(String name) {
        return dao.findByCustomer(name);
    }

    public List<BookingEntity> getByStatus(String status) {
        return dao.findByStatus(status);
    }

    public List<BookingEntity> getByRoom(String roomNumber) {
        return dao.findByRoom(roomNumber);
    }
}
