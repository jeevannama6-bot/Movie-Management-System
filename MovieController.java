package com.jeevan;

public class MovieController {

    public static void main(String[] args) {

        MovieService service = new MovieService();

        service.addMovie(new Movie(1, "Bahubali"));
        service.addMovie(new Movie(2, "RRR"));
        service.addMovie(new Movie(3, "Pushpa"));

        service.deleteMovie(2);

        System.out.println("Movie List After Delete:");

        for (Movie movie : service.getAllMovies()) {
            System.out.println(movie.getId() + " - " + movie.getTitle());
        }
    }
}