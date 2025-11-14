package com.zensar.booking.servise;

import com.zensar.booking.dto.BookingRequestDto;
import com.zensar.booking.dto.BookingResponseDto;
import java.util.List;

public interface BookingService {
    BookingResponseDto createBooking(BookingRequestDto dto);
    List<BookingResponseDto> getAllBookings();
}
