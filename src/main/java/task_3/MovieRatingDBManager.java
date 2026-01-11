package task_3;

import java.sql.*;

public class MovieRatingDBManager implements MovieRatingService {

    private static final String URL = "jdbc:h2:./movie_ratings_db";

    public MovieRatingDBManager() {
        try (Connection conn = DriverManager.getConnection(URL);
             Statement stmt = conn.createStatement()) {

            stmt.execute("""
                        CREATE TABLE IF NOT EXISTS movie_ratings (
                          id INT AUTO_INCREMENT PRIMARY KEY,
                          movie_title VARCHAR(255) NOT NULL,
                          username VARCHAR(255),
                          rating INT
                        )
                    """);

            System.out.println("movie_ratings table created successfully");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public Integer addRating(String title, String username, int rating) {
        System.out.println("Adding rating: " + title + " | " + username + " | " + rating);
        // define the SQL insert script
        String sql = "INSERT INTO movie_ratings(movie_title, username, rating) VALUES (?, ?, ?)";

        // create connection and prepared statement
        try (Connection conn = DriverManager.getConnection(URL);
             // specify PreparedStatement to return auto generated key after insert
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            // set parameters
            ps.setString(1, title);
            ps.setString(2, username);
            ps.setInt(3, rating);

            // execute insert
            ps.executeUpdate();

            // retrieve and return the generated key (id)
            Integer id = null;
            if (ps.getGeneratedKeys().next()) {
                id = ps.getGeneratedKeys().getInt("id");
            }
            // return the generated id
            return id;

        } catch (SQLException e) {
            throw new RuntimeException("Failed to add rating", e);
        }
    }


    @Override
    public void deleteRating(int id) {
        try (Connection conn = DriverManager.getConnection(URL);
             PreparedStatement ps = conn.prepareStatement("DELETE FROM movie_ratings WHERE id = ?")) {

            ps.setInt(1, id);
            System.out.println("Deleting rating with id: " + id);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void listRatings(String title) {
        try (Connection conn = DriverManager.getConnection(URL);
             PreparedStatement ps = conn.prepareStatement("SELECT * FROM movie_ratings WHERE movie_title = ?")) {

            ps.setString(1, title);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                // print data from raw ResultSet
                System.out.println(rs.getInt("id") + " | " + rs.getString("movie_title") + " | " + rs.getString("username") + " | " + rs.getInt("rating"));
                // or create MovieRating wrapper class with toString() method
//                MovieRating movieRating = new MovieRating(rs.getInt("id"),
//                        rs.getString("movie_title"),
//                        rs.getString("username"),
//                        rs.getInt("rating"));
//                System.out.println(movieRating);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public double getAverageRating(String title) {
        String sql = "SELECT AVG(rating) FROM movie_ratings WHERE movie_title = ?";
        try (Connection conn = DriverManager.getConnection(URL);
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, title);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getDouble(1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        // if no ratings found, method return 0
        return 0;
    }
}
