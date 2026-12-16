package ComplexTasks.Task4;

import java.util.*;

public class Main {
    public static void main(String[]args){
        Movie movie = new Movie("Dune 3",2026);
        Movie movie1 = new Movie("Dune 2",2024);
        Rating<Double> rating = new Rating<>(9.0);
       Rating<Double> rating1 = new Rating<>(9.3);
       Rating<Double> rating2 = new Rating<>(9.6);
       Rating<Double> rating3 = new Rating<>(5.6);
        MovieService<Double> movieService = new MovieService<>();
        movieService.addRating(movie,rating);
        movieService.addRating(movie,rating3);
        movieService.addRating(movie1, rating1);
        movieService.addRating(movie1, rating2);
        var a = movieService.averageRating(movie);
        var b = movieService.averageRating(movie1);
        var c = movieService.sortMovies();
        System.out.println(a);
        System.out.println(b);
        System.out.println(c.getFirst().getName() + ", " + c.getLast().getName());
    }
}
