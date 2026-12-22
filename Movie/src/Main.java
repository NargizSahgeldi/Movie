import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Movie [] movies = new Movie[3];


        while (true){
            System.out.println("Please choose one of the following options:" +
                    "0.Press 0 to exit \n" +
                    "1.Input movies \n" +
                    "2.Display movies and ratings \n");
            int option = sc.nextInt();
            sc.nextLine();


            if(option == 0){
                System.out.println("You are exiting programm");
                return;
            } else if (option == 1) {
                addMovies(sc,movies);
            } else if (option == 2) {
                displayMoviesAndRatings();
            }else {
                System.out.println("Invalid option.Please try again");
            }
        }
    }

    public static void addMovies(Scanner sc, Movie [] movies){
        for (int i = 0; i< movies.length;i++){
            System.out.println("Please input movie name:");
            String name = sc.nextLine();

            System.out.println("Please input movie rating:");
            double rating = sc.nextDouble();
            sc.nextLine();

            Movie movie = new Movie(name,rating);

            movies[i] = movie;
        }
    }
}
