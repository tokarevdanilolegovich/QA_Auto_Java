package ComplexTasks.Task4;

import java.util.*;

public class MovieService<T extends Number> {
    private Map<Movie,List<Rating<T>>> ratingsMap = new HashMap<>();

    public synchronized void addRating(Movie movie,Rating<T> rating)throws InvalidRatingException{
        if(rating == null || rating.getValue()==null || movie==null || movie.getName()==null){
            throw new InvalidRatingException("Rating or movie can't be null");
        }
        if(rating.getValue().doubleValue() < 1 || rating.getValue().doubleValue() > 10){
            throw new InvalidRatingException("Rating can be in range from 1 to 10");
        }
        ratingsMap.computeIfAbsent(movie,m ->new ArrayList<>()).add(rating);
    }
    public synchronized double averageRating(Movie  movie){
        return ratingsMap.getOrDefault(movie,List.of()).stream()
                .mapToDouble(r ->r.getValue().doubleValue())
                .average()
                .orElse(0.0);
    }
    public synchronized List<Movie> sortMovies() {
        return ratingsMap.keySet().stream()
                .sorted(Comparator.comparingDouble((Movie movie) -> averageRating(movie)).reversed())
                .toList();
    }

}
