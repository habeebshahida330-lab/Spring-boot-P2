
package com.example.demo.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.example.demo.Model.BookingEntity;
import com.example.demo.Service.BookingService;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {

    private final BookingService service;

    public BookingController(BookingService service) {
        this.service = service;
    }

    @PostMapping
    public BookingEntity addBooking(
            @RequestBody BookingEntity booking) {
        return service.addBooking(booking);
    }

    @GetMapping
    public List<BookingEntity> getAllBookings() {
        return service.getAllBookings();
    }

    @GetMapping("/{id}")
    public BookingEntity getBookingById(
            @PathVariable int id) {
        return service.getBookingById(id);
    }

    @PutMapping("/{id}")
    public BookingEntity updateBooking(
            @PathVariable int id,
            @RequestBody BookingEntity booking) {
        return service.updateBooking(id, booking);
    }

    @PutMapping("/{id}/cancel")
    public BookingEntity cancelBooking(
            @PathVariable int id) {
        return service.cancelBooking(id);
    }

    @DeleteMapping("/{id}")
    public String deleteBooking(
            @PathVariable int id) {
        return service.deleteBooking(id);
    }

    @GetMapping("/customer/{name}")
    public List<BookingEntity> getByCustomer(
            @PathVariable String name) {
        return service.getByCustomer(name);
    }

    @GetMapping("/status/{status}")
    public List<BookingEntity> getByStatus(
            @PathVariable String status) {
        return service.getByStatus(status);
    }

    @GetMapping("/room/{roomNumber}")
    public List<BookingEntity> getByRoom(
            @PathVariable String roomNumber) {
        return service.getByRoom(roomNumber);
    }
}
