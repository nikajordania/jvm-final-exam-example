import task_1.DocumentaryMovie;
import task_2.CollectionsOperations;
import task_2.WatchList;
import task_3.MovieRatingDBManager;

public class Main {

    public static void main(String[] args) {
        task1();
        task2();
        task3();
    }

    public static void task1() {
        DocumentaryMovie doc = new DocumentaryMovie();
        doc.addMovie("Planet Earth", 2006, 9.5);
        doc.setSubject("Nature");
        doc.assignGenre("Documentary");
        doc.printMovieDetails();
        System.out.println("Educational: " + doc.isEducational());

        doc.addMovie("Some Movie", 2025, 7.0);
        doc.printMovieDetails();
        System.out.println("Recommended: " + doc.isRecommended());
    }

    public static void task2() {
        WatchList watchList = new WatchList();
        CollectionsOperations ops = new CollectionsOperations(watchList);

        ops.addMovieIntoList("Star Wars");
        ops.addMovieIntoList("Inception");
        ops.addMovieIntoList("The Matrix");
        ops.addMovieIntoList("Interstellar");

        System.out.println("Random movie: " + ops.getRandomMovieFromList());
        ops.saveObject(watchList);
    }

    public static void task3() {
        MovieRatingDBManager db = new MovieRatingDBManager();

        db.addRating("Star Wars", "user1", 9);
        db.addRating("Star Wars", "user2", 7);
        db.addRating("Star Wars", "user3", 8);
        db.addRating("Interstellar", "user4", 9);

        db.listRatings("Star Wars");
        System.out.println("Average rating: " + db.getAverageRating("Star Wars"));

        Integer id = db.addRating("Some Movie", "user4", 9);

        db.deleteRating(id);

    }
}
