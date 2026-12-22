import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Movie[] movies = new Movie[3];


        while (true) {
            System.out.println("Please choose one of the following options: \n" +
                    "0.Press 0 to exit \n" +
                    "1.Input movies \n" +
                    "2.Display movies and ratings \n");
            int option = sc.nextInt();
            sc.nextLine();


            if (option == 0) {
                System.out.println("You are exiting program");
                return;
            } else if (option == 1) {
                addMovies(sc, movies);
            } else if (option == 2) {
                displayMoviesAndRatings(movies);
            } else {
                System.out.println("Invalid option.Please try again");
            }
        }
    }

    public static void addMovies(Scanner sc, Movie[] movies) {
        for (int i = 0; i < movies.length; i++) {
            System.out.println("Please input movie name:");
            String name = sc.nextLine();

            System.out.println("Please input movie rating:");
            double rating = sc.nextDouble();
            sc.nextLine();

            Movie movie = new Movie(name, rating);

            movies[i] = movie;
        }
    }

    public static void displayMoviesAndRatings(Movie[] movies) {
        System.out.println("All movies and their ratings:");
        for (int i = 0; i < movies.length; i++) {
            System.out.println(movies[i]);
        }
    }
}
