package com.teasole.backend.controller;

import com.teasole.backend.model.Booking;
import com.teasole.backend.repository.BookingRepository;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {

    private final BookingRepository repository;

    public BookingController(BookingRepository repository) {
        this.repository = repository;
    }

    // Get all bookings
    @GetMapping
    public List<Booking> getBookings() {
        return repository.findAll();
    }

    // Get booking by ID
    @GetMapping("/{id}")
    public Booking getBooking(@PathVariable Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Booking not found"));
    }

    // Create booking
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Booking createBooking(@RequestBody Booking booking) {

        booking.setId(null);

        if (booking.getName() == null ||
            booking.getName().isBlank()) {
            throw new IllegalArgumentException("Name is required");
        }

        if (booking.getDestination() == null ||
            booking.getDestination().isBlank()) {
            throw new IllegalArgumentException("Destination is required");
        }

        if (booking.getTravelers() == null ||
            booking.getTravelers() < 1) {
            throw new IllegalArgumentException(
                    "At least one traveler is required");
        }

        return repository.save(booking);
    }

    // Delete booking
    @DeleteMapping("/{id}")
    public void deleteBooking(@PathVariable Long id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Booking not found");
        }

        repository.deleteById(id);
    }
}