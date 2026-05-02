package com.klef.fsd.exam.service;

import com.klef.fsd.exam.model.Booking;
import com.klef.fsd.exam.repository.BookingRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

@Service
public class BookingService {

    private final BookingRepository bookingRepository;

    public BookingService(BookingRepository bookingRepository) {
        this.bookingRepository = bookingRepository;
    }

    public Booking addBooking(Booking booking) {
        if (!StringUtils.hasText(booking.getBookingId())) {
            throw new IllegalArgumentException("Booking ID must be provided manually and cannot be null.");
        }
        return bookingRepository.save(booking);
    }

    public String deleteBooking(String bookingId) {
        if (!bookingRepository.existsById(bookingId)) {
            return "Booking with ID " + bookingId + " not found.";
        }

        bookingRepository.deleteById(bookingId);
        return "Booking with ID " + bookingId + " deleted successfully.";
    }

    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }
}

