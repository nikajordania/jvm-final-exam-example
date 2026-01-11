package task_3;

public interface MovieRatingService {
    Integer addRating(String title, String username, int rating);

    void deleteRating(int id);

    void listRatings(String title);
}
