package com.zensar.Movie.servise;

import com.zensar.Movie.entity.Movie;

import java.util.List;

public interface MovieService {
    Movie addMovie(Movie movie);
    Movie getMovieById(Long id);
    List<Movie> getAllMovies();
}
