import java.util.Scanner;

public class Movie {
    private String movieName;
    private double movieRating;

    public Movie(String movieName,double movieRating){
        this.movieName = movieName;
        this.movieRating = movieRating;
    }

    public String getMovieName() {
        return movieName;
    }

    public void setMovieName(String movieName) {
        this.movieName = movieName;
    }

    public double getMovieRating() {
        return movieRating;
    }

    public void setMovieRating(double movieRating) {
        this.movieRating = movieRating;
    }

    @Override
    public String toString() {
        return  "Movie name: " + movieName + ", Movie rating: " + movieRating;
    }
}

/*Step 1:
Objective:
Create a class named Movie.
Requirements:
● Create a class named Movie
● It should have two fields:
○ String name - holds the name of the movie
○ double rating - holds the rating of the movie
● It should have getters and setters for all its fields
● It should have a constructor that initializes all its fields*/