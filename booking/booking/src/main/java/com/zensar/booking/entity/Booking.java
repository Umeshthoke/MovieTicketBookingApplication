package com.zensar.booking.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long movieId;
    private String username;
    private String seatNumber;

    @Column(columnDefinition = "DATETIME") // ✅ Fix for datetime(6) issue
    private LocalDateTime bookingTime;

    // Getters & Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getMovieId() {
        return movieId;
    }

    public void setMovieId(Long movieId) {
        this.movieId = movieId;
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

    public LocalDateTime getBookingTime() {   // ✅ Added getter
        return bookingTime;
    }

    public void setBookingTime(LocalDateTime bookingTime) {  // ✅ Added setter
        this.bookingTime = bookingTime;
    }
}
