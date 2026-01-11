package task_1;

public interface IMovie {
    void addMovie(String title, int year, double rating);

    void printMovieDetails();

    boolean isRecommended();
}
