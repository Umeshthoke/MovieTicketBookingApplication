package com.zensar.booking.dto;

public class BookingRequestDto {
    private Long movieId;
    private String username;
    private String seatNumber;

    public BookingRequestDto() {
    }

    public BookingRequestDto(Long movieId, String username, String seatNumber) {
        this.movieId = movieId;
        this.username = username;
        this.seatNumber = seatNumber;
    }

    // Getters & Setters
    public Long getMovieId() { return movieId; }
    public void setMovieId(Long movieId) { this.movieId = movieId; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getSeatNumber() { return seatNumber; }
    public void setSeatNumber(String seatNumber) { this.seatNumber = seatNumber; }
}
