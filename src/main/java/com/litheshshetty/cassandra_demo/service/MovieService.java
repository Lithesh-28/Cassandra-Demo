package com.litheshshetty.cassandra_demo.service;

import com.litheshshetty.cassandra_demo.entity.Movie;
import com.litheshshetty.cassandra_demo.repository.MovieRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class MovieService {
    private final MovieRepository repository;

    public MovieService(MovieRepository repository) {
        this.repository = repository;
    }

    public Movie addMovie(Movie movie) {
        if (movie.getId() == null) {
            movie.setId(UUID.randomUUID()); // 👈 auto-generate ID
        }
        return repository.save(movie);
    }

    public List<Movie> getAllMovies() {
        return repository.findAll();
    }

    public Optional<Movie> getMovieById(UUID id) {
        return repository.findById(id);
    }

    public Movie updateMovie(UUID id, Movie movieDetails) {
        return repository.findById(id)
                .map(movie -> {
                    movie.setTitle(movieDetails.getTitle());
                    movie.setDirector(movieDetails.getDirector());
                    movie.setReleaseYear(movieDetails.getReleaseYear());
                    movie.setRating(movieDetails.getRating());
                    return repository.save(movie);
                }).orElseThrow(() -> new RuntimeException("Movie not found with id " + id));
    }

    public void deleteMovie(UUID id) {
        repository.deleteById(id);
    }
}
