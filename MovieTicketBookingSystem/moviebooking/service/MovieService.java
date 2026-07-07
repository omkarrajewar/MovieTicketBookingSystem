package moviebooking.service;

import moviebooking.exception.MovieNotFoundException;
import moviebooking.model.Movie;

import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;

/**
 * Handles all business logic related to movies.
 * Keeps movie data and operations separate from the main application class.
 */
public class MovieService {

    private List<Movie> movies;

    public MovieService() {
        this.movies = new ArrayList<>();
    }

    /**
     * Adds a new movie to the system.
     * Prevents duplicate movie IDs.
     *
     * @return true if the movie was added successfully, false if the ID already exists.
     */
    public boolean addMovie(Movie movie) {
        if (isMovieIdExists(movie.getMovieId())) {
            return false;
        }
        movies.add(movie);
        return true;
    }

    /**
     * Checks whether a movie with the given ID already exists.
     */
    public boolean isMovieIdExists(int movieId) {
        for (Movie movie : movies) {
            if (movie.getMovieId() == movieId) {
                return true;
            }
        }
        return false;
    }

    /**
     * Returns the full list of movies.
     */
    public List<Movie> getAllMovies() {
        return movies;
    }

    /**
     * Searches for a movie by its ID.
     * Throws MovieNotFoundException if no matching movie is found.
     */
    public Movie searchMovieById(int movieId) throws MovieNotFoundException {
        for (Movie movie : movies) {
            if (movie.getMovieId() == movieId) {
                return movie;
            }
        }
        throw new MovieNotFoundException("Movie with ID " + movieId + " not found!");
    }

    /**
     * Returns movies sorted by ticket price (ascending) using a PriorityQueue.
     * Optional feature demonstrating use of PriorityQueue.
     */
    public List<Movie> getMoviesSortedByPrice() {
        PriorityQueue<Movie> priorityQueue = new PriorityQueue<>(movies);
        List<Movie> sortedMovies = new ArrayList<>();
        while (!priorityQueue.isEmpty()) {
            sortedMovies.add(priorityQueue.poll());
        }
        return sortedMovies;
    }

    /**
     * Returns true if there is at least one movie registered in the system.
     */
    public boolean hasMovies() {
        return !movies.isEmpty();
    }
}
