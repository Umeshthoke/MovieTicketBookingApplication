package com.zensar.Movie.serviseimpl;

import com.zensar.Movie.entity.Movie;
import com.zensar.Movie.repo.MovieRepository;
import com.zensar.Movie.servise.MovieService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MovieServiceImpl implements MovieService {

    @Autowired
    private MovieRepository repo;

    @Override
    public Movie addMovie(Movie movie) {
        return repo.save(movie);
    }

    @Override
    public Movie getMovieById(Long id) {
        return repo.findById(id).orElse(null);
    }

    @Override
    public List<Movie> getAllMovies() {
        return repo.findAll();
    }
}
