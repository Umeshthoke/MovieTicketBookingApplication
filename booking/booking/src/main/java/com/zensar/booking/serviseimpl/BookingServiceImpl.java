package com.zensar.booking.serviseimpl;

import com.zensar.booking.dto.BookingRequestDto;
import com.zensar.booking.dto.BookingResponseDto;
import com.zensar.booking.dto.MovieResponse;
import com.zensar.booking.entity.Booking;

import com.zensar.booking.repo.BookingRepository;
import com.zensar.booking.servise.BookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class BookingServiceImpl implements BookingService {

    @Autowired
    private BookingRepository repo;

    @Autowired
    private RestTemplate restTemplate;

    @Override
    public BookingResponseDto createBooking(BookingRequestDto dto) {
        Booking booking = new Booking();
        booking.setMovieId(dto.getMovieId());
        booking.setUsername(dto.getUsername());
        booking.setSeatNumber(dto.getSeatNumber());
        booking.setBookingTime(LocalDateTime.now());

        Booking saved = repo.save(booking);

        // Call Movie Service to get movie details
        MovieResponse movie = restTemplate.getForObject(
                "http://localhost:8081/movies/" + dto.getMovieId(), MovieResponse.class);

        BookingResponseDto response = new BookingResponseDto();
        response.setId(saved.getId());
        response.setUsername(saved.getUsername());
        response.setSeatNumber(saved.getSeatNumber());
        response.setBookingTime(saved.getBookingTime());
        response.setMovieName(movie.getTitle());
        response.setMoviePrice(movie.getPrice());
        return response;
    }

    @Override
    public List<BookingResponseDto> getAllBookings() {
        return repo.findAll().stream()
                .map(b -> {
                    BookingResponseDto dto = new BookingResponseDto();
                    dto.setId(b.getId());
                    dto.setUsername(b.getUsername());
                    dto.setSeatNumber(b.getSeatNumber());
                    dto.setBookingTime(b.getBookingTime());
                    return dto;
                }).collect(Collectors.toList());
    }
}
