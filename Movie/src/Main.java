import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Movie[] movies = new Movie[3];

        while (true) {
            System.out.println("Please choose one of the following options: \n" +
                    "0.Press 0 to exit \n" +
                    "1.Input movies \n" +
                    "2.Display movies and ratings \n" +
                    "3.Press 3 to input more movies \n" +
                    "4.Press 4 to find statistics \n" +
                    "5.Press 5 to search for a movie");

            int option = sc.nextInt();
            sc.nextLine();

            if (option == 0) {
                System.out.println("Exiting program");
                return;
            } else if (option == 1) {
                addMovies(sc, movies);
            } else if (option == 2) {
                displayMoviesAndRatings(movies);
            } else if (option == 3) {
                movies = additionalMovies(sc, movies);
            } else if (option == 4) {
                averageRating(movies);
                findMaxRating(movies);
                findMinRating(movies);
            } else {
                System.out.println("Invalid option.Please try again");
            }
        }
    }

    public static void addMovies(Scanner sc, Movie[] movies) {
        for (int i = 0; i < movies.length; i++) {
            movies[i] = movieInfo(sc);
        }
    }

    public static void displayMoviesAndRatings(Movie[] movies) {
        System.out.println("All movies and their ratings:");
        for (int i = 0; i < movies.length; i++) {
            System.out.println(movies[i]);
        }
    }

    public static Movie[] additionalMovies(Scanner sc, Movie[] movies) {
        System.out.println("How many movies would you like to add?:");
        int movieCount = sc.nextInt();
        sc.nextLine();

        Movie[] newMovies = new Movie[movies.length + movieCount];

        for (int i = 0; i < movies.length; i++) {
            newMovies[i] = movies[i];
        }

        for (int i = movies.length; i < newMovies.length; i++) {
            newMovies[i] = movieInfo(sc);
        }
        return newMovies;
    }

    public static Movie movieInfo(Scanner sc) {
        System.out.println("Please input movie name:");
        String name = sc.nextLine();

        System.out.println("Please input movie rating:");
        double rating = sc.nextDouble();
        sc.nextLine();

        Movie movie = new Movie(name, rating);
        return movie;
    }

    public static void averageRating(Movie[] movies) {
        double total = 0.0;
        int count = 0;

        for (int i = 0; i < movies.length; i++) {
            if (movies[i] != null) {
                count++;
                total += movies[i].getMovieRating();
            }
        }

        if (count == 0) {
            System.out.println("No available movies");
            return;
        }
        double ave = total / count;
        System.out.println("Average rating of movies is: " + ave);
    }

    public static void findMaxRating(Movie[] movies) {

        Movie max = null;
        for (int i = 0; i < movies.length; i++) {
            if (movies[i] != null) {
                if (max == null || movies[i].getMovieRating() > max.getMovieRating()) {
                    max = movies[i];
                }
            }
        }
        if (max == null) {
            System.out.println("No available movies");
            return;
        }
        System.out.println("Movie with maximum rating is: " + max.getMovieName());
    }

    public static void findMinRating(Movie[] movies) {
        Movie min = null;

        for (int i = 0; i < movies.length; i++) {
            if (movies[i] != null) {
                if (min == null || movies[i].getMovieRating() < min.getMovieRating()) {
                    min = movies[i];
                }
            }
        }

        if (min == null) {
            System.out.println("No movies available");
            return;
        }
        System.out.println("Movie with minimum rating is: " + min.getMovieName());
    }

    public static void searchMovie(Movie[] movies, Scanner sc) {
        System.out.println("Please input movie name:");
        String inputtedMovieName = sc.nextLine();

        boolean found = false;

        for (int i = 0; i < movies.length; i++) {
            if (movies[i] != null){
                if (movies[i].getMovieName().equals(inputtedMovieName)) {
                    System.out.println("Movie's rating:");
                    found = true;
                    System.out.println(movies[i].getMovieRating());
                }
            }
        }
        if (!found) {
            System.out.println("Movie not found");
        }
    }
}

/*Features to Implement:
1. Calculate and display the average rating of the movies.
2. Find the movie with the maximum rating and display its name.
3. Find the movie with the minimum rating and display its name.*/