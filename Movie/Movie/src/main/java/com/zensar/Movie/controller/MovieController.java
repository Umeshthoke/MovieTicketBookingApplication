package com.zensar.Movie.controller;

import com.zensar.Movie.entity.Movie;
import com.zensar.Movie.servise.MovieService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/movies")
public class MovieController {

    @Autowired
    private MovieService service;

    @PostMapping
    public Movie addMovie(@RequestBody Movie movie) {
        return service.addMovie(movie);
    }

    @GetMapping("/{id}")
    public Movie getMovieById(@PathVariable Long id) {
        return service.getMovieById(id);
    }

    @GetMapping
    public List<Movie> getAllMovies() {
        return service.getAllMovies();
    }
}
