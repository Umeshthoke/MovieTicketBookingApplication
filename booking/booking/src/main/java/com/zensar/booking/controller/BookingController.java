package com.zensar.booking.controller;

import com.zensar.booking.dto.BookingRequestDto;
import com.zensar.booking.dto.BookingResponseDto;

import com.zensar.booking.servise.BookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/bookings")
public class BookingController {

    @Autowired
    private BookingService service;

    @PostMapping
    public BookingResponseDto createBooking(@RequestBody BookingRequestDto dto) {
        return service.createBooking(dto);
    }

    @GetMapping
    public List<BookingResponseDto> getAllBookings() {
        return service.getAllBookings();
    }
}
