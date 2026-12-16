package ComplexTasks.Task4;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

public class MovieServiceTest {
    MovieService<Double> service;
    Movie movie;
    Rating<Double> rating;
    @BeforeEach
    void setup(){
        service = new MovieService<>();
        movie = new Movie("Dune 13",2026);
        rating = new Rating<>(9.0);
    }
    @Test
    void testAddNullRating(){
        InvalidRatingException ex = assertThrows(InvalidRatingException.class,() ->service.addRating(movie,null));
        assertTrue(ex.getMessage().contains("null"));
    }
    @Test
    void testAddNullRatingValue(){
        Rating<Double> nullRating = new Rating<>(null);
        InvalidRatingException ex = assertThrows(InvalidRatingException.class,() -> service.addRating(movie,nullRating));
        assertTrue(ex.getMessage().contains("null"));
    }
    @Test
    void testAddNullMovie(){
        InvalidRatingException ex = assertThrows(InvalidRatingException.class,() -> service.addRating(null,rating));
        assertTrue(ex.getMessage().contains("null"));
    }
    @Test
    void testAddNullMovieName(){
        Movie nullMovie = new Movie(null,2000);
        InvalidRatingException ex = assertThrows(InvalidRatingException.class,()->service.addRating(nullMovie,rating));
        assertTrue(ex.getMessage().contains("null"));

    }
    @Test
    void testAddUnderRangeRatingValue(){
        Rating<Double> underRating = new Rating<>(0.9);
        InvalidRatingException ex = assertThrows(InvalidRatingException.class,() -> service.addRating(movie,underRating));
        assertTrue(ex.getMessage().contains("1 to 10"));
    }
    @Test
    void testAddAboveRangeRatingValue(){
        Rating<Double> aboveRating = new Rating<>(10.1);
        InvalidRatingException ex = assertThrows(InvalidRatingException.class,() -> service.addRating(movie,aboveRating));
        assertTrue(ex.getMessage().contains("1 to 10"));
    }
    @Test
    void testAddValidRating(){
        service.addRating(movie,rating);
        assertEquals(9.0,service.averageRating(movie));
    }
    @Test
    void testAverageRatingForParticularMovie(){
        Movie movie1 = new Movie("Dune",2000);
        Movie movie2 = new Movie("Dune 2",2005);
        Movie movie3 = new Movie("Dune 3",2005);
        Rating<Double> rat1 = new Rating<>(5.0);
        Rating<Double> rat2 = new Rating<>(6.5);
        Rating<Double> rat3 = new Rating<>(7.3);
        service.addRating(movie1,rat1);
        service.addRating(movie1,rat2);
        service.addRating(movie1,rat3);

        service.addRating(movie2,rat1);
        service.addRating(movie2,rat2);

        service.addRating(movie3,rat2);
        service.addRating(movie3,rat3);
        assertEquals(18.8 / 3,service.averageRating(movie1),1e-9);
    }
    @Test
    void testAverageRatingForUnknownMovie(){
        assertEquals(0.0,service.averageRating(new Movie("Unknown",2005)));
    }
    @Test
    void testDoubleRatingValidSorting(){
        Movie movie1 = new Movie("Dune",2000);
        Movie movie2 = new Movie("Dune 2",2005);
        Movie movie3 = new Movie("Dune 3",2005);
        Rating<Double> rat1 = new Rating<>(5.0);
        Rating<Double> rat2 = new Rating<>(6.5);
        Rating<Double> rat3 = new Rating<>(7.3);
        service.addRating(movie1,rat1);
        service.addRating(movie1,rat2);
        service.addRating(movie1,rat3);

        service.addRating(movie2,rat1);
        service.addRating(movie2,rat2);

        service.addRating(movie3,rat2);
        service.addRating(movie3,rat3);
        List<Movie> expected = List.of(movie3,movie1,movie2);
        assertEquals(expected,service.sortMovies());
    }
    @Test
    void testEmptyServiceSorting(){
        List<Movie> expected = List.of();
        assertEquals(expected,service.sortMovies());
    }
    @Test
    void testIntegerRatingValidSorting(){
        MovieService<Integer> intService = new MovieService<>();
        Movie movie1 = new Movie("Dune",2000);
        Movie movie2 = new Movie("Dune 2",2005);
        Movie movie3 = new Movie("Dune 3",2005);
        Rating<Integer> rat1 = new Rating<>(5);
        Rating<Integer> rat2 = new Rating<>(6);
        Rating<Integer> rat3 = new Rating<>(7);
        intService.addRating(movie1,rat1);
        intService.addRating(movie1,rat2);
        intService.addRating(movie1,rat3);

        intService.addRating(movie2,rat1);
        intService.addRating(movie2,rat2);

        intService.addRating(movie3,rat2);
        intService.addRating(movie3,rat3);
        List<Movie> expected = List.of(movie3,movie1,movie2);
        assertEquals(expected,intService.sortMovies());
    }
    @Test
    void testAddBoundaryRatings(){
        service.addRating(movie, new Rating<>(1.0));
        service.addRating(movie, new Rating<>(10.0));
        assertEquals(5.5, service.averageRating(movie), 1e-9);
    }



}
