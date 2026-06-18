package com.jeevan;

import java.util.ArrayList;
import java.util.List;

public class MovieService {

    private List<Movie> movies = new ArrayList<>();

    public void addMovie(Movie movie) {
        movies.add(movie);
    }

    public List<Movie> getAllMovies() {
        return movies;
    }

    public Movie searchMovie(String title) {

        for (Movie movie : movies) {

            if (movie.getTitle().equalsIgnoreCase(title)) {
                return movie;
            }
        }

        return null;
    }

    public boolean deleteMovie(int id) {

        for (Movie movie : movies) {

            if (movie.getId() == id) {
                movies.remove(movie);
                return true;
            }
        }

        return false;
    }
}