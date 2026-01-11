package task_2;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class WatchList implements Serializable {
    private List<String> movies = new ArrayList<>();

    public List<String> getMovies() {
        return movies;
    }
}
