package com.zensar.booking.dto;

import java.time.LocalDateTime;

public class BookingResponseDto {
    private Long id;
    private String username;
    private String seatNumber;
    private String movieName;
    private double moviePrice;
    private LocalDateTime bookingTime; // ✅ Add this field

    // Getters and Setters
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }
    public void setUsername(String username) {
        this.username = username;
    }

    public String getSeatNumber() {
        return seatNumber;
    }
    public void setSeatNumber(String seatNumber) {
        this.seatNumber = seatNumber;
    }

    public String getMovieName() {
        return movieName;
    }
    public void setMovieName(String movieName) {
        this.movieName = movieName;
    }

    public double getMoviePrice() {
        return moviePrice;
    }
    public void setMoviePrice(double moviePrice) {
        this.moviePrice = moviePrice;
    }

    public LocalDateTime getBookingTime() {  // ✅ Added getter
        return bookingTime;
    }
    public void setBookingTime(LocalDateTime bookingTime) {  // ✅ Added setter
        this.bookingTime = bookingTime;
    }
}
