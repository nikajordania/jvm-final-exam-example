package task_1;

import java.util.Random;

public abstract class Movie implements IMovie {

    private String title;
    private int year;
    private double rating;
    private String genre;

    @Override
    public void addMovie(String title, int year, double rating) {
        this.title = title;
        this.year = year;
        this.rating = rating;
        assignGenre();
    }

    @Override
    public void printMovieDetails() {
        System.out.println("Title: " + title);
        System.out.println("Year: " + year);
        System.out.println("Rating: " + rating);
        System.out.println("Genre: " + genre);
        System.out.println("Code: " + generateMovieCode());
    }

    @Override
    public boolean isRecommended() {
        return rating >= 8.0;
    }

    public void assignGenre() {
        String[] genres = {"Action", "Drama", "Comedy", "Sci-Fi", "Documentary"};
        int randomId = new Random().nextInt(genres.length);
        genre = genres[randomId];
    }

    public void assignGenre(String genre) {
        this.genre = genre;
    }

    public String generateMovieCode() {
        return title + "_" + year;
    }
}
