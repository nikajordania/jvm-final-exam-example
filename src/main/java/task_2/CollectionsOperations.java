package task_2;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.util.Random;
import java.util.logging.FileHandler;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.logging.SimpleFormatter;

public class CollectionsOperations {

    private WatchList watchList;

    // Logger setup if necessary
    private final Logger logger = Logger.getLogger("task2logger");

    public CollectionsOperations(WatchList watchList) {
        this.watchList = watchList;

        // Setting up the logger if necessary
        try {
            FileHandler fileHandler = new FileHandler("collections_operations.txt", true);
            fileHandler.setFormatter(new SimpleFormatter());
            logger.addHandler(fileHandler);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void addMovieIntoList(String title) {
        try {
            logger.info("Adding movie: " + title);
            watchList.getMovies().add(title);

        } catch (Exception e) {
            logger.log(Level.WARNING, "Error adding movie", e);

        } finally {
            logger.info("addMovieIntoList finished");
        }
    }

    public String getRandomMovieFromList() {
        String result;

        try {
            logger.info("Getting random movie from list");
            Random random = new Random();
            int randomIndex = random.nextInt(watchList.getMovies().size());
            result = watchList.getMovies().get(randomIndex);

        } catch (Exception e) {
            logger.log(Level.WARNING, "Error getting random movie", e);
            result = null;

        }

        return result;
    }

    public void saveObject(WatchList watchList) {

        try (FileOutputStream fos = new FileOutputStream("WatchList.ser");
             ObjectOutputStream oos = new ObjectOutputStream(fos)) {
            oos.writeObject(watchList);
            logger.info("Serializing WatchList object");
        } catch (Exception e) {
            logger.log(Level.WARNING, "Serialization failed", e);
        } finally {
            logger.info("saveObject finished");
        }
    }
}
